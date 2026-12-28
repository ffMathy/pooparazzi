# EditSheet · Cancel keeps the entry as it was

✅ **Holds.** With Fell asleep nudged −5m (12:55 PM, was 1:00 PM), tapping Cancel closed the sheet: History is shown on "Yesterday · Sat 26 Dec" and the row still reads "Sleep · 1h 00m" over "1:00 PM – 2:00 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Cancel keeps the entry as it was
Given the edit sheet of a sleep yesterday from 1:00 PM to 2:00 PM, Fell asleep nudged −5m
When the parent taps Cancel
Then the sheet closes and the row still reads "Sleep · 1h 00m" over "1:00 PM – 2:00 PM"
```

**Test data**

- a sleep yesterday (Sat 26 Dec) from 1:00 PM to 2:00 PM, logged on a fresh US install
- Fell asleep nudged −5m to 12:55 PM in the edit sheet, not saved

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 357,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 357,712">

3. after: click at 204,27<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 204,27">

4. after: click at 36,78<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 36,78">

5. after: click at 159,298<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,298">

6. after: click at 52,235<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,235">

7. 👁 watched, 0.6 s after click at 60,615<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 60,615">

8. 👁 watched, 1.1 s after click at 60,615<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 60,615">

9. 👁 watched, 1.6 s after click at 60,615<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 60,615">

**The screen it ended on**, after: click at 60,615

<img src="final.png" width="512" alt="Cancel keeps the entry as it was: the final screen">
