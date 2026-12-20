# AddPastEntry · adding a past sleep

✅ **Holds.** After Save the sheet closed back on History's today, which still read "Nothing logged on this day." (the screen before step 22). Tapping Previous day shows "Yesterday · Sat 19 Dec" listing "Sleep · 1h 00m", 1:00 PM – 2:00 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: adding a past sleep
Given a new install, on History
When the parent adds a sleep yesterday from 1:00 PM to 2:00 PM and taps Save
Then the sheet closes on today, "Nothing logged on this day." still reads, and Previous day lists "Sleep · 1h 00m"
```

**Test data**

- a sleep yesterday (Sat 19 Dec) from 1:00 PM to 2:00 PM, added via Add entry on History after New: US

**Steps** (22)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 204,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,26">

6. after: click at 243,654<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 243,654">

7. after: click at 65,127<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 65,127">

8. after: click at 259,171<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 259,171">

9. after: click at 237,256<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 237,256">

10. after: click at 160,224<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 160,224">

11. after: click at 200,162<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 200,162">

12. after: click at 159,151<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 159,151">

13. after: click at 252,82<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 252,82">

14. after: click at 250,376<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 250,376">

15. after: click at 259,330<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 259,330">

16. after: click at 237,415<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 237,415">

17. after: click at 160,383<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 160,383">

18. after: click at 231,192<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 231,192">

19. after: click at 159,151<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 159,151">

20. after: click at 252,82<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 252,82">

21. after: click at 250,376<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 250,376">

22. after: click at 234,614<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 234,614">

**The screen it ended on**, after: click at 36,78

<img src="final.png" width="512" alt="adding a past sleep: the final screen">
