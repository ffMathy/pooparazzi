# WatchLogged · logged ignores taps for its first second

✅ **Holds.** With the clock stepped at 0.3 s, tapping the background and then Undo right after Logged appeared changed nothing: Logged stayed, with Dismiss, the time and Undo all read as disabled, and no Undone appeared. About a second after Logged appeared, it still reads "Food at 12:03 AM" ("Synced with phone · 12:03 AM"), so the feed is kept, and "Food at 12:03 AM" and "Undo" now read as enabled buttons.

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

- a newly reset watch with no feeds, its clock set to 0.3 s a step
- a food feed logged on the watch at 12:03 AM

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 950,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 950,712">

5. after: click at 950,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 950,712">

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

12. after: click at 227,483<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,483">

13. after: click at 90,270<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 90,270">

14. after: click at 227,508<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,508">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="logged ignores taps for its first second: the final screen">
