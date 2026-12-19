# Diapers · saving a pee

✅ **Holds.** After Save the Diaper sheet is gone and no receipt shows on any of the four screens watched (0.6–2.1 s). Home's diaper row reads "Pee" over "just now · 11:05 PM" (spoken "Last diaper, pee, just now, at 11:05 PM"). Today reads 0 feeds, 1 pee, 0 poop. The "Couldn't save" item is the phone's sync indicator, which the harness explains, not a receipt.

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

- a fresh US install with onboarding skipped, then one diaper change logged with only Pee ticked at 11:05 PM

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 233,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,553">

6. after: click at 87,566<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 87,566">

7. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 233,647">

8. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 233,647">

9. 👁 watched, 1.6 s after click at 233,647<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 233,647">

10. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 233,647">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="saving a pee: the final screen">
