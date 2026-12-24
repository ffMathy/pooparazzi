# WatchSide · ticking both sides records their order

✅ **Holds.** Left was ticked first (badge 1, spoken "Left, first") and Right second (badge 2, spoken "Right, second"). The order line read "Left → Right", spoken "Left then right". After Save, Logged showed "Breast at 6:03 PM", the time of the Feed tap, over "Left → Right", spoken "Left then right".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: ticking both sides records their order
Given Side, opened just now
When the parent ticks Left and then Right
Then Left is ticked first, spoken "Left, first", and Right second, spoken "Right, second"
And the order line reads "Left → Right", spoken "Left then right"
And Save shows Logged "Breast at" the time of the Feed tap over "Left → Right", spoken "Left then right"
```

**Test data**

- a breast feed at 6:03 PM, left then right, logged on the watch

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 76,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 76,712">

3. after: click at 227,264<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,264">

4. after: click at 227,276<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,276">

5. after: click at 227,376<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,376">

6. after: scroll down at 227,330<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 227,330">

7. 👁 watched, 0.6 s after click at 227,500<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 227,500">

8. 👁 watched, 1.1 s after click at 227,500<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 227,500">

9. 👁 watched, 1.6 s after click at 227,500<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 227,500">

10. 👁 watched, 2.1 s after click at 227,500<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 227,500">

11. 👁 watched, 2.6 s after click at 227,500<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.6 s after click at 227,500">

12. 👁 watched, 3.1 s after click at 227,500<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 227,500">

**The screen it ended on**, after: click at 227,500

<img src="final.png" width="512" alt="ticking both sides records their order: the final screen">
