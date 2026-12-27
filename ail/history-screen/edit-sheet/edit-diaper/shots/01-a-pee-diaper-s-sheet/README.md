# EditDiaper · a pee diaper's sheet

✅ **Holds.** Tapping the Pee row on yesterday opened a sheet titled "Edit diaper" (Yesterday · Sat 26 Dec) with a single Time block, whose day reads "Yesterday" and whose time reads "9:00 AM", and with the Pee (ticked) and Poop (unticked) tiles below it.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a pee diaper's sheet
Given a pee diaper yesterday at 9:00 AM
When the parent taps its row on yesterday
Then "Edit diaper" opens with one Time block reading "Yesterday" and 9:00 AM, and Pee and Poop
```

**Test data**

- typed “pee 1d 09:00”
- a pee diaper logged yesterday (Sat 26 Dec) at 9:00 AM, on a fresh US install

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “pee 1d 09:00” at 630,444<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “pee 1d 09:00” at 630,444">

3. 👁 watched, 3.2 s after click at 356,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.2 s after click at 356,712">

4. 👁 watched, 6.2 s after click at 356,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.2 s after click at 356,712">

5. 👁 watched, click at 204,27<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 204,27">

6. after: click at 356,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 356,712">

7. after: click at 36,78<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 36,78">

8. 👁 watched, 1.1 s after click at 160,298<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 160,298">

9. 👁 watched, 2.1 s after click at 160,298<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 160,298">

**The screen it ended on**, after: click at 160,298

<img src="final.png" width="512" alt="a pee diaper's sheet: the final screen">
