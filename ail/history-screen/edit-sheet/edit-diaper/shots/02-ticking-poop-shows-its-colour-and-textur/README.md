# EditDiaper · ticking Poop shows its colour and texture

✅ **Holds.** Ticking Poop in the edit sheet showed "Colour" with Yellow, Green, Brown, Black, Red and Pale, and "Texture" with Watery, Seedy, Mushy, Formed and Hard (checked on the screen before Save). After Save, History for Yesterday · Tue 22 Dec lists "Pee + poop" at 9:00 AM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: ticking Poop shows its colour and texture
Given the edit sheet of a pee diaper yesterday at 9:00 AM
When the parent ticks Poop
Then "Colour" offers Yellow, Green, Brown, Black, Red and Pale, and "Texture" Watery, Seedy, Mushy, Formed and Hard
And Save lists "Pee + poop" at 9:00 AM
```

**Test data**

- a pee diaper logged yesterday (Tue 22 Dec) at 9:00 AM, on a new US phone

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 231,313<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 231,313">

**The screen it ended on**, after: click at 234,615

<img src="final.png" width="512" alt="ticking Poop shows its colour and texture: the final screen">
