# Appearance · choosing day

✅ **Holds.** After tapping Day, the Day segment shows the ✓ check and the chosen fill, and Night (and Auto) are unchecked with no fill. The TalkBack list reads "Night · radiobutton" and "Day · selected · radiobutton".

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

**The screen it ended on**, after: click at 256,484

<img src="final.png" width="512" alt="choosing day: the final screen">
