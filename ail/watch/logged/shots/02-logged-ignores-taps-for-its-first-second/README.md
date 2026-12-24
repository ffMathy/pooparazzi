# WatchLogged · logged ignores taps for its first second

✅ **Holds.** Within Logged's first second, a background tap (first try) and an Undo tap (second try, on a fresh watch) were each ignored: Logged stayed on "Food at" its time, with Dismiss, the time and Undo all read as disabled. The two taps were proven in separate tries, because the second tap of each pair landed after the first second. Once that second had passed, Logged still read "Food at 11:33 PM" and the screen reader listed "Food at 11:33 PM · button" and "Undo · button", no longer disabled; in the first try Undo then worked. The feed was kept: Main's Feed row afterwards reads "just now" ("Last feed, food, just now, at 11:33 PM").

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

- a new watch with a food feed logged at 11:32 PM, background tapped first, then taken back with Undo after the first second
- a new watch with a food feed logged at 11:33 PM, Undo tapped first, then the background; the feed was kept

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 572,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 572,712">

4. after: click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,271">

5. after: click at 840,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 840,712">

6. after: wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1 s">

7. after: click at 240,510<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 240,510">

8. after: click at 572,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 572,712">

9. after: click at 227,271<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,271">

10. after: click at 840,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 840,712">

11. after: wait 0.5 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 0.5 s">

12. 👁 watched, 0.3 s after click at 240,510<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.3 s after click at 240,510">

13. 👁 watched, click at 60,270<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 60,270">

14. 👁 watched, 0.4 s after click at 60,270<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.4 s after click at 60,270">

15. 👁 watched, 0.7 s after click at 60,270<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.7 s after click at 60,270">

**The screen it ended on**, after: click at 240,510

<img src="final.png" width="512" alt="logged ignores taps for its first second: the final screen">
