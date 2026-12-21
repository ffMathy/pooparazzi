# EditDiaper · a pee diaper's sheet

✅ **Holds.** After tapping yesterday's Pee 9:00 AM row, the "Edit diaper" sheet is open (subtitle "Yesterday · Sun 20 Dec"). It has one Time block: the day picker reads "Yesterday" and the time reads 9:00 AM, with -5m/-1m/+1m/+5m below it. Under that are the Pee tile (ticked) and the Poop tile (unticked).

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
- a pee diaper logged yesterday (Sun 20 Dec) at 09:00 on a fresh US install

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “pee 1d 09:00” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “pee 1d 09:00” at 640,519">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “pee 1d 09:00” at 640,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “pee 1d 09:00” at 640,527">

5. after: click at 363,711<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,711">

6. after: click at 204,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 204,27">

7. after: click at 36,78<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 36,78">

**The screen it ended on**, after: click at 159,298

<img src="final.png" width="512" alt="a pee diaper's sheet: the final screen">
