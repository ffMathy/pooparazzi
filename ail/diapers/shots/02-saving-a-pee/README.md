# Diapers · saving a pee

✅ **Holds.** After ticking Pee and tapping Save, the sheet closed and Home shows no receipt. The diaper row reads "Pee" over "just now · 12:25 PM", and Today counts 1 pee and 0 poop. TalkBack reads the row as "Last diaper, pee, just now, at 12:25 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: saving a pee
Given the Diaper sheet opened now
When the parent ticks Pee and taps Save
Then the sheet closes and no receipt follows
And Home's diaper row reads "Pee" over the clock minutes since the change ("just now" within its minute) and the change's time
And Today counts 1 pee and 0 poop
```

**Test data**

- a pee diaper change logged at 12:25 PM

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 264,441<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 264,441">

3. after: click at 26,26<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 26,26">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. after: click at 233,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,553">

6. after: click at 87,650<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 87,650">

7. after: click at 87,565<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 87,565">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="saving a pee: the final screen">
