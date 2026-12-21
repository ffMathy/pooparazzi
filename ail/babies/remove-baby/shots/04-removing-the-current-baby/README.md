# RemoveBaby · removing the current baby

❌ **Does not hold.** The app never shows again after a fresh start. After "New: US + a week" and then "New: US" (waited about 21 s, past the stated ~10 s), the phone area stays black. The screen-reader panel only says "(a fresh install: the app starts again)" and the close-up is empty. So I couldn't make two babies, Noa and Ida, with Ida current, nor remove Ida in Settings. I saw no Home top bar reading "Noa".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: removing the current baby
Given two babies, "Noa" and "Ida", with Ida the current baby on Home
When the parent removes Ida in Settings
Then Home shows Noa, its top bar reading "Noa"
```

**Test data**

- typed “Noa”

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 644,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 644,712">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

**The screen it ended on**, after: wait 8 s

<img src="final.png" width="512" alt="removing the current baby: the final screen">
