# StatisticsChart · pressing a bar shows its day, value and kinds

✅ **Holds.** After pressing yesterday's bar, the screen before step 4 showed the readout "Sun 20 Dec · 2" in place of the dates, and the legend read "Poop only 2" and "Pee + poop 0". The second press took these away: the screen now shows "21 Nov" and "20 Dec" again, with the legend "Poop only 1.3" and "Pee + poop 0.0".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: pressing a bar shows its day, value and kinds
Given the same poops
When the parent presses yesterday's bar, then presses it again
Then the dates make way for yesterday's short date and "· 2", the legend reads "Poop only 2" and "Pee + poop 0", and the second press takes them away
```

**Test data**

- poop diapers at 09:00 on Thu 17, Fri 18, Sat 19 and Sun 20 Dec, and another at 13:00 on Sun 20 Dec (today being Mon 21 Dec)

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 285,470<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 285,470">

3. after: click at 285,470<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 285,470">

4. after: click at 285,470<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 285,470">

**The screen it ended on**, after: click at 285,470

<img src="final.png" width="512" alt="pressing a bar shows its day, value and kinds: the final screen">
