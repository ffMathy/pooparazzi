# StatisticsChart · pressing a bar shows its day, value and kinds

❌ **Does not hold.** After pressing yesterday's bar (the tallest bar, at x≈285 in the Poop chart), the screens watched for 1.6 s still show the dates "20 Nov" and "19 Dec" under the chart, and the legend still reads "Poop only 1.3" and "Pee + poop 0.0". The scenario says the dates make way for yesterday's short date and "· 2" ("Sat 19 Dec · 2"), with the legend reading "Poop only 2" and "Pee + poop 0". The readout never appeared on any of the six presses, and the other bars never faded either.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: pressing a bar shows its day, value and kinds
Given the same poops
When the parent presses yesterday's bar, then presses it again
Then the dates make way for yesterday's short date and "· 2", the legend reads "Poop only 2" and "Pee + poop 0", and the second press takes them away
```

**Test data**

- poop diapers at 9:00 on Wed 16 to Sat 19 Dec, and one more at 13:00 on Sat 19 Dec (the phone's now is Sun 20 Dec 06:35)

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 285,480<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 285,480">

3. after: click at 285,480<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 285,480">

4. after: click at 285,480<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 285,480">

5. after: click at 285,480<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 285,480">

6. 👁 watched, 0.6 s after click at 285,480<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 285,480">

7. 👁 watched, 1.1 s after click at 285,480<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 285,480">

8. 👁 watched, click at 285,480<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 285,480">

9. 👁 watched, 0.6 s after click at 285,480<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 285,480">

10. 👁 watched, 1.1 s after click at 285,480<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 285,480">

11. 👁 watched, 1.6 s after click at 285,480<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 285,480">

**The screen it ended on**, after: click at 285,480

<img src="final.png" width="512" alt="pressing a bar shows its day, value and kinds: the final screen">
