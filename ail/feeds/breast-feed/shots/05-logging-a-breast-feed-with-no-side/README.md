# BreastFeed · logging a breast feed with no side

✅ **Holds.** On the Breast step at 2:45 PM with Left and Right unticked and the order reading "No side", one tap on Log feed closed the sheet. The Lamp now reads "Last fed" over "just now", with "2:45 PM · Breast" below; the screen reader list says "Last feed, breast, just now, at 2:45 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a breast feed with no side
Given the Breast step with nothing ticked
When the parent taps Log feed
Then the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) with the feed's time and "Breast"
```

**Test data**

- a breast feed with no side, logged at 2:45 PM
- an earlier breast feed at 2:25 PM, Left → Right, left by a previous scenario

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. 👁 watched, 0.6 s after click at 234,647<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 234,647">

5. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 234,647">

6. 👁 watched, 1.6 s after click at 234,647<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 234,647">

7. 👁 watched, 2.1 s after click at 234,647<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 234,647">

8. 👁 watched, 2.6 s after click at 234,647<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.6 s after click at 234,647">

9. 👁 watched, 3.1 s after click at 234,647<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.1 s after click at 234,647">

**The screen it ended on**, after: click at 234,647

<img src="final.png" width="512" alt="logging a breast feed with no side: the final screen">
