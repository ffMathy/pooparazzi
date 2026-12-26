# WatchSide · ticking both sides records their order

✅ **Holds.** After ticking Left then Right, Left was first (spoken "Left, first") and Right second (spoken "Right, second"); the scrolled order line read "Left → Right", spoken "Left then right". Save showed Logged "Breast at 12:04 PM" (the time of the Feed tap) over "Left → Right", spoken "Left then right".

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

- a breast feed at 12:04 PM, left then right, logged on the watch

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 75,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 75,712">

3. after: click at 75,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 75,712">

4. after: click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,271">

5. after: click at 227,264<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,264">

6. after: click at 227,276<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,276">

7. after: click at 227,376<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,376">

8. after: scroll down at 227,330<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll down at 227,330">

9. 👁 watched, 0.4 s after click at 227,500<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.4 s after click at 227,500">

10. 👁 watched, 0.7 s after click at 227,500<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.7 s after click at 227,500">

11. 👁 watched, 1 s after click at 227,500<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1 s after click at 227,500">

12. 👁 watched, 1.3 s after click at 227,500<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.3 s after click at 227,500">

13. 👁 watched, 1.6 s after click at 227,500<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 227,500">

14. 👁 watched, 1.9 s after click at 227,500<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.9 s after click at 227,500">

15. 👁 watched, 2.2 s after click at 227,500<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.2 s after click at 227,500">

16. 👁 watched, 2.5 s after click at 227,500<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.5 s after click at 227,500">

17. 👁 watched, 2.8 s after click at 227,500<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.8 s after click at 227,500">

18. 👁 watched, 3.1 s after click at 227,500<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3.1 s after click at 227,500">

**The screen it ended on**, after: click at 227,500

<img src="final.png" width="512" alt="ticking both sides records their order: the final screen">
