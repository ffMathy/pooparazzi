# Family · leaving the family

✅ **Holds.** Tapping "Leave family" asked "Leave the family?" with the specified body, Cancel and Leave. Cancel kept the family of two. After "Leave family" again and Leave, Family lists only "partner@example.com" with "You · Started the family" and "Only you so far. Invite someone to share the log and the babies."

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: leaving the family
Given the partner's Family section in a family of two
When the partner taps "Leave family"
Then it asks "Leave the family?" with "You'll stop seeing its log and babies. Your phone keeps its log and starts a new family of your own.", Cancel and Leave
When the partner taps Cancel, then "Leave family" again and Leave
Then Family lists only "partner@example.com" with "You · Started the family" and "Only you so far. Invite someone to share the log and the babies."
```

**Test data**

- a family of two: partner@example.com, signed in on the phone, in the family parent@example.com started

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 253,300<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 253,300">

3. after: click at 205,152<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 205,152">

4. after: click at 253,300<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 253,300">

5. 👁 watched, 1.1 s after click at 270,152<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 270,152">

6. 👁 watched, 2.1 s after click at 270,152<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 270,152">

7. 👁 watched, 3.1 s after click at 270,152<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.1 s after click at 270,152">

8. 👁 watched, 4.1 s after click at 270,152<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 4.1 s after click at 270,152">

**The screen it ended on**, after: click at 270,152

<img src="final.png" width="512" alt="leaving the family: the final screen">
