# Sleep · a second tap within two seconds changes nothing

✅ **Holds.** I tapped Woke up once, about 0.6 s after closing the receipt with Done and within 2 s of starting the sleep. The tap changed nothing: the sleep keeps running (Home says Asleep since 5:43 PM) and the button still reads "Woke up". The screen after the tap showed a notice in Today's place reading "Asleep" over "Already asleep since 5:43 PM". About 2.1 s of steps later that notice is gone and Today shows again.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap within two seconds changes nothing
Given a sleep started a second ago, its receipt closed with Done
When the parent taps Woke up
Then the sleep keeps running and the sleep button still reads "Woke up"
And the notice reads "Asleep" over "Already asleep since" the sleep's start
And two seconds later the notice is gone
```

**Test data**

- a fresh US install (New: US), onboarding skipped, a sleep started at 5:43 PM and its receipt closed with Done

**Steps** (24)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,22<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,22">

4. after: click at 787,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 787,712">

5. after: click at 918,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 918,712">

6. after: click at 787,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 787,712">

7. after: click at 233,647<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 233,647">

8. after: click at 918,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 918,712">

9. after: click at 918,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 918,712">

10. after: click at 365,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 365,712">

11. after: click at 160,429<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 160,429">

12. after: click at 288,22<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 288,22">

13. after: click at 787,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 787,712">

14. after: click at 787,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 787,712">

15. after: click at 918,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 918,712">

16. after: click at 918,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 918,712">

17. after: click at 365,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 365,712">

18. after: click at 160,429<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 160,429">

19. after: click at 288,22<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 288,22">

20. after: click at 787,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 787,712">

21. after: click at 787,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 787,712">

22. after: click at 918,712<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 918,712">

23. after: click at 918,712<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 918,712">

24. after: click at 918,712<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 918,712">

**The screen it ended on**, after: click at 918,712

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
