# Diapers · saving a pee

✅ **Holds.** After ticking Pee and tapping Save, the sheet closed and Home showed with no receipt on any of the 8 watched screens (0.6 to 4.1 s) or now. The diaper row read "Pee" over "just now · 7:23 AM", then "1m · 7:23 AM" once the clock minute turned. Today counts 1 pee and 0 poop.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: saving a pee
Given the Diaper sheet opened now
When the parent ticks Pee and taps Save
Then the sheet closes and no receipt follows
And Home's diaper row reads "Pee" over the clock minutes since the change ("just now" within its minute) and the change's time
And Today counts 1 pee and 0 poop
```

**Test data**

- a fresh US install with onboarding skipped and nothing logged
- a pee diaper logged at 7:23 AM through the Diaper sheet

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 233,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,553">

6. after: click at 87,566<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 87,566">

7. 👁 watched, 0.6 s after click at 233,648<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 233,648">

8. 👁 watched, 1.1 s after click at 233,648<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 233,648">

9. 👁 watched, 1.6 s after click at 233,648<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 233,648">

10. 👁 watched, 2.1 s after click at 233,648<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 233,648">

11. 👁 watched, 2.6 s after click at 233,648<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.6 s after click at 233,648">

12. 👁 watched, 3.1 s after click at 233,648<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 233,648">

13. 👁 watched, 3.6 s after click at 233,648<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.6 s after click at 233,648">

14. 👁 watched, 4.1 s after click at 233,648<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 4.1 s after click at 233,648">

**The screen it ended on**, after: click at 233,648

<img src="final.png" width="512" alt="saving a pee: the final screen">
