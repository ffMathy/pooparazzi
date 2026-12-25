# EditSheet · a nudge shows what the time was

✅ **Holds.** After one tap on −5m under Fell asleep, the sheet read 12:55 PM with "was 1:00 PM" and "Duration 1h 05m · was 1h 00m". After Save the sheet closed and History, on Yesterday · Thu 24 Dec, lists "Sleep · 1h 05m" over "12:55 PM – 2:00 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a nudge shows what the time was
Given the edit sheet of a sleep yesterday from 1:00 PM to 2:00 PM
When the parent taps −5m under Fell asleep
Then Fell asleep reads 12:55 PM and "was 1:00 PM", and "Duration 1h 05m · was 1h 00m"
And Save lists "Sleep · 1h 05m" over "12:55 PM – 2:00 PM"
```

**Test data**

- a sleep yesterday (Thu 24 Dec) from 1:00 PM to 2:00 PM, saved as 12:55 PM – 2:00 PM by the scenario

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 52,234<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 52,234">

3. 👁 watched, 0.6 s after click at 234,615<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 234,615">

4. 👁 watched, 1.1 s after click at 234,615<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 234,615">

5. 👁 watched, 1.6 s after click at 234,615<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 234,615">

6. 👁 watched, 2.1 s after click at 234,615<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 234,615">

7. 👁 watched, 2.6 s after click at 234,615<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.6 s after click at 234,615">

8. 👁 watched, 3.1 s after click at 234,615<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 234,615">

**The screen it ended on**, after: click at 234,615

<img src="final.png" width="512" alt="a nudge shows what the time was: the final screen">
