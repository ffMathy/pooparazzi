# EditSheet · Cancel keeps the entry as it was

✅ **Holds.** After tapping Cancel on the edit sheet with Fell asleep nudged −5m, the sheet closed and the History row still reads "Sleep · 1h 00m" over "1:00 PM – 2:00 PM". TalkBack reads it the same way: "Sleep, 1 hour, 1:00 PM to 2:00 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Cancel keeps the entry as it was
Given the edit sheet of a sleep yesterday from 1:00 PM to 2:00 PM, Fell asleep nudged −5m
When the parent taps Cancel
Then the sheet closes and the row still reads "Sleep · 1h 00m" over "1:00 PM – 2:00 PM"
```

**Test data**

- a sleep yesterday (Fri 18 Dec) from 1:00 PM to 2:00 PM, already in History

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 60,614<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 60,614">

3. after: click at 160,297<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,297">

4. after: click at 52,237<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,237">

5. after: click at 60,614<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 60,614">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="Cancel keeps the entry as it was: the final screen">
