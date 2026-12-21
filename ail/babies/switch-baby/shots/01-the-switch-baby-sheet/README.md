# SwitchBaby · the switch baby sheet

❌ **Does not hold.** The app never opened its Home screen. After two 'New: US' fresh installs and about 20 s of waiting since the second, the phone close-up is still blank. The screen reader still reads only "(a fresh install: the app starts again)". So there is no top bar, no switch-baby button and no sheet to check.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the switch baby sheet
Given two babies, "Noa" and "Ida", with Noa the current baby on Home
When the parent taps the top bar's button spoken "Noa. Switch baby"
Then a sheet titled "Switch baby" lists Noa and Ida, with Noa chosen, and Cancel
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: wait 6 s

<img src="final.png" width="512" alt="the switch baby sheet: the final screen">
