# Sleep · a second tap within two seconds changes nothing

❌ **Does not hold.** After the single Woke up tap, the button still read "Woke up" and the notice read "Asleep" over "Already asleep since 2:07 PM" (watched screens 1-2). But 1.6 s later, with no further tap, a "Sleep cancelled · Slept &lt;1m" receipt opened and the button read "Start sleep" (watched screen 3 onward). The sleep did not keep running, although the scenario says a second tap within two seconds changes nothing. The same happened on the earlier attempt (step 9).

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

- a sleep started at 2:07 PM, its receipt closed with Done, then Woke up tapped once

**Steps** (22)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. after: click at 288,22<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,22">

4. after: click at 776,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 776,712">

5. after: wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1 s">

6. after: click at 240,647<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 240,647">

7. 👁 watched, 0.7 s after click at 160,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.7 s after click at 160,641">

8. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 160,641">

9. 👁 watched, 1.6 s after click at 160,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 160,641">

10. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 160,641">

11. 👁 watched, 2.6 s after click at 160,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.6 s after click at 160,641">

12. 👁 watched, click at 233,647<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 233,647">

13. after: click at 160,641<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 160,641">

14. after: click at 160,641<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 160,641">

15. after: click at 160,330<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 160,330">

16. after: click at 233,647<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 233,647">

17. 👁 watched, 0.6 s after click at 160,641<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 160,641">

18. 👁 watched, 1.2 s after click at 160,641<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.2 s after click at 160,641">

19. 👁 watched, 1.6 s after click at 160,641<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 160,641">

20. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after click at 160,641">

21. 👁 watched, 2.6 s after click at 160,641<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.6 s after click at 160,641">

22. 👁 watched, 3.1 s after click at 160,641<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 3.1 s after click at 160,641">

**The screen it ended on**, after: click at 160,641

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
