# PoopDetails · poop reveals its colour and texture

✅ **Holds.** With Poop ticked (checkbox shown checked, sheet time is now since +5m is disabled), "Colour" shows Yellow, Green, Brown, Black, Red, Pale and "Texture" shows Watery, Seedy, Mushy, Formed, Hard. No chip is filled or checked (screen reader reads them as plain buttons), and no hint text shows under the chips.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: poop reveals its colour and texture
Given the Diaper sheet opened now
When the parent ticks Poop
Then "Colour" offers Yellow, Green, Brown, Black, Red and Pale, and "Texture" offers Watery, Seedy, Mushy, Formed and Hard
And none of them is picked, and no hint shows
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 233,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 233,553">

**The screen it ended on**, after: click at 231,566

<img src="final.png" width="512" alt="poop reveals its colour and texture: the final screen">
