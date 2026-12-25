# Appearance · choosing day

✅ **Holds.** With Night chosen in Settings, one tap on Day made Day the chosen segment: it is filled and has a check before its label. Night has no fill and no check, and neither does Auto. The screen also turned to the light Day theme.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: choosing day
Given Settings with Night chosen
When the parent taps Day
Then Day is chosen, and Night is not
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: wait 2 s

<img src="final.png" width="512" alt="choosing day: the final screen">
