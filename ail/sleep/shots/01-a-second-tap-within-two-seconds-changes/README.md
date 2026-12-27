# Sleep · a second tap within two seconds changes nothing

✅ **Holds.** Tapping Woke up right after closing the receipt with Done left the sleep running: the button still read "Woke up" and the notice read "Asleep" over "Already asleep since 2:46 AM", the sleep's start. It was still showing about 1.7 s later, and after about 2.55 s it is gone: Today is back in its place, Home still shows "Asleep, just now, 2:46 AM" and the button still reads "Woke up".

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

- a sleep started at 2:46 AM with Start sleep, its receipt closed with Done
- an earlier sleep from a first try, interrupted by the notification prompt, removed with Undo

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. after: click at 680,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 680,712">

5. after: wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1 s">

6. after: wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1 s">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. after: click at 784,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 784,712">

10. after: wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1 s">

11. after: wait 1 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 1 s">

12. after: wait 1 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 1 s">

**The screen it ended on**, after: click at 784,712

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
