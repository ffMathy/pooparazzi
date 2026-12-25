# Feeds · opening the Feed sheet

✅ **Holds.** Tapping Feed on awake Home with "No feeds yet" opened the sheet "Feed" over the time now, 10:46 PM, with Cancel. It offers −15m, −10m, −5m and +5m; +5m is dimmed and the screen reader list reads "5 minutes later · button, disabled". The rows are Breast "Then the sides, if you like", Bottle "Then milk or formula and the amount, if you like", Food and Just the time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: opening the Feed sheet
Given the baby is awake on Home with nothing logged
When the parent taps Feed
Then the sheet "Feed" opens over the time now, with Cancel
And it offers the nudges −15m, −10m, −5m and +5m, of which +5m can't be tapped
And it offers Breast "Then the sides, if you like", Bottle "Then milk or formula and the amount, if you like", Food and Just the time
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. 👁 watched, 1.1 s after click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 288,23">

4. 👁 watched, 2.1 s after click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 2.1 s after click at 288,23">

5. 👁 watched, click at 26,27<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 26,27">

6. after: click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,23">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. 👁 watched, 0.6 s after click at 88,553<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 88,553">

9. 👁 watched, 1.1 s after click at 88,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 88,553">

10. 👁 watched, 1.6 s after click at 88,553<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 88,553">

11. 👁 watched, scroll down at 600,120<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, scroll down at 600,120">

**The screen it ended on**, after: click at 88,553

<img src="final.png" width="512" alt="opening the Feed sheet: the final screen">
