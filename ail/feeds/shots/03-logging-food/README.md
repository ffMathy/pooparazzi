# Feeds · logging food

✅ **Holds.** After one tap on Food (sheet at 2:31 AM · was 2:46 AM) the sheet closed and Home shows no receipt, also after one more clock step. The Lamp reads "Last fed" 15 m with "2:31 AM · Food" (spoken "Last feed, food, 15 minutes ago, at 2:31 AM"), and Today counts 1 feed.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging food
Given the Feed sheet opened now, nudged back 15 minutes with −15m
When the parent taps Food
Then the sheet closes and no receipt follows
And the Lamp reads "Last fed" 15 minutes ago, with the feed's time and "Food"
And Today counts 1 feed
```

**Test data**

- typed “at 2026-12-24 02:46”
- a fresh US install with the phone's clock at 2026-12-24 02:46 and nothing logged, first run skipped, on the 0.85 s step clock
- a food feed logged from the Feed sheet, nudged back once with −15m to 2:31 AM

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 265,323<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 265,323">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 52,372<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,372">

5. 👁 watched, 0.7 s after click at 159,576<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.7 s after click at 159,576">

6. 👁 watched, 1.1 s after click at 159,576<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 159,576">

7. 👁 watched, 1.6 s after click at 159,576<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 159,576">

8. 👁 watched, 2.2 s after click at 159,576<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.2 s after click at 159,576">

9. 👁 watched, 2.7 s after click at 159,576<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.7 s after click at 159,576">

10. 👁 watched, type “at 2026-12-24 02:46” at 630,451<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, type “at 2026-12-24 02:46” at 630,451">

11. after: click at 159,576<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,576">

12. 👁 watched, 3.1 s after click at 357,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 357,712">

13. 👁 watched, 6.1 s after click at 357,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 6.1 s after click at 357,712">

14. 👁 watched, click at 159,429<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 159,429">

15. after: click at 357,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 357,712">

16. after: click at 288,23<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 288,23">

17. after: click at 680,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 680,712">

18. after: click at 784,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 784,712">

19. after: click at 784,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 784,712">

20. after: click at 784,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 784,712">

**The screen it ended on**, after: click at 784,712

<img src="final.png" width="512" alt="logging food: the final screen">
