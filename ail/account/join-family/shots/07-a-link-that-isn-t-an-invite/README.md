# JoinFamily · a link that isn't an invite

✅ **Holds.** After opening https://demo-pooparazzi.web.app/join/short while signed in as partner@example.com, the "Family invite" screen says "This invite link isn't valid." with a Done button below it.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a link that isn't an invite
Given a phone signed in as "partner@example.com"
When the partner opens the link https://demo-pooparazzi.web.app/join/short
Then the join screen says "This invite link isn't valid.", with Done
```

**Test data**

- typed “https://demo-pooparazzi.web.app/join/sh…”
- the link https://demo-pooparazzi.web.app/join/short, typed into the phone's Mail and opened from there
- the phone already signed in as partner@example.com, left by an earlier scenario and checked in Settings

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,123<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,123">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: click at 289,27<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 289,27">

5. after: click at 160,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,712">

6. after: click at 136,390<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 136,390">

7. after: scroll down at 159,500<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll down at 159,500">

8. after: type “https://demo-pooparazzi.web.app/join/sh…” at 159,583<br>
   <img src="step-08.png" width="512" alt="step 8: after: type “https://demo-pooparazzi.web.app/join/sh…” at 159,583">

**The screen it ended on**, after: click at 159,627

<img src="final.png" width="512" alt="a link that isn't an invite: the final screen">
