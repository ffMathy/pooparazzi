# JoinFamily · an invite from your own family

✅ **Holds.** After partner@example.com, listed with parent@example.com in Settings › Family, opened the newly made invite to that family, the "Family invite" screen says "You're already in this family." with a Done button.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an invite from your own family
Given partner@example.com in parent@example.com's family, holding an invite to it
When the partner opens that invite
Then the join screen says "You're already in this family.", with Done
```

**Test data**

- partner@example.com signed in and already a member of parent@example.com's family (left by an earlier scenario, seen in Settings › Family)
- a new invite to that family, made with Invite someone, shared by Mail and opened from Mail by the partner

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,175<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,175">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: click at 289,27<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 289,27">

5. after: click at 85,300<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,300">

6. after: click at 159,160<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,160">

7. after: click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,712">

8. after: click at 136,390<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 136,390">

**The screen it ended on**, after: click at 159,323

<img src="final.png" width="512" alt="an invite from your own family: the final screen">
