# WatchBottle · a second tap within half a second keeps a choice

✅ **Holds.** After two quick taps on Milk, it stayed chosen (seen on the screen after the double tap). A single tap on Milk more than a second later cleared it: Milk's radio circle is now empty, its container is back to the unchosen colour, the same as Formula's, and the screen reader list reads "Milk · radiobutton" with no chosen state.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap within half a second keeps a choice
Given Bottle with nothing chosen
When the parent taps Milk twice within half a second
Then Milk stays chosen
And a tap on Milk a second later clears it
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: scroll up at 227,300<br>
   <img src="step-02.png" width="512" alt="step 2: after: scroll up at 227,300">

3. 👁 watched, 0.6 s after double-click at 200,244<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after double-click at 200,244">

4. 👁 watched, 1.1 s after double-click at 200,244<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after double-click at 200,244">

5. after: double-click at 200,244<br>
   <img src="step-05.png" width="512" alt="step 5: after: double-click at 200,244">

6. 👁 watched, 0.6 s after click at 200,244<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 200,244">

7. 👁 watched, 1.1 s after click at 200,244<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 200,244">

**The screen it ended on**, after: click at 200,244

<img src="final.png" width="512" alt="a second tap within half a second keeps a choice: the final screen">
