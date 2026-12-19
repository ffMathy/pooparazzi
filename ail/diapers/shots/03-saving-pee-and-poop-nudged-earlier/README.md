# Diapers · saving pee and poop, nudged earlier

✅ **Holds.** While the sheet was open, after Pee and Poop were ticked and −5m was tapped twice, its time read 2:45 PM followed by "was 2:55 PM" (10 minutes ago, then the time now). After Save, Home's diaper row reads "Both" over "10m · 2:45 PM", and Today shows 1 pee and 1 poop.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: saving pee and poop, nudged earlier
Given the Diaper sheet opened now
When the parent ticks Pee and Poop, taps −5m twice and taps Save
Then while the sheet is open its time reads 10 minutes ago, followed by "was" and the time now
And Home's diaper row reads "Both" over 10 minutes and the change's time
And Today counts 1 pee and 1 poop
```

**Test data**

- a diaper change with pee and poop, backdated 10 minutes to 2:45 PM, on a fresh US install

**Steps** (28)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 383,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 383,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 233,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,553">

6. after: click at 87,566<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 87,566">

7. after: click at 231,566<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 231,566">

8. after: click at 195,272<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 195,272">

9. after: click at 195,272<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 195,272">

10. after: wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1 s">

11. after: click at 776,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 776,712">

12. after: click at 383,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 383,712">

13. after: click at 160,429<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 160,429">

14. after: click at 288,22<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 288,22">

15. after: click at 233,553<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 233,553">

16. after: click at 87,566<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 87,566">

17. after: click at 231,566<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 231,566">

18. after: click at 195,272<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 195,272">

19. after: click at 195,272<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 195,272">

20. after: wait 1.5 s<br>
   <img src="step-20.png" width="512" alt="step 20: after: wait 1.5 s">

21. after: click at 383,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 383,712">

22. after: click at 160,429<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 160,429">

23. after: click at 288,22<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 288,22">

24. after: click at 776,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 776,712">

25. after: click at 233,553<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 233,553">

26. after: click at 87,348<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 87,348">

27. after: click at 195,272<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 195,272">

28. after: click at 195,272<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 195,272">

**The screen it ended on**, after: wait 0.7 s

<img src="final.png" width="512" alt="saving pee and poop, nudged earlier: the final screen">
