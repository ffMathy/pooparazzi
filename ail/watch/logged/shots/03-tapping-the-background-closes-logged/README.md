# WatchLogged · tapping the background closes logged

✅ **Holds.** With the clock held, Logged for the food feed ("Food at 4:58 PM") was about 1.6 s in, past its first second and well before its five-second close, when the background was tapped once. Main is back, and its Feed row reads "just now" at 4:58, within the feed's minute (spoken "Feed. Last feed, food, just now, at 4:58 PM").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the background closes logged
Given Logged for a food feed, after its first second
When the parent taps the background
Then Main is back, the Feed row reading how long since the feed in clock minutes ("just now" within its minute)
```

**Test data**

- a fresh start on phone and watch (New: US), with no feeds or diapers
- a food feed logged on the watch at 4:58 PM

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 912,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 912,712">

5. after: click at 227,271<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,271">

6. after: click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,484">

7. 👁 watched, 0.4 s after click at 100,250<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.4 s after click at 100,250">

8. 👁 watched, 0.7 s after click at 100,250<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.7 s after click at 100,250">

9. 👁 watched, 1 s after click at 100,250<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1 s after click at 100,250">

10. 👁 watched, 1.3 s after click at 100,250<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.3 s after click at 100,250">

11. 👁 watched, 1.6 s after click at 100,250<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 100,250">

12. after: click at 100,250<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 100,250">

13. after: click at 840,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 840,712">

14. after: click at 494,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 494,712">

15. after: click at 359,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 359,712">

16. after: click at 912,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 912,712">

17. after: click at 840,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 840,712">

18. after: click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 950,712">

19. after: click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 950,712">

**The screen it ended on**, after: click at 90,265

<img src="final.png" width="512" alt="tapping the background closes logged: the final screen">
