# Diapers · saving pee and poop, nudged earlier

✅ **Holds.** Before Save the sheet's time read "11:07 AM · was 11:17 AM", which is 10 minutes ago followed by "was" and the time it opened. After Save, Home's diaper row reads "Both" over "10m · 11:07 AM" (spoken "Last diaper, pee and poop, 10 minutes ago, at 11:07 AM"), and Today shows 1 pee and 1 poop. A "Couldn't save · Tap to retry" item is in the screen-reader list; the scenario says nothing about it.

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

- deleted two earlier diaper entries in History (11:15 AM Pee, 11:06 AM Pee+poop) to start from a Home with no diaper row
- a diaper change with Pee and Poop ticked, backdated from 11:17 AM to 11:07 AM

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 233,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 233,553">

3. after: click at 87,565<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 87,565">

4. after: click at 231,565<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 231,565">

5. after: click at 195,272<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 195,272">

6. after: click at 195,272<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 195,272">

7. after: click at 233,647<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 233,647">

8. after: click at 204,26<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 204,26">

9. after: click at 159,298<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,298">

10. after: click at 263,59<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 263,59">

11. after: click at 159,298<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,298">

12. after: click at 263,59<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 263,59">

13. after: click at 26,26<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 26,26">

14. after: click at 233,553<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 233,553">

15. after: click at 87,565<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 87,565">

16. after: click at 231,565<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 231,565">

17. after: click at 195,272<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 195,272">

18. after: click at 195,272<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 195,272">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="saving pee and poop, nudged earlier: the final screen">
