# Diapers · saving pee and poop, nudged earlier

✅ **Holds.** While the sheet was open, after ticking Pee and Poop and tapping −5m twice, its time read "6:47 PM · was 6:57 PM": ten minutes before the time it opened at. After Save the sheet closed. Home's diaper row now reads "Both" over "11m · 6:47 PM". The change's time is 6:47 PM. It was 10 minutes old when saved and now shows 11m because the clock has reached 6:58; the screen reader reads "11 minutes ago, at 6:47 PM". Today counts 1 pee and 1 poop. The "Couldn't save" banner is the test phone's missing Play services, as the harness notes say.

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

- a diaper change, pee and poop, logged at 6:47 PM (nudged 10 minutes earlier from 6:57 PM) on a freshly installed US app

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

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

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="saving pee and poop, nudged earlier: the final screen">
