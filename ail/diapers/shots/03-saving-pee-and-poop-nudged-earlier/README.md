# Diapers · saving pee and poop, nudged earlier

✅ **Holds.** With Pee and Poop ticked and −5m tapped twice, the open sheet read "2:02 AM · was 2:12 AM", 10 minutes before the time now. After Save, Home's diaper row reads "Both" over "10m · 2:02 AM", and Today counts 1 pee and 1 poop. Caveat: this is the second attempt. On the first, from a fresh install with the same steps, Home still showed no diaper row and 0 pee, 0 poop about 5 s after one tap on Save, and I saw no diaper change in History. I did not find the cause (a missed tap or a lost save), so an intermittent lost save is not ruled out.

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

- a fresh US install with onboarding skipped and nothing logged
- a diaper change with pee and poop, opened at 2:12 AM and nudged back to 2:02 AM

**Steps** (26)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: wait 10 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 10 s">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 233,553<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 233,553">

7. after: click at 87,566<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 87,566">

8. after: click at 232,566<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 232,566">

9. after: click at 195,272<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 195,272">

10. after: click at 195,272<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 195,272">

11. after: wait 2 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 2 s">

12. after: wait 2 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 2 s">

13. after: click at 359,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 359,712">

14. after: click at 160,429<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 160,429">

15. after: click at 288,23<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 288,23">

16. after: click at 233,553<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 233,553">

17. after: click at 87,566<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 87,566">

18. after: click at 232,566<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 232,566">

19. after: click at 195,272<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 195,272">

20. after: click at 195,272<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 195,272">

21. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.6 s after click at 233,647">

22. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.1 s after click at 233,647">

23. 👁 watched, 1.6 s after click at 233,647<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.6 s after click at 233,647">

24. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.1 s after click at 233,647">

25. 👁 watched, 2.6 s after click at 233,647<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.6 s after click at 233,647">

26. 👁 watched, 3.1 s after click at 233,647<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3.1 s after click at 233,647">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="saving pee and poop, nudged earlier: the final screen">
