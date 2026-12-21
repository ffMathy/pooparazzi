# RepeatDiaper · the same diaper again within five seconds

✅ **Holds.** After the second Diaper → Pee save, the notice in Today's place read "Pee" over "Already logged at 7:05 PM". That matches the first pee's time, shown as "Pee · just now · 7:05 PM". About 1.2 s after the clock reached 2 s, watched screen 2 shows the notice gone. Today is back in its place, still counting 0 feeds, 1 pee, 0 poop. TalkBack reads "Today: 0 feeds, 1 pee…".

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

- a pee saved from the Diaper sheet at 7:05 PM on the stepped clock
- a second pee saved from the Diaper sheet within 5 s of the first Diaper tap, refused as a repeat

**Steps** (25)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 787,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 787,712">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. after: click at 87,570<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 87,570">

6. after: click at 87,566<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 87,566">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. after: click at 132,541<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 132,541">

10. after: click at 87,566<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 87,566">

11. 👁 watched, 0.6 s after click at 233,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 233,647">

12. 👁 watched, 1 s after click at 233,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1 s after click at 233,647">

13. 👁 watched, 1.4 s after click at 233,647<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.4 s after click at 233,647">

14. 👁 watched, 1.8 s after click at 233,647<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.8 s after click at 233,647">

15. 👁 watched, 2.2 s after click at 233,647<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.2 s after click at 233,647">

16. 👁 watched, 2.6 s after click at 233,647<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.6 s after click at 233,647">

17. 👁 watched, 3 s after click at 233,647<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 3 s after click at 233,647">

18. 👁 watched, click at 918,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 918,712">

19. 👁 watched, 0.7 s after click at 918,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.7 s after click at 918,712">

20. 👁 watched, 1.2 s after click at 918,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.2 s after click at 918,712">

21. 👁 watched, click at 918,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 918,712">

22. 👁 watched, 0.7 s after click at 918,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.7 s after click at 918,712">

23. 👁 watched, 1.2 s after click at 918,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.2 s after click at 918,712">

24. 👁 watched, 1.7 s after click at 918,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.7 s after click at 918,712">

25. 👁 watched, 2.2 s after click at 918,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 2.2 s after click at 918,712">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="the same diaper again within five seconds: the final screen">
