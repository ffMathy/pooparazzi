# Diapers · saving pee and poop, nudged earlier

✅ **Holds.** After ticking Pee and Poop, tapping −5m twice and Save, the sheet's time read "1:37 PM, was 1:47 PM" (seen on the before-Save screen and still in the read-out). Home's diaper row now reads "Both" over "10m · 1:37 PM", spoken "Last diaper, pee and poop, 10 minutes ago, at 1:37 PM". Today shows 1 pee and 1 poop.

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

- a diaper change with pee and poop, backdated 10 minutes to 1:37 PM on a fresh US install

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 233,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,553">

6. after: wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1 s">

7. after: click at 87,566<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 87,566">

8. after: click at 231,566<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 231,566">

9. after: click at 195,272<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 195,272">

10. after: click at 195,272<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 195,272">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="saving pee and poop, nudged earlier: the final screen">
