# Sleep · a second tap within two seconds changes nothing

✅ **Holds.** With the sleep started at 6:57 PM and its receipt closed with Done, tapping Woke up within two seconds of the start changed nothing: the ring still reads Asleep since 6:57 PM and the button still reads "Woke up". The notice "Asleep" over "Already asleep since 6:57 PM" showed in place of Today right after the tap. After more than two seconds the notice is gone and Today is back, with the sleep still running (1 m).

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

- a first sleep started and ended within a minute (cancelled), to get past the notification permission dialog
- a running sleep started at 6:57 PM, its receipt closed with Done

**Steps** (24)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. after: click at 710,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 710,712">

5. after: click at 710,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 710,712">

6. after: click at 830,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 830,712">

7. after: click at 830,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 830,712">

8. after: click at 830,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 830,712">

9. after: click at 710,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 710,712">

10. after: wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1 s">

11. after: click at 234,647<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 234,647">

12. after: click at 710,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 710,712">

13. after: click at 710,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 710,712">

14. after: click at 830,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 830,712">

15. after: click at 830,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 830,712">

16. after: click at 830,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 830,712">

17. 👁 watched, 0.6 s after click at 710,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 710,712">

18. 👁 watched, 1.1 s after click at 710,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 710,712">

19. 👁 watched, 1.6 s after click at 710,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 710,712">

20. 👁 watched, 2.1 s after click at 710,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after click at 710,712">

21. 👁 watched, 2.6 s after click at 710,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.6 s after click at 710,712">

22. 👁 watched, 3.1 s after click at 710,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 3.1 s after click at 710,712">

23. 👁 watched, 3.6 s after click at 710,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 3.6 s after click at 710,712">

24. 👁 watched, 4.1 s after click at 710,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 4.1 s after click at 710,712">

**The screen it ended on**, after: click at 710,712

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
