# StatisticsChart · pressing a bar shows its day, value and kinds

✅ **Holds.** Pressing yesterday's bar replaced the dates with "Fri 25 Dec · 2" and the legend read "Poop only 2" and "Pee + poop 0". Pressing it again took them away: the chart shows "26 Nov" and "25 Dec" again, and the legend is back to "Poop only 1.3" and "Pee + poop 0.0".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: pressing a bar shows its day, value and kinds
Given the same poops
When the parent presses yesterday's bar, then presses it again
Then the dates make way for yesterday's short date and "· 2", the legend reads "Poop only 2" and "Pee + poop 0", and the second press takes them away
```

**Test data**

- poop diapers at 9:00 AM on each of the last four days (22, 23, 24 and 25 Dec)
- one more poop diaper at 1:00 PM yesterday (25 Dec)

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 285,480<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 285,480">

3. 👁 watched, 1.1 s after click at 285,480<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 285,480">

4. 👁 watched, click at 285,480<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 285,480">

5. 👁 watched, 0.6 s after click at 285,480<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 285,480">

6. 👁 watched, 1.1 s after click at 285,480<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 285,480">

7. 👁 watched, 1.6 s after click at 285,480<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 285,480">

**The screen it ended on**, after: click at 285,480

<img src="final.png" width="512" alt="pressing a bar shows its day, value and kinds: the final screen">
