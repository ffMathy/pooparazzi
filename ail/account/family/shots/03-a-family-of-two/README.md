# Family · a family of two

✅ **Holds.** In the partner's Settings, Family lists "partner@example.com" with "You", then "parent@example.com" with "Started the family", with "Invite someone" and "Leave family" below. No Remove is shown on either row, nor read by the screen reader in the Family section.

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
- parent@example.com, signed in with backup, who started the family and sent an invite by Mail
- partner@example.com, signed in on the same phone after the parent signed out, who joined the family through the parent's invite link

**Steps** (22)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,160<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,160">

3. after: click at 160,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,712">

4. after: click at 136,390<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 136,390">

5. after: click at 160,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,712">

6. after: click at 72,390<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 72,390">

7. after: click at 159,116<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,116">

8. after: wait 1.5 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1.5 s">

9. after: click at 159,229<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,229">

10. after: type “partner@example.com” at 159,331<br>
   <img src="step-10.png" width="512" alt="step 10: after: type “partner@example.com” at 159,331">

11. after: click at 159,386<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,386">

12. after: click at 160,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 160,712">

13. after: click at 136,390<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 136,390">

14. after: click at 159,118<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 159,118">

15. after: click at 159,554<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 159,554">

16. after: click at 160,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 160,712">

17. after: click at 136,390<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 136,390">

18. after: click at 159,323<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 159,323">

19. after: click at 159,267<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 159,267">

20. after: click at 159,152<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 159,152">

21. after: wait 1.5 s<br>
   <img src="step-21.png" width="512" alt="step 21: after: wait 1.5 s">

22. after: click at 289,27<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 289,27">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="a family of two: the final screen">
