# YourBaby · a birth date can't be in the future

✅ **Holds.** The picker was titled "Birth date" and showed December 2026, the current month; tapping tomorrow (25) selected nothing. After tapping Cancel, Your baby shows again and the pill still reads "Add birth date".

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

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 84,204<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 84,204">

5. 👁 watched, 1.1 s after click at 84,204<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 84,204">

6. 👁 watched, click at 238,321<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 238,321">

7. 👁 watched, 0.6 s after click at 238,321<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 238,321">

8. 👁 watched, click at 216,438<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 216,438">

9. 👁 watched, 0.6 s after click at 216,438<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 216,438">

10. 👁 watched, 1.1 s after click at 216,438<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 216,438">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a birth date can't be in the future: the final screen">
