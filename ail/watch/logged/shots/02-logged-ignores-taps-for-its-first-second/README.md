# WatchLogged · logged ignores taps for its first second

✅ **Holds.** In Logged's first second, Dismiss, the time and Undo were all listed as "button, disabled". A background tap then (second attempt) and an Undo tap then (this attempt, on a clean watch) each left Logged open with no "Undone". The two taps were proven on separate feeds, because the stepped clock moves on between actions: on the second attempt the Undo tap that followed the background tap did give "Undone", and I take it to have landed after the first second. Now, one 0.85 s step later, Logged still reads "Food at 8:41 AM", so the feed was not taken back, and the time and Undo are listed as plain buttons, no longer disabled. I judged the feed kept from Logged still showing it, not from Main's Feed row.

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

- phone and watch reset with the phone's New: US, watch clock set to 0.85 s a step
- a food feed at 8:40 AM, its Logged closed by a background tap
- a second food feed at 8:40 AM, used for the background tap in the first second, then undone
- a food feed at 8:41 AM on a watch reading "No feeds yet", used for the Undo tap in the first second

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 494,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 494,712">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 912,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 912,712">

7. after: click at 840,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 840,712">

8. after: click at 950,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 950,712">

9. after: click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 950,712">

10. after: click at 90,250<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 90,250">

11. after: click at 950,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 950,712">

12. after: wait 0.7 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 0.7 s">

13. after: click at 227,508<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,508">

14. after: click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 950,712">

15. after: click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 950,712">

16. after: wait 0.7 s<br>
   <img src="step-16.png" width="512" alt="step 16: after: wait 0.7 s">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="logged ignores taps for its first second: the final screen">
