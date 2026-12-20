# RepeatDiaper · the same diaper again within five seconds

❌ **Does not hold.** I saved a second Pee from the Diaper sheet about 2 s (stepped clock) after the first one, at 5:36 AM. No "Pee" / "Already logged at 5:36 AM" notice took Today's place. Today now reads "2 pee", and the screen reader says "Today: 0 feeds, 2 pee". The scenario says the repeat is refused with that notice and Today still counts 1 pee.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the same diaper again within five seconds
Given a pee saved from the Diaper sheet a moment ago
When the parent saves a pee again, within five seconds of the first
Then the notice reads "Pee" over "Already logged at" the first change's time
And two seconds later the notice is gone, and Today is back in its place, still counting 1 pee
```

**Test data**

- a pee saved from the Diaper sheet at 5:36 AM, then a second pee saved about 2 s later

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,527<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,527">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,22<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,22">

6. after: click at 233,553<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 233,553">

7. after: click at 87,566<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 87,566">

8. after: click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 233,647">

9. after: click at 363,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 363,712">

10. after: click at 788,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 788,712">

11. after: click at 918,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 918,712">

12. after: click at 918,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 918,712">

13. after: click at 918,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 918,712">

14. after: click at 918,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 918,712">

15. after: click at 918,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 918,712">

16. after: click at 918,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 918,712">

17. after: click at 918,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 918,712">

**The screen it ended on**, after: click at 918,712

<img src="final.png" width="512" alt="the same diaper again within five seconds: the final screen">
