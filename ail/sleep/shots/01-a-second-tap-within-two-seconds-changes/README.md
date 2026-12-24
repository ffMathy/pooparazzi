# Sleep · a second tap within two seconds changes nothing

✅ **Holds.** After one tap on Woke up within two seconds of the start, the notice in place of Today read "Asleep" over "Already asleep since 9:51 AM", the sleep's start. After stepping the clock on by about two seconds the notice is gone and Today is back. Home still shows Asleep since 9:51 AM, and the sleep button still reads "Woke up".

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

- a running sleep started at 9:51 AM, its receipt closed with Done
- an earlier sleep started at 9:50 AM and ended within the minute ("Sleep cancelled"), setup only
- a first sleep removed with Undo on its receipt, setup only
- phone clock stepped at 0.3 s a step so the tap fell within two seconds of the start

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. after: click at 710,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 710,712">

5. after: wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1 s">

6. after: click at 830,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 830,712">

7. after: click at 830,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 830,712">

8. after: click at 830,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 830,712">

9. after: click at 160,641<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 160,641">

10. after: click at 830,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 830,712">

11. after: click at 234,647<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 234,647">

12. after: click at 710,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 710,712">

13. after: click at 830,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 830,712">

14. after: click at 830,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 830,712">

15. after: click at 830,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 830,712">

16. after: click at 830,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 830,712">

17. after: click at 830,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 830,712">

**The screen it ended on**, after: double-click at 830,712

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
