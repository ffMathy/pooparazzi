# AddPastEntry · adding a past sleep

✅ **Holds.** After Save the sheet closed with History still on Today (Wed 23 Dec), reading "Nothing logged on this day."; after tapping Previous day, "Yesterday · Tue 22 Dec" lists "Sleep · 1h 00m", 1:00 PM – 2:00 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: adding a past sleep
Given a new install, on History
When the parent adds a sleep yesterday from 1:00 PM to 2:00 PM and taps Save
Then the sheet closes on today, "Nothing logged on this day." still reads, and Previous day lists "Sleep · 1h 00m"
```

**Test data**

- a new US install with nothing logged
- a past sleep yesterday (Tue 22 Dec) from 1:00 PM to 2:00 PM, added through Add entry

**Steps** (24)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 4.1 s after click at 359,712">

3. 👁 watched, click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 160,429">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 204,26<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 204,26">

7. after: click at 243,654<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 243,654">

8. after: click at 65,125<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 65,125">

9. after: click at 259,171<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 259,171">

10. after: click at 237,256<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 237,256">

11. after: click at 146,225<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 146,225">

12. after: click at 200,162<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 200,162">

13. after: click at 159,152<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,152">

14. after: click at 250,377<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 250,377">

15. after: click at 259,330<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 259,330">

16. after: click at 237,415<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 237,415">

17. after: click at 146,384<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 146,384">

18. after: click at 182,67<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 182,67">

19. after: click at 159,152<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 159,152">

20. after: click at 250,377<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 250,377">

21. 👁 watched, 0.6 s after click at 233,615<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 233,615">

22. 👁 watched, 1.1 s after click at 233,615<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 233,615">

23. 👁 watched, 1.6 s after click at 233,615<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after click at 233,615">

24. 👁 watched, click at 36,78<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, click at 36,78">

**The screen it ended on**, after: click at 233,615

<img src="final.png" width="512" alt="adding a past sleep: the final screen">
