# Diapers · saving pee and poop, nudged earlier

✅ **Holds.** With Pee and Poop ticked and −5m tapped twice, the open sheet's time read "8:15 PM · was 8:25 PM": 10 minutes ago, then "was" and the time now. After Save, Home's diaper row reads "Both" over "10m · 8:15 PM", and Today shows 1 pee and 1 poop (0 feeds). The top bar's "Couldn't save" comes from the test phone having no Play services, not from the app.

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

- a diaper change with pee and poop, logged at 8:25 PM and backdated to 8:15 PM

**Steps** (21)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 233,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,553">

6. after: click at 87,566<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 87,566">

7. after: click at 232,566<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 232,566">

8. after: click at 195,272<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 195,272">

9. after: click at 195,272<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 195,272">

10. after: click at 233,647<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 233,647">

11. after: click at 787,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 787,712">

12. after: click at 363,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 363,712">

13. after: click at 787,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 787,712">

14. after: click at 918,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 918,712">

15. after: click at 288,22<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 288,22">

16. after: click at 26,26<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 26,26">

17. after: click at 918,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 918,712">

18. after: click at 918,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 918,712">

19. after: click at 232,566<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 232,566">

20. after: click at 195,272<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 195,272">

21. after: click at 195,272<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 195,272">

**The screen it ended on**, after: click at 918,712

<img src="final.png" width="512" alt="saving pee and poop, nudged earlier: the final screen">
