# JoinFamily · an invite asks first

✅ **Holds.** With partner@example.com signed in and parent@example.com's invite link opened, a screen titled "Family invite" asks "Join parent@example.com's family?" with "Your babies and your log on this phone are added to the family's and shared with its members. You'll see theirs too." and "Your first baby and the family's first baby become one baby.", followed by the Join and "Not now" buttons.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an invite asks first
Given a phone signed in as "partner@example.com", and an invite link from "parent@example.com" opened
Then a screen "Family invite" asks "Join parent@example.com's family?" with "Your babies and your log on this phone are added to the family's and shared with its members. You'll see theirs too."
And "Your first baby and the family's first baby become one baby.", with Join and "Not now"
```

**Test data**

- typed “partner@example.com”
- an account parent@example.com, signed in by email, that created a family invite and shared it by Mail
- an account partner@example.com, signed in by email on the same phone after the parent signed out, with "I agree" tapped
- parent@example.com's invite link, opened from Mail while signed in as partner@example.com

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,290<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,290">

3. after: click at 159,160<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,160">

4. after: click at 159,116<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,116">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. after: click at 159,229<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,229">

7. after: type “partner@example.com” at 159,331<br>
   <img src="step-07.png" width="512" alt="step 7: after: type “partner@example.com” at 159,331">

8. after: click at 159,386<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,386">

9. after: click at 160,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 160,712">

10. after: click at 135,390<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 135,390">

11. after: click at 159,118<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,118">

12. after: click at 159,554<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 159,554">

13. after: click at 160,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 160,712">

14. after: click at 135,390<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 135,390">

15. after: scroll down at 159,450<br>
   <img src="step-15.png" width="512" alt="step 15: after: scroll down at 159,450">

**The screen it ended on**, after: click at 159,266

<img src="final.png" width="512" alt="an invite asks first: the final screen">
