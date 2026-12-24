# PoopDetails · black and pale poop show the hint, other colours don't

✅ **Holds.** With Poop ticked, picking Black showed the hint "Pale, red or black poop can be a reason to call your doctor or health visitor.", and picking Pale showed it too. Picking Yellow removed it, and it stayed away for Green and for Brown: the screen now shows Brown picked with a check and Texture directly under the colour chips, with no hint.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: black and pale poop show the hint, other colours don't
Given the Diaper sheet with Poop ticked
When the parent picks Black, then Pale, then Yellow, then Green, then Brown
Then the hint shows for Black and for Pale, and not for Yellow, Green or Brown
```

**Test data**

- an unsaved Diaper sheet at 5:35 AM with Poop ticked, its colour changed from Black to Pale, Yellow, Green and Brown

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 56,483<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 56,483">

3. after: click at 202,441<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 202,441">

4. after: click at 60,402<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 60,402">

5. after: click at 145,444<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 145,444">

**The screen it ended on**, after: click at 230,444

<img src="final.png" width="512" alt="black and pale poop show the hint, other colours don't: the final screen">
