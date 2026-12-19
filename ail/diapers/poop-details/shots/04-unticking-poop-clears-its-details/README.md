# PoopDetails · unticking poop clears its details

✅ **Holds.** After unticking Poop, the Colour and Texture sections went away (seen after step 9). With Poop ticked again (checkbox ticked), Colour and Texture show their chips with none picked: Pale has only its plain swatch and Seedy has no check or fill.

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

- a Diaper sheet with Poop ticked and Pale and Seedy picked, then Poop unticked and ticked again

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 201,483<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 201,483">

3. after: click at 144,511<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 144,511">

4. after: click at 231,306<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 231,306">

5. after: click at 233,552<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,552">

6. after: click at 201,483<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 201,483">

7. after: click at 144,511<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 144,511">

8. after: click at 231,306<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 231,306">

**The screen it ended on**, after: click at 231,565

<img src="final.png" width="512" alt="unticking poop clears its details: the final screen">
