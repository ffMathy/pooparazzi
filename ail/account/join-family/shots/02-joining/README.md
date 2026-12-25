# JoinFamily · joining

✅ **Holds.** After tapping Join, the screen said "You're in the family. Your log and babies are being shared." with Done. Tapping Done led to Home, and Settings › Family now lists both partner@example.com ("You") and parent@example.com ("Started the family").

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

- a family started by parent@example.com, with an invite link from it
- partner@example.com signed in on the phone and joined with that invite

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,267<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,267">

3. after: click at 159,152<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,152">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. after: click at 289,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,27">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="joining: the final screen">
