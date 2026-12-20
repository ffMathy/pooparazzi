# Sleep · a second tap within two seconds changes nothing

✅ **Holds.** Tapping Woke up about 1.5 s after the sleep started (with its receipt closed with Done) ended nothing. On the next screen the sleep was still running, the button still read "Woke up", and in place of Today a notice read "Asleep" over "Already asleep since 2:03 AM". After about 2 s of 0.3 s clock steps the notice is gone, Today is back, the button still reads "Woke up", and the circle shows Asleep since 2:03 AM.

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

- a sleep started at 2:03 AM and still running, after an earlier test sleep was ended (it showed 'Sleep cancelled')

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,22<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,22">

4. after: click at 787,711<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 787,711">

5. after: click at 917,711<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 917,711">

6. after: click at 917,711<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 917,711">

7. after: click at 787,711<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 787,711">

8. after: click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,641">

9. after: click at 917,711<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 917,711">

10. after: click at 917,711<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 917,711">

11. after: click at 917,711<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 917,711">

12. after: click at 917,711<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 917,711">

13. after: click at 917,711<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 917,711">

14. after: click at 917,711<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 917,711">

**The screen it ended on**, after: click at 917,711

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
