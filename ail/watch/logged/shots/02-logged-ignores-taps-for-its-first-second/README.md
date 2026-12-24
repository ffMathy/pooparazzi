# WatchLogged · logged ignores taps for its first second

✅ **Holds.** Within Logged's first second (clock held at 0.3 s a step), I tapped the background and then Undo. Logged stayed on "Food at 11:47 AM", Undone never appeared, and the screen reader list gave Dismiss, the time and Undo as disabled. The feed is kept: Logged still shows it, now with "Synced with phone · 11:47 AM". Once the first second had passed, the list reads "Food at 11:47 AM · button" and "Undo · button", no longer disabled, so both can be tapped.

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

- a new watch with no feeds, its clock set to 0.3 s a step
- a food feed logged on the watch at 11:47 AM

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,271">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 950,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 950,712">

5. after: click at 60,270<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 60,270">

6. after: click at 840,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 840,712">

7. after: click at 572,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 572,712">

8. after: click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 840,712">

9. after: click at 840,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 840,712">

10. after: click at 227,271<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,271">

11. after: click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 950,712">

12. after: click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,484">

13. after: click at 60,270<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 60,270">

14. after: click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,508">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="logged ignores taps for its first second: the final screen">
