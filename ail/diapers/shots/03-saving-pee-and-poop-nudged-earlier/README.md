# Diapers · saving pee and poop, nudged earlier

✅ **Holds.** With Pee and Poop ticked and −5m tapped twice, the open sheet's time read "10:13 AM · was 10:23 AM", 10 minutes before the time now. After Save, Home's diaper row reads "Both" over "10m · 10:13 AM", and Today shows 1 pee and 1 poop.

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

- a freshly installed app (New: US) with onboarding and the intro tour skipped, nothing logged
- one diaper change with pee and poop, opened at 10:23 AM and nudged back to 10:13 AM

**Steps** (9)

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

**The screen it ended on**, after: click at 234,647

<img src="final.png" width="512" alt="saving pee and poop, nudged earlier: the final screen">
