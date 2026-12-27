# RepeatDiaper · the same diaper again within five seconds

✅ **Holds.** After the second pee was saved (second Diaper tap about 2.7 s after the first), the notice read "Pee" over "Already logged at 5:31 PM", the first change's time, in place of Today. Two seconds later the notice is gone and Today is back in its place, still counting 1 pee.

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

- a fresh US install with the first run skipped and nothing logged
- a pee saved from the Diaper sheet at 5:31 PM
- a second pee saved from the Diaper sheet, with Diaper tapped about 2.7 s after the first tap, refused as a repeat

**Steps** (19)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. after: click at 680,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 680,712">

5. after: click at 784,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 784,712">

6. after: click at 784,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 784,712">

7. after: click at 680,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 680,712">

8. after: click at 357,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 357,712">

9. after: click at 159,429<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,429">

10. after: click at 288,23<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 288,23">

11. after: click at 680,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 680,712">

12. after: click at 680,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 680,712">

13. after: click at 784,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 784,712">

14. after: click at 784,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 784,712">

15. after: click at 784,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 784,712">

16. after: click at 784,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 784,712">

17. after: click at 784,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 784,712">

18. after: click at 784,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 784,712">

19. after: click at 784,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 784,712">

**The screen it ended on**, after: let 2 s pass

<img src="final.png" width="512" alt="the same diaper again within five seconds: the final screen">
