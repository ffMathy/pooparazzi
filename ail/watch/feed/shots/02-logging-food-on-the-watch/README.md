# WatchFeed · logging food on the watch

✅ **Holds.** After tapping Food, Logged read "Food at 5:53 AM" (the time of the Feed tap) with an Undo button. Once it closed by itself, Main's Feed row reads "just now" with the clock still at 5:53, and the screen reader speaks "Feed. Last feed, food, just now, at 5:53 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging food on the watch
Given Feed type, opened just now
When the parent taps Food
Then Logged reads "Food at" the time of the Feed tap, with Undo
And once Logged has closed, the Feed row reads how long since the feed in clock minutes ("just now" within its minute), spoken "Feed. Last feed, food," that duration ", at" that time
```

**Test data**

- a fresh watch (New watch) with no earlier logs
- a food feed logged on the watch at 5:53 AM

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 227,271">

4. 👁 watched, click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 227,484">

5. 👁 watched, 0.8 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.8 s after click at 227,484">

6. 👁 watched, 1.5 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.5 s after click at 227,484">

7. 👁 watched, 2.2 s after click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.2 s after click at 227,484">

8. 👁 watched, 2.9 s after click at 227,484<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.9 s after click at 227,484">

9. 👁 watched, 3.6 s after click at 227,484<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.6 s after click at 227,484">

10. 👁 watched, 4.3 s after click at 227,484<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 4.3 s after click at 227,484">

11. 👁 watched, 5 s after click at 227,484<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 5 s after click at 227,484">

12. 👁 watched, 5.7 s after click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 5.7 s after click at 227,484">

13. 👁 watched, 6.4 s after click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 6.4 s after click at 227,484">

14. 👁 watched, 7.1 s after click at 227,484<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 7.1 s after click at 227,484">

15. 👁 watched, 7.8 s after click at 227,484<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 7.8 s after click at 227,484">

**The screen it ended on**, after: click at 227,271

<img src="final.png" width="512" alt="logging food on the watch: the final screen">
