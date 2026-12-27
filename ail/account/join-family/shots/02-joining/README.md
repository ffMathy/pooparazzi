# JoinFamily · joining

✅ **Holds.** After Join the screen said "You're in the family. Your log and babies are being shared." with Done; tapping Done led to Home; and Settings › Family now lists both "partner@example.com" (You) and "parent@example.com" (Started the family).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: joining
Given the join screen for parent@example.com's invite
When the partner taps Join
Then it says "You're in the family. Your log and babies are being shared.", with Done
When the partner taps Done
Then Home, and Settings › Family lists both
```

**Test data**

- parent@example.com's family, with an invite link opened on the phone signed in as partner@example.com
- partner@example.com joined parent@example.com's family with that invite

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 159,267<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 159,267">

3. 👁 watched, 1.1 s after click at 159,267<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 159,267">

4. 👁 watched, 1.6 s after click at 159,267<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.6 s after click at 159,267">

5. 👁 watched, 2.1 s after click at 159,267<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 159,267">

6. 👁 watched, 2.6 s after click at 159,267<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.6 s after click at 159,267">

7. 👁 watched, wait 2 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, wait 2 s">

8. after: click at 159,267<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,267">

**The screen it ended on**, after: click at 289,27

<img src="final.png" width="512" alt="joining: the final screen">
