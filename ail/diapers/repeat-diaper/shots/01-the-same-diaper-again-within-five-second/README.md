# RepeatDiaper · the same diaper again within five seconds

✅ **Holds.** After the second pee was saved, with Diaper tapped again about three 0.85 s steps after the first tap, the notice in Today's place read "Pee" over "Already logged at 2:21 AM", the first change's time. About two seconds later on the stepped clock the notice is gone and Today is back in its place, still counting 1 pee (0 feeds, 1 pee, 0 poop).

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

- a pee saved from the Diaper sheet at 2:21 AM
- a second pee saved from the Diaper sheet within five seconds, refused as a repeat

**Steps** (18)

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

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. after: wait 1.5 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1.5 s">

9. after: wait 1.5 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1.5 s">

10. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 233,647">

11. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 233,647">

12. 👁 watched, click at 829,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 829,712">

13. 👁 watched, 0.6 s after click at 829,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 829,712">

14. 👁 watched, 1.1 s after click at 829,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 829,712">

15. 👁 watched, click at 829,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, click at 829,712">

16. 👁 watched, 0.6 s after click at 829,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 0.6 s after click at 829,712">

17. 👁 watched, 1.1 s after click at 829,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.1 s after click at 829,712">

18. 👁 watched, 1.6 s after click at 829,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.6 s after click at 829,712">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="the same diaper again within five seconds: the final screen">
