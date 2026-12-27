# WatchLogged · logged ignores taps for its first second

✅ **Holds.** With the app's clock slowed to 0.85 s a step, Logged first showed Dismiss, the time and Undo as "button, disabled". Tapping the background (run 1) and tapping Undo (run 3) in that first second each left Logged in place, not Undone; the two taps were made in separate runs, not in the same second. Undo and the time then became enabled buttons. After closing Logged, Main's Feed row reads "just now" ("Last feed, food, just now, at 11:31 PM"), so the feed was kept.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logged ignores taps for its first second
Given a food feed logged on the watch just now
When the parent taps the background and Undo at once
Then Logged stays, Undo and the time can't be tapped, and the feed is kept
And a second after Logged appeared, Undo and the time can be tapped
```

**Test data**

- a food feed logged on a new watch, with the background tapped in Logged's first second
- a food feed logged on a new watch at 11:31 PM, with Undo tapped in Logged's first second

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,271">

5. after: click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,484">

6. after: click at 90,270<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 90,270">

7. after: click at 90,270<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 90,270">

8. after: click at 572,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 572,712">

9. after: click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 840,712">

10. after: click at 227,271<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,271">

11. after: click at 227,484<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,484">

12. after: click at 90,270<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 90,270">

13. after: click at 572,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 572,712">

14. after: click at 840,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 840,712">

15. after: wait 0.3 s<br>
   <img src="step-15.png" width="512" alt="step 15: after: wait 0.3 s">

16. after: wait 0.3 s<br>
   <img src="step-16.png" width="512" alt="step 16: after: wait 0.3 s">

17. after: wait 0.3 s<br>
   <img src="step-17.png" width="512" alt="step 17: after: wait 0.3 s">

**The screen it ended on**, after: wait 0.5 s

<img src="final.png" width="512" alt="logged ignores taps for its first second: the final screen">
