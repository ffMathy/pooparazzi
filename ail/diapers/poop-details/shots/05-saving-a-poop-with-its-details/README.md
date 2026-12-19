# PoopDetails · saving a poop with its details

✅ **Holds.** After Save, Home's diaper row read "Both" over "2m · 11:09 PM", with no colour or texture. History now lists "Pee + poop" over "11:09 PM · Pale · Seedy"; TalkBack reads it as "Pee and poop, 11:09 PM, Pale, Seedy". The "Couldn't save" banner is the phone's, as the harness notes say: there are no Play services on it.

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

- a diaper change at 11:09 PM today with pee and poop, colour Pale, texture Seedy

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 87,348<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 87,348">

3. after: click at 200,483<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 200,483">

4. after: click at 144,511<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 144,511">

5. after: click at 233,648<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,648">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

**The screen it ended on**, after: click at 204,26

<img src="final.png" width="512" alt="saving a poop with its details: the final screen">
