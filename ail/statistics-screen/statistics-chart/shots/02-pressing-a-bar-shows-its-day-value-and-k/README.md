# StatisticsChart · pressing a bar shows its day, value and kinds

✅ **Holds.** The first press on yesterday's bar replaced the dates with "Tue 22 Dec · 2" and the legend read "Poop only 2" and "Pee + poop 0". The second press took them away: the chart shows "23 Nov" and "22 Dec" again and the legend is back to "Poop only 1.3" and "Pee + poop 0.0".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: pressing a bar shows its day, value and kinds
Given the same poops
When the parent presses yesterday's bar, then presses it again
Then the dates make way for yesterday's short date and "· 2", the legend reads "Poop only 2" and "Pee + poop 0", and the second press takes them away
```

**Test data**

- poop diapers at 9:00 AM on Sat 19, Sun 20, Mon 21 and Tue 22 Dec (the last four days, now being Wed 23 Dec)
- one more poop diaper at 1:00 PM yesterday, Tue 22 Dec

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 285,480<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 285,480">

**The screen it ended on**, after: click at 285,480

<img src="final.png" width="512" alt="pressing a bar shows its day, value and kinds: the final screen">
