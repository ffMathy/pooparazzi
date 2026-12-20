# StatisticsChart · pressing a bar shows its day, value and kinds

❌ **Does not hold.** The first press on yesterday's bar works: the dates give way to "Sat 19 Dec · 2" and the legend reads "Poop only 2" and "Pee + poop 0". The second press on the same bar does not take them away. After several press-pairs (steps 4–7) the screen still shows "Sat 19 Dec · 2", "Poop only 2" and "Pee + poop 0" instead of the range's dates with "Poop only 1.3" and "Pee + poop 0.0". The spec says the pick stays until the same bar is pressed again. Possible cause: the pointer stays over the bar after the click, so the hover may pick it again straight away.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: pressing a bar shows its day, value and kinds
Given the same poops
When the parent presses yesterday's bar, then presses it again
Then the dates make way for yesterday's short date and "· 2", the legend reads "Poop only 2" and "Pee + poop 0", and the second press takes them away
```

**Test data**

- poops at 09:00 on 16, 17, 18 and 19 Dec and at 13:00 on 19 Dec (yesterday), logged as 'poop 4d 09:00; poop 3d 09:00; poop 2d 09:00; poop 1d 09:00; poop 1d 13:00'

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 285,480<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 285,480">

**The screen it ended on**, after: click at 285,480

<img src="final.png" width="512" alt="pressing a bar shows its day, value and kinds: the final screen">
