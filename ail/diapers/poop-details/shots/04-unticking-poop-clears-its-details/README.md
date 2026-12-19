# PoopDetails · unticking poop clears its details

✅ **Holds.** After unticking Poop, the sheet shrank and Colour and Texture were gone (the Poop tile moved down to y≈566, with nothing under it). After ticking Poop again, Colour and Texture are back with every chip unpicked: Pale and Seedy are plain outlined chips, not filled, and the screen reader reads them as plain buttons. No hint shows.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: unticking poop clears its details
Given the Diaper sheet with Poop ticked, Pale and Seedy picked
When the parent unticks Poop
Then Colour and Texture are gone
And when Poop is ticked again, neither Pale nor Seedy is picked
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 202,483<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 202,483">

3. after: click at 144,511<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 144,511">

4. after: click at 231,306<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 231,306">

**The screen it ended on**, after: click at 231,566

<img src="final.png" width="512" alt="unticking poop clears its details: the final screen">
