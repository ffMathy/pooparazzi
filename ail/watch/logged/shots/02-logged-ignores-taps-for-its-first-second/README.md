# WatchLogged · logged ignores taps for its first second

✅ **Holds.** With the watch's clock held (about 0.85 s per input), Logged for a food feed ignored a background tap in its first second (first run) and an Undo tap in its first second (second run): it stayed on "Food at" its time, with Undo, the time and Dismiss all read as disabled. The two taps were proved in separate runs, because each input advances the clock; in the first run the Undo tap that followed the background tap landed at about 1.7 s, after the guard, and gave "Undone". In the second run, once past one second, Undo and the time were no longer disabled. The feed was kept: after closing Logged, Main's Feed row reads "just now" (spoken "Last feed, food, just now, at 9:54 PM").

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

- Logs emptied with New: US on the phone
- a food feed logged on the watch at 9:53 PM, background tapped in the first second, then undone by a tap after the first second
- a food feed logged on the watch at 9:54 PM, Undo tapped in the first second, kept

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 841,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 841,712">

3. after: click at 494,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 494,712">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: click at 912,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 912,712">

6. after: click at 227,271<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,271">

7. after: click at 841,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 841,712">

8. after: wait 0.7 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 0.7 s">

9. after: click at 227,508<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,508">

10. after: click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 950,712">

11. after: wait 0.7 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 0.7 s">

12. after: wait 0.7 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 0.7 s">

13. after: click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 950,712">

14. after: click at 700,330<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 700,330">

**The screen it ended on**, after: wait 0.7 s

<img src="final.png" width="512" alt="logged ignores taps for its first second: the final screen">
