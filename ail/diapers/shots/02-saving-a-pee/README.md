# Diapers · saving a pee

✅ **Holds.** After ticking Pee and tapping Save, the Diaper sheet closed and no receipt appeared on any of the screens watched for about 4 s. Home's diaper row reads "Pee" over "1m · 4:16 AM": the sheet was opened at 4:16 AM and the phone's clock is now 4:17 AM, so 1 clock minute is right. Today shows 1 pee and 0 poop.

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
- one pee diaper logged at 4:16 AM through the Diaper sheet

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 160,429">

6. 👁 watched, click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 288,23">

7. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.2 s after click at 288,23">

8. 👁 watched, click at 233,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 233,553">

9. 👁 watched, 0.6 s after click at 233,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 233,553">

10. 👁 watched, 1.1 s after click at 233,553<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 233,553">

11. 👁 watched, click at 87,566<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, click at 87,566">

12. after: click at 359,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 359,712">

13. 👁 watched, 0.6 s after click at 234,647<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 234,647">

14. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 234,647">

15. 👁 watched, 1.6 s after click at 234,647<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 234,647">

16. 👁 watched, 2.1 s after click at 234,647<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 234,647">

17. 👁 watched, 2.6 s after click at 234,647<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.6 s after click at 234,647">

18. 👁 watched, 3.1 s after click at 234,647<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after click at 234,647">

19. 👁 watched, 3.6 s after click at 234,647<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.6 s after click at 234,647">

20. 👁 watched, 4.1 s after click at 234,647<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 4.1 s after click at 234,647">

**The screen it ended on**, after: click at 234,647

<img src="final.png" width="512" alt="saving a pee: the final screen">
