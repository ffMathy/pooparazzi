# SwitchBaby · each baby has its own sleep

❌ **Does not hold.** The app never opened. After clicking "New: US" twice and waiting about 45 s in total, the phone close-up stays blank. The screen reader pane only says "(a fresh install: the app starts again)". No Home screen, top bar or sleep button ever appeared, so the two babies could not be set up and the sleep buttons could not be checked.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: each baby has its own sleep
Given two babies, "Noa" and "Ida", with Ida the current baby
When the parent starts a sleep for Ida and switches to Noa
Then Home's sleep button reads "Start sleep" for Noa
When the parent switches back to Ida
Then the sleep button reads "Woke up": Ida's sleep is still running
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: wait 10 s

<img src="final.png" width="512" alt="each baby has its own sleep: the final screen">
