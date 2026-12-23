# Sleep · a second tap within two seconds changes nothing

✅ **Holds.** After the second tap on Woke up, within two seconds of the sleep's start and with its receipt closed by Done, the notice read "Asleep" over "Already asleep since 4:29 PM" in place of Today, and the button still read "Woke up". About two seconds later (stepped at 0.3 s a step) the notice is gone and Today is back. The sleep is still running: the ring reads "Asleep, just now, 4:29 PM" and the button still reads "Woke up".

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

- a running sleep started at 4:29 PM with Start sleep, its receipt closed with Done
- two earlier sleeps started at 4:29 PM and ended within the minute, both shown as "Sleep cancelled" (setup attempts that missed the two-second window)

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. after: click at 710,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 710,712">

5. after: click at 830,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 830,712">

6. after: click at 234,647<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 234,647">

7. after: click at 830,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 830,712">

8. after: click at 830,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 830,712">

9. after: click at 830,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 830,712">

10. after: click at 830,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 830,712">

11. after: click at 830,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 830,712">

12. after: click at 830,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 830,712">

13. after: click at 830,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 830,712">

14. after: click at 830,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 830,712">

15. after: click at 710,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 710,712">

16. after: click at 830,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 830,712">

17. after: click at 830,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 830,712">

18. after: click at 830,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 830,712">

19. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 830,712">

20. 👁 watched, click at 830,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
