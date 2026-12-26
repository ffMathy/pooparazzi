# AddPastEntry · a past sleep starts as the last 15 minutes

✅ **Holds.** After Add entry, then Sleep on a new install, the sheet shows Sleep picked, Fell asleep "10:06 AM" with "Today", Woke up "10:21 AM" with "Today", and "Duration 15m". The phone's clock in the shade read 10:21 AM, so Woke up is the time now and Fell asleep is 15 minutes ago.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a past sleep starts as the last 15 minutes
Given a new install, on History
When the parent taps Add entry, then Sleep
Then Fell asleep reads 15 minutes ago and Woke up the time now, both "Today", with "Duration 15m"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 160,429">

6. 👁 watched, 2.1 s after click at 160,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 160,429">

7. 👁 watched, click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 288,23">

8. 👁 watched, 1.1 s after click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 288,23">

9. 👁 watched, 2.1 s after click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 288,23">

10. 👁 watched, click at 204,26<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 204,26">

11. 👁 watched, 1.1 s after click at 204,26<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 204,26">

12. 👁 watched, click at 243,654<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 243,654">

13. 👁 watched, 1.1 s after click at 243,654<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 243,654">

14. 👁 watched, click at 65,125<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 65,125">

15. 👁 watched, 1.1 s after click at 65,125<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 65,125">

16. 👁 watched, click at 258,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 258,712">

17. 👁 watched, 1.1 s after click at 258,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 258,712">

18. 👁 watched, click at 53,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 53,712">

19. 👁 watched, 0.8 s after click at 53,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.8 s after click at 53,712">

20. 👁 watched, 1.5 s after click at 53,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.5 s after click at 53,712">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a past sleep starts as the last 15 minutes: the final screen">
