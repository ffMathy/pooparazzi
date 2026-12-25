# Family · a family of one

✅ **Holds.** Under Account, the Family section lists only "parent@example.com" with "You · Started the family", then says "Only you so far. Invite someone to share the log and the babies." with an "Invite someone" button. The Baby section follows directly, with no "Leave family" on the screen or in the screen reader's list.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a family of one
Given a phone signed in as "parent@example.com", alone in its family
When the parent opens Settings
Then a Family section under Account lists "parent@example.com" with "You · Started the family"
And it says "Only you so far. Invite someone to share the log and the babies.", with "Invite someone" and no "Leave family"
```

**Test data**

- typed “parent@example.com”
- a fresh US install with backup on the emptied Firebase emulators
- an account parent@example.com, signed in through the emailed link, with backup consent given and no baby added, alone in its family

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 605,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 605,712">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: type “parent@example.com” at 159,588<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “parent@example.com” at 159,588">

6. after: click at 159,643<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,643">

7. after: click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,712">

8. after: click at 136,390<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 136,390">

9. after: click at 159,118<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,118">

10. after: click at 160,554<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 160,554">

11. after: click at 160,429<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 160,429">

12. after: click at 288,23<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 288,23">

13. after: click at 289,27<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 289,27">

**The screen it ended on**, after: wait 2 s

<img src="final.png" width="512" alt="a family of one: the final screen">
