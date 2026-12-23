# WatchTime · a feed moved to before the sleep began leaves it running

✅ **Holds.** After −5m twice and Done, Logged read "Food at 10:20 PM" (clock 10:30) and "Woke up too" was gone. Once Logged closed, Main's title reads "Asleep 5m" (since 10:25 PM) and the sleep edge button reads "Woke up", so the sleep is still running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed moved to before the sleep began leaves it running
Given a sleep that started 5 minutes ago, and Logged for a food feed logged just now, reading "Woke up too"
When the parent opens Time from its Logged, taps −5m twice and Done
Then Logged reads "Food at" the time 10 minutes ago, and "Woke up too" is gone
And once Logged has closed, Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), and the sleep edge button "Woke up"
```

**Test data**

- a sleep started at 10:30 PM and moved back to start at 10:25 PM, 5 minutes before the clock's 10:30 PM
- a food feed logged at 10:30 PM during that sleep (Logged read "Woke up too"), then moved to 10:20 PM

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 0.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 0.5 s">

3. after: wait 0.3 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 0.3 s">

4. after: wait 0.3 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 0.3 s">

5. after: wait 0.3 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 0.3 s">

6. after: wait 0.3 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 0.3 s">

7. after: click at 825,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 825,712">

8. after: click at 825,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 825,712">

9. after: click at 825,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 825,712">

10. after: click at 825,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 825,712">

11. after: click at 825,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 825,712">

12. after: click at 227,271<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,271">

13. after: click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 227,484">

14. after: click at 227,360<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 227,360">

15. after: wait 0.3 s<br>
   <img src="step-15.png" width="512" alt="step 15: after: wait 0.3 s">

16. after: wait 0.3 s<br>
   <img src="step-16.png" width="512" alt="step 16: after: wait 0.3 s">

17. after: wait 0.3 s<br>
   <img src="step-17.png" width="512" alt="step 17: after: wait 0.3 s">

18. after: click at 825,712<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 825,712">

19. after: click at 825,712<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 825,712">

20. after: click at 825,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 825,712">

**The screen it ended on**, after: click at 825,712

<img src="final.png" width="512" alt="a feed moved to before the sleep began leaves it running: the final screen">
