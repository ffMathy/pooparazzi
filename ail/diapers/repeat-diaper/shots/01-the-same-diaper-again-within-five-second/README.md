# RepeatDiaper · the same diaper again within five seconds

✅ **Holds.** After the second pee was saved (second Diaper tap about 4.25 s after the first), the notice read "Pee" over "Already logged at 4:26 AM", the first change's time, in place of Today. About two seconds later, on the stepped clock, the notice is gone and Today is back in its place, still counting 1 pee; the last diaper still reads Pee, 4:26 AM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the same diaper again within five seconds
Given a pee saved from the Diaper sheet a moment ago
When the parent taps Diaper again within five seconds of the first tap on Diaper, and saves a pee
Then the notice reads "Pee" over "Already logged at" the first change's time
And two seconds later the notice is gone, and Today is back in its place, still counting 1 pee
```

**Test data**

- a pee saved from the Diaper sheet at 4:26 AM
- a second pee saved from the Diaper sheet, with Diaper tapped again about 4.25 s after the first tap, refused as a repeat

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. after: click at 710,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 710,712">

5. after: click at 830,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 830,712">

6. after: click at 234,647<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 234,647">

7. after: click at 830,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 830,712">

8. after: click at 830,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 830,712">

9. after: click at 234,647<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 234,647">

10. after: click at 830,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="the same diaper again within five seconds: the final screen">
