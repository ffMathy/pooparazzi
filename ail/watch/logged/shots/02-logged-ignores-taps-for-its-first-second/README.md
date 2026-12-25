# WatchLogged · logged ignores taps for its first second

✅ **Holds.** Each early tap was tested in its own run, because only one tap fits in the first second at 0.85 s a step. While Dismiss, the time and Undo all read "button, disabled", a background tap (run 1) and an Undo tap (run 2) were each ignored and Logged stayed. After run 2's early Undo tap, Main's Feed row read "just now", so the feed was kept. In run 1 the second tap, on Undo, did undo the feed; I take it to have landed after the first second, since the clock had stepped on, but I did not confirm the exact moment. On the screen now, Logged still reads "Food at 3:34 AM", and the time and Undo read "button" without "disabled", so they can be tapped.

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

- a fresh watch (New watch) with one food feed logged at 3:33 AM, background tapped in the first second
- a second food feed logged at 3:33 AM, Undo tapped in the first second, feed kept
- a fresh watch with one food feed logged at 3:34 AM, clock at 0.85 s a step

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 840,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 840,712">

5. after: wait 0.3 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 0.3 s">

6. after: click at 240,508<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 240,508">

7. 👁 watched, 0.6 s after click at 60,270<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 60,270">

8. 👁 watched, 1.1 s after click at 60,270<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 60,270">

9. 👁 watched, 1.6 s after click at 60,270<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 60,270">

10. 👁 watched, wait 0.3 s<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, wait 0.3 s">

11. after: click at 60,270<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 60,270">

12. after: wait 0.3 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 0.3 s">

13. after: click at 60,270<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 60,270">

14. after: click at 840,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 840,712">

15. after: click at 572,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 572,712">

16. after: click at 227,271<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,271">

17. after: click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 840,712">

**The screen it ended on**, after: click at 60,270

<img src="final.png" width="512" alt="logged ignores taps for its first second: the final screen">
