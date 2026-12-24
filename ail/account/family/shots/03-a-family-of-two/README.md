# Family · a family of two

✅ **Holds.** In the partner's Settings, Family lists "partner@example.com" with "You", then "parent@example.com" with "Started the family", followed by "Invite someone" and "Leave family". Neither row shows Remove, and the screen reader list has none between the members and those buttons.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a family of two
Given partner@example.com joined the family parent@example.com started
When the partner opens Settings
Then Family lists "partner@example.com" with "You", then "parent@example.com" with "Started the family", with "Invite someone" and "Leave family", and no Remove
```

**Test data**

- typed “partner@example.com”
- a family started by parent@example.com, who shared an invite link through Mail
- partner@example.com, signed in on the same phone by email link after the parent signed out, with backup consent given
- partner@example.com joined the parent's family by opening the invite link and tapping Join

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,160<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,160">

3. after: click at 160,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,712">

4. after: click at 135,390<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 135,390">

5. after: click at 160,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,712">

6. after: click at 72,390<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 72,390">

7. after: click at 159,116<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,116">

8. after: click at 159,229<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,229">

9. after: type “partner@example.com” at 159,331<br>
   <img src="step-09.png" width="512" alt="step 9: after: type “partner@example.com” at 159,331">

10. after: click at 159,386<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,386">

11. after: click at 160,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 160,712">

12. after: click at 135,390<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 135,390">

13. after: click at 159,118<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,118">

14. after: click at 159,554<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 159,554">

15. after: click at 160,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 160,712">

16. after: click at 135,390<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 135,390">

17. after: click at 159,323<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 159,323">

18. after: click at 159,267<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 159,267">

19. after: click at 159,152<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 159,152">

20. after: wait 1.5 s<br>
   <img src="step-20.png" width="512" alt="step 20: after: wait 1.5 s">

21. after: click at 289,27<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 289,27">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="a family of two: the final screen">
