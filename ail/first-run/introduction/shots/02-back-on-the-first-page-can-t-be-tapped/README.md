# Introduction · back on the first page can't be tapped

✅ **Holds.** On the introduction's first page ("Welcome to Pooparazzi", "Page 1 of 6"), Skip and Next show and are read as buttons. Tapping Next turned to "Sleep", and tapping Skip opened Home. Back is there but can't be tapped: the screen reader reads "Back · button, disabled", it is invisible in its place under Next, and tapping that place left page 1 showing.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: back on the first page can't be tapped
Given the introduction on its first page
Then Skip and Next can be tapped, and Back is there but can't be tapped
```

**Test data**

- a fresh US install with no logs, with Your baby skipped ("Skip for now") to reach the introduction's first page

**Steps** (24)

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

8. 👁 watched, click at 160,656<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 160,656">

9. 👁 watched, 1.1 s after click at 160,656<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 160,656">

10. 👁 watched, click at 160,605<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 160,605">

11. 👁 watched, 0.6 s after click at 160,605<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 160,605">

12. 👁 watched, 1.1 s after click at 160,605<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 160,605">

13. 👁 watched, click at 160,651<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 160,651">

14. 👁 watched, 0.6 s after click at 160,651<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.6 s after click at 160,651">

15. 👁 watched, 1.1 s after click at 160,651<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 160,651">

16. 👁 watched, click at 288,23<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 288,23">

17. 👁 watched, 0.6 s after click at 288,23<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 288,23">

18. 👁 watched, 1.1 s after click at 288,23<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 288,23">

19. 👁 watched, 1.6 s after click at 288,23<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 288,23">

20. 👁 watched, click at 359,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 359,712">

21. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 3.6 s after click at 359,712">

22. 👁 watched, click at 160,429<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 160,429">

23. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.1 s after click at 160,429">

24. 👁 watched, 2.1 s after click at 160,429<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.1 s after click at 160,429">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="back on the first page can't be tapped: the final screen">
