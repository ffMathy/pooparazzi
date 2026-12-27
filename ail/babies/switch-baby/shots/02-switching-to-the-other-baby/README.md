# SwitchBaby · switching to the other baby

✅ **Holds.** With the Switch baby sheet open and Noa chosen, one tap on Ida closed the sheet: Home shows with no sheet or scrim, the top bar reads "Ida", and the screen reader list says "Ida. Switch baby · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: switching to the other baby
Given the Switch baby sheet with Noa chosen
When the parent taps Ida
Then the sheet closes and the top bar is spoken "Ida. Switch baby"
```

**Test data**

- two babies, "Noa" and "Ida", with Noa the current baby before the switch

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 150,648

<img src="final.png" width="512" alt="switching to the other baby: the final screen">
