# Sleep · a second tap within two seconds changes nothing

✅ **Holds.** After one tap on Woke up, within two seconds of the sleep's start and after its receipt was closed with Done, the notice read "Asleep" over "Already asleep since 10:35 PM", matching the sleep's start, and the button still read "Woke up". Three clock steps later (about 2.5 s) the notice is gone and Today is back in its place, the ring still shows Asleep, 1m, since 10:35 PM, and the button still reads "Woke up".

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

- a first sleep started at 10:35 PM, removed with Undo on its receipt because the notification permission dialog had interrupted it
- a running sleep started at 10:35 PM, its receipt closed with Done

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. after: wait 3 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 3 s">

5. after: click at 710,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 710,712">

6. after: wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1 s">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. after: wait 1.5 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1.5 s">

10. after: click at 830,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 830,712">

11. after: wait 1 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 1 s">

12. after: wait 1 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 1 s">

13. after: wait 1 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 1 s">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
