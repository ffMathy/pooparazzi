# AddPastEntry · adding a past sleep

✅ **Holds.** After Save the sheet closed and History stayed on today, still reading "Nothing logged on this day." After tapping Previous day, it shows "Yesterday · Fri 18 Dec" and lists "Sleep · 1h 00m", 1:00 PM – 2:00 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: adding a past sleep
Given a new install, on History
When the parent adds a sleep yesterday from 1:00 PM to 2:00 PM and taps Save
Then the sheet closes on today, "Nothing logged on this day." still reads, and Previous day lists "Sleep · 1h 00m"
```

**Test data**

- a past sleep added yesterday (Fri 18 Dec) from 1:00 PM to 2:00 PM, on a new US install

**Steps** (29)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,711">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 204,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,26">

6. after: click at 243,654<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 243,654">

7. after: click at 52,126<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 52,126">

8. 👁 watched, 0.6 s after click at 259,171<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 259,171">

9. 👁 watched, 1.1 s after click at 259,171<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 259,171">

10. 👁 watched, click at 237,256<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 237,256">

11. after: click at 259,171<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 259,171">

12. 👁 watched, 0.6 s after click at 259,330<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 259,330">

13. 👁 watched, 1.1 s after click at 259,330<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 259,330">

14. 👁 watched, 1.6 s after click at 259,330<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.6 s after click at 259,330">

15. 👁 watched, click at 248,331<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 248,331">

16. 👁 watched, 0.6 s after click at 248,331<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 248,331">

17. 👁 watched, 1.1 s after click at 248,331<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 248,331">

18. 👁 watched, 1.6 s after click at 248,331<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.6 s after click at 248,331">

19. 👁 watched, click at 237,415<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 237,415">

20. after: click at 259,330<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 259,330">

21. after: click at 145,224<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 145,224">

22. after: click at 201,162<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 201,162">

23. after: click at 159,151<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 159,151">

24. after: click at 250,377<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 250,377">

25. after: click at 145,383<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 145,383">

26. after: click at 230,192<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 230,192">

27. after: click at 159,151<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 159,151">

28. after: click at 250,377<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 250,377">

29. after: wait 1.5 s<br>
   <img src="step-29.png" width="512" alt="step 29: after: wait 1.5 s">

**The screen it ended on**, after: click at 36,78

<img src="final.png" width="512" alt="adding a past sleep: the final screen">
