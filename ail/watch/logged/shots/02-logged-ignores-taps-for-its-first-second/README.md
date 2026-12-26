# WatchLogged · logged ignores taps for its first second

✅ **Holds.** In Logged's first second the time, Undo and Dismiss were all listed as disabled. A tap on the background (one run) and a tap on Undo (the next run) were each ignored: Logged stayed and no Undone showed. The two taps were made in separate runs because each tap steps the clock. After stepping past one second, Logged still reads "Food at 6:44 PM" with "Synced with phone · 6:44 PM", so the feed is kept, and "Food at 6:44 PM" and "Undo" are now listed as enabled buttons.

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

- a food feed logged on the watch at 6:44 PM, on a freshly reset watch with the clock stepped at 0.85 s a step
- earlier food feeds logged the same way and taken back with Undo before this one

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 841,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 841,712">

5. after: click at 950,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 950,712">

6. after: click at 240,508<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 240,508">

7. after: click at 950,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 950,712">

8. after: click at 227,271<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,271">

9. after: click at 227,484<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,484">

10. after: click at 240,508<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 240,508">

11. after: click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 950,712">

12. after: click at 227,271<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,271">

13. after: wait 0.5 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 0.5 s">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="logged ignores taps for its first second: the final screen">
