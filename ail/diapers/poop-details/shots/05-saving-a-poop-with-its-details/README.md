# PoopDetails · saving a poop with its details

✅ **Holds.** After Save, Home's diaper row read "Both" with "2m · 5:14 PM" and no colour or texture. History now lists the change as "Pee + poop" over "5:14 PM · Pale · Seedy", which is the change's time, colour and texture.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: saving a poop with its details
Given the Diaper sheet with Pee and Poop ticked, Pale and Seedy picked
When the parent taps Save
Then Home's diaper row reads "Both", without colour or texture
And History lists it as "Pee + poop" over the change's time, "Pale" and "Seedy"
```

**Test data**

- a diaper change today at 5:14 PM with Pee and Poop ticked, colour Pale, texture Seedy

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 87,348<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 87,348">

3. after: click at 202,483<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 202,483">

4. after: click at 145,511<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 145,511">

5. after: click at 234,648<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 234,648">

6. after: click at 204,26<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 204,26">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="saving a poop with its details: the final screen">
