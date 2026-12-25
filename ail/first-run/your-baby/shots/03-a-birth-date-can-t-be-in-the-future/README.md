# YourBaby · a birth date can't be in the future

✅ **Holds.** The picker opened from Your baby was titled "Birth date" and showed the current month, December 2026, with today (25) circled. Tomorrow (26) was greyed out, and tapping it selected nothing (the current selection stayed None). After Cancel the picker closed and the pill still reads "Add birth date".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a birth date can't be in the future
Given the birth date picker open on Your baby
Then it is titled "Birth date", shows the current month, and tomorrow can't be tapped
When the parent taps Cancel
Then the pill still reads "Add birth date"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, click at 84,204<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, click at 84,204">

3. 👁 watched, click at 277,321<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 277,321">

4. 👁 watched, 0.6 s after click at 277,321<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 277,321">

5. 👁 watched, click at 216,438<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 216,438">

6. 👁 watched, 0.6 s after click at 216,438<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 216,438">

7. 👁 watched, 1.1 s after click at 216,438<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 216,438">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a birth date can't be in the future: the final screen">
