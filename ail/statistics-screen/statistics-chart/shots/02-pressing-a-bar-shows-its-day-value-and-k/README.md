# StatisticsChart · pressing a bar shows its day, value and kinds

❌ **Does not hold.** Pressing yesterday's bar does show the readout "Sat 19 Dec · 2" in place of the dates, with the legend "Poop only 2" and "Pee + poop 0". The second press does not take them away. Steps 4 and 5 each pressed the same bar (x 285, y 480) while the readout was showing. After each, and on all four screens watched 0.6 to 2.1 s after the last one, the chart still reads "Sat 19 Dec · 2" with legend "Poop only 2" and "Pee + poop 0". The dates and the averages "Poop only 1.3" and "Pee + poop 0.0" do not come back. The scenario says the second press takes them away.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: pressing a bar shows its day, value and kinds
Given the same poops
When the parent presses yesterday's bar, then presses it again
Then the dates make way for yesterday's short date and "· 2", the legend reads "Poop only 2" and "Pee + poop 0", and the second press takes them away
```

**Test data**

- poop diapers at 09:00 on Wed 16, Thu 17, Fri 18 and Sat 19 Dec, and one more at 13:00 on Sat 19 Dec (now Sun 20 Dec)

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 285,480<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 285,480">

3. after: click at 285,480<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 285,480">

4. after: click at 285,480<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 285,480">

5. 👁 watched, 0.6 s after click at 285,480<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 285,480">

6. 👁 watched, 1.1 s after click at 285,480<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 285,480">

7. 👁 watched, 1.6 s after click at 285,480<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 285,480">

8. 👁 watched, 2.1 s after click at 285,480<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 285,480">

**The screen it ended on**, after: click at 285,480

<img src="final.png" width="512" alt="pressing a bar shows its day, value and kinds: the final screen">
