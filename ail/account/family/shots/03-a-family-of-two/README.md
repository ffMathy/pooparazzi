# Family · a family of two

✅ **Holds.** After the partner joined through the parent's invite and opened Settings, Family lists "partner@example.com" with "You", then "parent@example.com" with "Started the family". "Invite someone" and "Leave family" are shown below, and neither row has a Remove; the screen reader list shows none either.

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
- parent@example.com signed in, started the family and shared an invite link by Mail
- partner@example.com signed in on the same phone after the parent signed out, agreed to backup and joined the family through the invite link

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,147<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,147">

3. after: click at 159,116<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,116">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. after: click at 159,229<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,229">

6. after: type “partner@example.com” at 159,331<br>
   <img src="step-06.png" width="512" alt="step 6: after: type “partner@example.com” at 159,331">

7. after: click at 159,386<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,386">

8. after: click at 160,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,712">

9. after: click at 136,390<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 136,390">

10. after: click at 159,118<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,118">

11. after: click at 159,554<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,554">

12. after: click at 160,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 160,712">

13. after: click at 136,390<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 136,390">

14. after: click at 159,615<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 159,615">

15. after: click at 159,267<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 159,267">

16. after: click at 159,152<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 159,152">

17. after: wait 1.5 s<br>
   <img src="step-17.png" width="512" alt="step 17: after: wait 1.5 s">

18. after: click at 289,27<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 289,27">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="a family of two: the final screen">
