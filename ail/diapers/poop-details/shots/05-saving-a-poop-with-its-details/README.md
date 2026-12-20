# PoopDetails · saving a poop with its details

✅ **Holds.** After Save, Home's diaper row read "Both" with only "2m · 00:27", and no colour or texture. History for Today lists one entry, "Pee + poop", over "00:27 · Pale · Seedy". The screen reader reads it as "Pee and poop, 00:27, Pale, Seedy".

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

- a diaper change at 00:27 with pee and poop, colour Pale, texture Seedy

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 87,348<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 87,348">

3. after: click at 202,483<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 202,483">

4. after: click at 144,511<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 144,511">

5. after: click at 233,647<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,647">

6. after: wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1 s">

7. after: click at 204,27<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 204,27">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="saving a poop with its details: the final screen">
