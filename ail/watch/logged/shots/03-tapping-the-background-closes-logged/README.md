# WatchLogged · tapping the background closes logged

✅ **Holds.** With Logged showing "Food at 8:41 AM", past its first second (Dismiss and Undo enabled) and its arc still well over half full, one tap on the background brought Main back about a second later, well before the arc ran out. The Feed row reads "just now" (spoken "Last feed, food, just now, at 8:41 AM") while the clock shows 8:41.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the background closes logged
Given Logged for a food feed, after its first second
When the parent taps the background
Then Main is back, the Feed row reading how long since the feed in clock minutes ("just now" within its minute)
```

**Test data**

- a food feed logged on the watch at 8:41 AM, used for a first try that was inconclusive
- a second food feed logged on the watch at 8:41 AM, whose Logged was closed by tapping the background

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 0.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 0.5 s">

3. after: wait 0.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 0.5 s">

4. 👁 watched, 0.3 s after click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.3 s after click at 227,484">

5. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 227,484">

6. 👁 watched, 0.8 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.8 s after click at 227,484">

7. 👁 watched, click at 953,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 953,712">

8. 👁 watched, 0.3 s after click at 953,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.3 s after click at 953,712">

9. 👁 watched, 0.5 s after click at 953,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.5 s after click at 953,712">

10. 👁 watched, 0.7 s after click at 953,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.7 s after click at 953,712">

11. after: click at 227,484<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,484">

12. 👁 watched, 0.3 s after click at 100,250<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.3 s after click at 100,250">

13. 👁 watched, 0.6 s after click at 100,250<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 100,250">

14. 👁 watched, 0.8 s after click at 100,250<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.8 s after click at 100,250">

15. 👁 watched, 1.1 s after click at 100,250<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 100,250">

16. 👁 watched, 1.3 s after click at 100,250<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.3 s after click at 100,250">

17. 👁 watched, 1.6 s after click at 100,250<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.6 s after click at 100,250">

**The screen it ended on**, after: click at 100,250

<img src="final.png" width="512" alt="tapping the background closes logged: the final screen">
