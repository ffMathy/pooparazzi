# FirstRun · a new install starts with your baby

✅ **Holds.** After New: US (a fresh install with nothing logged), the app shows "Your baby" with the Name field, "Add birth date", "Continue" and "Skip for now", not Home. It was the only screen seen from 1.1 s to 10.1 s after the click, and no account, sign-in or backup question appeared before it or on it.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new install starts with your baby
Given a new install with nothing logged
When the app opens
Then "Your baby" shows, not Home
And nothing about an account or a backup is asked first
```

**Test data**

- a fresh US install with nothing logged (New: US, Logs box empty, "+ a week" and "+ backup" off)

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,712">

3. 👁 watched, 1.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 359,712">

4. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 2.1 s after click at 359,712">

5. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.1 s after click at 359,712">

6. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 4.1 s after click at 359,712">

7. 👁 watched, 5.1 s after click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 5.1 s after click at 359,712">

8. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 6.1 s after click at 359,712">

9. 👁 watched, 7.1 s after click at 359,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 7.1 s after click at 359,712">

10. 👁 watched, 8.1 s after click at 359,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 8.1 s after click at 359,712">

11. 👁 watched, 9.1 s after click at 359,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 9.1 s after click at 359,712">

12. 👁 watched, 10.1 s after click at 359,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 10.1 s after click at 359,712">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a new install starts with your baby: the final screen">
