# Diapers · saving pee and poop, nudged earlier

✅ **Holds.** Before Save, the sheet's time read "12:16 PM, was 12:26 PM": 10 minutes ago, then "was" and the time now. The screen reader still lists this line from the closing sheet. Home's diaper row now reads "Both" over "10m · 12:16 PM", spoken "Last diaper, pee and poop, 10 minutes ago, at 12:16 PM". Today shows 0 feeds, 1 pee, 1 poop. The top bar's "Couldn't save" comes from the test phone, not the app.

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

- a fresh install with onboarding skipped, then one diaper change with pee and poop, nudged 10 minutes earlier to 12:16 PM

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 394,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 394,711">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 233,552<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,552">

6. after: click at 87,565<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 87,565">

7. after: click at 231,565<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 231,565">

8. after: click at 195,272<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 195,272">

9. after: click at 195,272<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 195,272">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="saving pee and poop, nudged earlier: the final screen">
