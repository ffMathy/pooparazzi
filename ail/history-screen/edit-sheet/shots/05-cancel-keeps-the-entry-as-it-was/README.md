# EditSheet · Cancel keeps the entry as it was

✅ **Holds.** After nudging Fell asleep −5m and tapping Cancel, the edit sheet is gone: History shows Yesterday · Sat 19 Dec, and TalkBack lists no sheet. The row still reads "Sleep · 1h 00m" over "1:00 PM – 2:00 PM", and the summary still says 1h 00m sleep.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Cancel keeps the entry as it was
Given the edit sheet of a sleep yesterday from 1:00 PM to 2:00 PM, Fell asleep nudged −5m
When the parent taps Cancel
Then the sheet closes and the row still reads "Sleep · 1h 00m" over "1:00 PM – 2:00 PM"
```

**Test data**

- a fresh US install with one sleep logged yesterday (Sat 19 Dec) from 1:00 PM to 2:00 PM

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 204,26<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 204,26">

4. after: click at 36,78<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 36,78">

5. after: click at 159,298<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,298">

6. after: click at 52,234<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,234">

7. after: click at 60,614<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 60,614">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="Cancel keeps the entry as it was: the final screen">
