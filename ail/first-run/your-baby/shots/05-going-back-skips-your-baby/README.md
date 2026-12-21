# YourBaby · going back skips your baby

✅ **Holds.** With "Noa" typed on Your baby, going Back led to the introduction (page 1 of 6). After skipping it, Home's top bar reads "Baby", and the screen reader also lists "Baby". The name was not saved.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: going back skips your baby
Given a new install on Your baby with "Noa" typed
When the parent goes back
Then the introduction follows, and afterwards Home's top bar reads "Baby"
```

**Test data**

- typed “Noa”
- a new install (US) with "Noa" typed in Your baby's Name field, then left with Back

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: type “Noa” at 159,150<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “Noa” at 159,150">

4. after: click at 175,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 175,712">

**The screen it ended on**, after: click at 288,23

<img src="final.png" width="512" alt="going back skips your baby: the final screen">
