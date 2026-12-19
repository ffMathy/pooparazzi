#!/usr/bin/env bash
# Runs `ail build` in GitHub Actions (.github/workflows/ail.yml), in batches, committing and pushing the lock and the
# screenshots after each batch: a full pass over every node takes longer than one job may run, and a run that stops
# loses nothing, since the next run skips every node whose checks already passed (ail.lock.json).
#
#   scripts/ail/ci-build.sh [Node…]
#
# With no nodes, it takes every node `ail owed` lists, BATCH at a time (default 6), and starts no batch once
# BUDGET_MINUTES (default 300) have gone by. Needs AIL (the path of ail's cli.ts) and, for the agent, either
# ANTHROPIC_API_KEY or Claude Code logged in (CLAUDE_CODE_OAUTH_TOKEN).
set -uo pipefail
cd "$(dirname "$0")/../.."
: "${AIL:?the path of src/cli.ts in ail}"
BATCH="${BATCH:-6}"
BUDGET_MINUTES="${BUDGET_MINUTES:-300}"
FORCE="${FORCE:-}"
start=$(date +%s)

if [ $# -gt 0 ]; then
  nodes=("$@")
else
  mapfile -t nodes < <(bun "$AIL" owed 2>&1 | sed -n 's/^    \([A-Za-z0-9]*\): .*/\1/p')
fi
echo "${#nodes[@]} node(s) to check: ${nodes[*]}"

failed=0 left=()
for ((i = 0; i < ${#nodes[@]}; i += BATCH)); do
  batch=("${nodes[@]:i:BATCH}")
  if [ $(( ($(date +%s) - start) / 60 )) -ge "$BUDGET_MINUTES" ]; then
    left+=("${nodes[@]:i}")
    break
  fi
  echo "::group::ail build ${batch[*]}"
  bun "$AIL" build "${batch[@]}" --repairs 0 ${FORCE:+--force} || failed=1
  echo "::endgroup::"
  git add -A ail ail.lock.json checks
  if ! git diff --cached --quiet; then
    git commit -q -m "AIL: check ${batch[*]}" -m "Recorded by scripts/ail/ci-build.sh${GITHUB_ACTIONS:+ in GitHub Actions}." \
      ${AIL_COMMIT_TRAILER:+-m "$AIL_COMMIT_TRAILER"}
    for attempt in 1 2 3; do
      git pull -q --no-rebase --no-edit origin "$(git branch --show-current)" && git push -q && break
      sleep $((attempt * 5))
    done
  fi
done

if [ ${#left[@]} -gt 0 ]; then
  echo "::warning::out of time; run the workflow again for: ${left[*]}"
fi
exit $failed
