# JoinFamily · an invite that was used

✅ **Holds.** After partner@example.com joined with parent@example.com's invite and opened the same link again from Mail, the "Family invite" screen says "This invite has expired or was already used. Ask for a new one.", with a Done button below it.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an invite that was used
Given partner@example.com joined with parent@example.com's invite
When the partner opens the same invite link again
Then the join screen says "This invite has expired or was already used. Ask for a new one.", with Done
```

**Test data**

- partner@example.com joined parent@example.com's family with the parent's invite link
- the same, already used invite link opened again from the phone's Mail

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,267<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,267">

3. after: click at 159,152<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,152">

4. after: click at 160,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,712">

5. after: click at 136,395<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 136,395">

**The screen it ended on**, after: click at 159,317

<img src="final.png" width="512" alt="an invite that was used: the final screen">
