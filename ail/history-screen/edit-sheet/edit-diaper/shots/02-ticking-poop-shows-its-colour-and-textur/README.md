# EditDiaper · ticking Poop shows its colour and texture

✅ **Holds.** After ticking Poop, the sheet showed "Colour" with Yellow, Green, Brown, Black, Red and Pale, and "Texture" with Watery, Seedy, Mushy, Formed and Hard. After Save, the sheet closed and yesterday (Fri 25 Dec) lists "Pee + poop" at 9:00 AM.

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

- a pee diaper logged yesterday (Fri 25 Dec) at 9:00 AM, changed to Pee + poop in its edit sheet

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 231,313<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 231,313">

3. 👁 watched, 0.6 s after click at 234,615<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 234,615">

4. 👁 watched, 1.1 s after click at 234,615<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 234,615">

5. 👁 watched, 1.6 s after click at 234,615<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 234,615">

6. 👁 watched, 2.1 s after click at 234,615<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 234,615">

**The screen it ended on**, after: click at 234,615

<img src="final.png" width="512" alt="ticking Poop shows its colour and texture: the final screen">
