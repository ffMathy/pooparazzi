# YourBaby · going back skips your baby

✅ **Holds.** After going back from Your baby with "Noa" typed, the introduction followed (Page 1 of 6); after skipping it, Home's top bar reads "Baby", not "Noa".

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
- a new US install with "Noa" typed in the Name field on Your baby, not saved

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: type “Noa” at 159,151<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “Noa” at 159,151">

4. after: click at 52,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,712">

**The screen it ended on**, after: click at 288,23

<img src="final.png" width="512" alt="going back skips your baby: the final screen">
