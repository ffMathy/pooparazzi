# Introduction · back on the first page can't be tapped

✅ **Holds.** On the first page, "Welcome to Pooparazzi" with "Page 1 of 6", the screen reader reads "Skip · button" and "Next · button", both enabled, and "Back · button, disabled". Back keeps its place under Next but is invisible. Tapping that spot (step 6) left the first page showing, so Back is there but can't be tapped.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: back on the first page can't be tapped
Given the introduction on its first page
Then Skip and Next can be tapped, and Back is there but can't be tapped
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,650<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,650">

3. after: click at 159,650<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,650">

4. after: click at 159,650<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,650">

5. after: click at 159,650<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,650">

6. after: click at 159,650<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,650">

**The screen it ended on**, after: click at 159,650

<img src="final.png" width="512" alt="back on the first page can't be tapped: the final screen">
