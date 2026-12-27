# JoinFamily · an invite that was used

✅ **Holds.** After partner@example.com joined with parent@example.com's invite (Settings › Family listed both), opening the same invite link again from Mail shows the "Family invite" screen saying "This invite has expired or was already used. Ask for a new one.", with a Done button.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an invite that was used
Given partner@example.com joined with parent@example.com's invite
When the partner opens the same invite link again
Then the join screen says "This invite has expired or was already used. Ask for a new one.", with Done
```

**Test data**

- partner@example.com, signed in on the phone and joined to parent@example.com's family with the invite
- parent@example.com's family invite in the phone's Mail, used once to join and then opened again

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,267<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,267">

3. after: click at 159,152<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,152">

4. after: click at 289,27<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 289,27">

5. after: click at 160,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,712">

6. after: click at 136,390<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 136,390">

**The screen it ended on**, after: click at 159,317

<img src="final.png" width="512" alt="an invite that was used: the final screen">
