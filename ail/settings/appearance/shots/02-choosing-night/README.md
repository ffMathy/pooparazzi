# Appearance · choosing night

✅ **Holds.** Starting from Settings with Auto chosen, tapping Night made Night the chosen segment (filled, with a check), and Auto and Day were not chosen. After going back to Home and opening Settings again, Night is still filled with its check, and Auto and Day have no fill or check.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: choosing night
Given Settings with Auto chosen
When the parent taps Night
Then Night is chosen, and Auto and Day are not
And it is still chosen after going back to Home and opening Settings again
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,485<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,485">

3. after: click at 26,27<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 26,27">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

**The screen it ended on**, after: click at 289,27

<img src="final.png" width="512" alt="choosing night: the final screen">
