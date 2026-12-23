# Diapers · saving pee and poop, nudged earlier

✅ **Holds.** With the sheet opened at 7:17 PM, Pee and Poop ticked and −5m tapped twice, its time read "7:07 PM · was 7:17 PM". After Save, Home's diaper row reads "Both" over "10m · 7:07 PM", and Today counts 1 pee and 1 poop.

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

- a fresh US install with nothing logged, baby onboarding and tour skipped, clock set to stepped
- one diaper change with pee and poop, opened at 7:17 PM and nudged back to 7:07 PM

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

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

11. after: click at 359,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 359,712">

12. after: click at 160,429<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 160,429">

13. after: click at 288,23<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 288,23">

14. after: click at 711,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 711,712">

15. after: click at 830,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 830,712">

16. after: click at 830,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 830,712">

17. after: click at 830,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 830,712">

18. after: click at 830,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 830,712">

19. after: click at 830,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="saving pee and poop, nudged earlier: the final screen">
