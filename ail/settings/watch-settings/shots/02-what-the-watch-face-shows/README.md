# WatchSettings · what the watch face shows

✅ **Holds.** In Settings on a new install, "On the watch face" listed "Next feed", "Next poop" and "Next sleep and wake-up", all ticked, with "The watch face shows the earliest of these, while the baby sleeps and while awake." under them. After one tap on "Next poop" its checkbox is empty, while "Next feed" and "Next sleep and wake-up" are still ticked.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: what the watch face shows
Given Settings on a new install
Then "On the watch face" lists "Next feed", "Next poop" and "Next sleep and wake-up", all ticked
And under them "The watch face shows the earliest of these, while the baby sleeps and while awake."
When the parent taps "Next poop"
Then "Next poop" is no longer ticked, and the other two still are
```

**Test data**

- a new install (New: US) with the first run and the tour skipped, nothing logged

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 2.1 s after click at 359,712">

3. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 4.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 8.1 s after click at 359,712">

6. 👁 watched, click at 160,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 160,429">

7. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 160,429">

8. 👁 watched, click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 288,23">

9. 👁 watched, 1.1 s after click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 288,23">

10. 👁 watched, click at 289,27<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 289,27">

11. after: click at 359,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 359,712">

12. after: scroll down at 160,450<br>
   <img src="step-12.png" width="512" alt="step 12: after: scroll down at 160,450">

13. after: scroll up at 160,400<br>
   <img src="step-13.png" width="512" alt="step 13: after: scroll up at 160,400">

14. 👁 watched, 0.6 s after click at 160,204<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 160,204">

15. 👁 watched, 1.1 s after click at 160,204<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 160,204">

16. 👁 watched, 1.6 s after click at 160,204<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.6 s after click at 160,204">

**The screen it ended on**, after: click at 160,204

<img src="final.png" width="512" alt="what the watch face shows: the final screen">
