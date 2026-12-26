# RepeatDiaper · the same diaper again within five seconds

✅ **Holds.** The second Diaper tap came about 2.6 s of phone time after the first. After its pee was saved, the notice read "Pee" over "Already logged at 3:30 PM", the first change's time, in place of Today. It was still shown about 1.7 s later and gone at about 2.55 s. Today is now back in its place, showing 0 feeds, 1 pee, 0 poop, and the last diaper is still Pee at 3:30 PM.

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

- a pee saved from the Diaper sheet at 3:30 PM
- a second pee saved from the Diaper sheet, with Diaper tapped about 2.6 s after the first tap (refused as a repeat)

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. after: click at 710,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 710,712">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. after: wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1 s">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. after: wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1 s">

10. 👁 watched, 0.6 s after click at 234,647<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 234,647">

11. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 234,647">

12. 👁 watched, click at 830,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 830,712">

**The screen it ended on**, after: click at 234,647

<img src="final.png" width="512" alt="the same diaper again within five seconds: the final screen">
