# StatisticsChart · pressing a bar shows its day, value and kinds

❌ **Does not hold.** I pressed yesterday's bar (Sun 20 Dec, the tall bar at the right edge of Poop's chart) and hovered over it. The chart never changed: under the plot it still reads "21 Nov" and "20 Dec", the other bars do not fade, and the legend still reads "Poop only 1.3" and "Pee + poop 0.0". The scenario says the dates make way for yesterday's short date and "· 2" (e.g. "Sun 20 Dec · 2") and the legend reads "Poop only 2" and "Pee + poop 0". Without the first press showing the readout, the second press's taking it away can't be shown either.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: pressing a bar shows its day, value and kinds
Given the same poops
When the parent presses yesterday's bar, then presses it again
Then the dates make way for yesterday's short date and "· 2", the legend reads "Poop only 2" and "Pee + poop 0", and the second press takes them away
```

**Test data**

- poop diapers at 9:00 on Thu 17, Fri 18, Sat 19 and Sun 20 Dec, and one more at 13:00 on Sun 20 Dec (now Mon 21 Dec 07:28)

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 285,470<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 285,470">

3. after: click at 285,470<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 285,470">

4. after: click at 285,470<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 285,470">

5. after: click at 285,470<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 285,470">

6. 👁 watched, 0.6 s after click at 285,470<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 285,470">

7. 👁 watched, click at 285,470<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 285,470">

8. 👁 watched, 0.6 s after click at 285,470<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 285,470">

9. 👁 watched, hover over at 285,495<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, hover over at 285,495">

10. 👁 watched, 0.6 s after hover over at 285,495<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after hover over at 285,495">

11. 👁 watched, 1.1 s after hover over at 285,495<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after hover over at 285,495">

12. 👁 watched, 1.6 s after hover over at 285,495<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after hover over at 285,495">

**The screen it ended on**, after: click at 285,470

<img src="final.png" width="512" alt="pressing a bar shows its day, value and kinds: the final screen">
