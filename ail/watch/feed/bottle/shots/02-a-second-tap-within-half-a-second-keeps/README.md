# WatchBottle · a second tap within half a second keeps a choice

✅ **Holds.** After two taps on Milk within half a second, Milk stayed chosen (seen on the screen before the last tap). After one more tap over a second later, Milk's radio circle is empty and the screen reader list reads just "Milk · radiobutton", so the choice was cleared.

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

- an unsaved Bottle entry at 12:28 AM, with Milk chosen by a double tap and then cleared by a later single tap

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: scroll up at 227,345<br>
   <img src="step-02.png" width="512" alt="step 2: after: scroll up at 227,345">

3. after: double-click at 200,208<br>
   <img src="step-03.png" width="512" alt="step 3: after: double-click at 200,208">

**The screen it ended on**, after: click at 200,208

<img src="final.png" width="512" alt="a second tap within half a second keeps a choice: the final screen">
