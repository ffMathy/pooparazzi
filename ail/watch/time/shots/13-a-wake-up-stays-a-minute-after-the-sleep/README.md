# WatchTime · a wake-up stays a minute after the sleep's start

✅ **Holds.** After −5m twice, Time stopped at "Woke up · −9m" over 3:28 PM (sleep started 3:26 PM, woke up 3:37 PM) instead of going back 10 minutes, and −5m was disabled. After Done, Logged reads "Woke up at 3:28 PM" over "Slept 2m", the clock minutes from 3:26 to 3:28. The app shows no seconds, so the limit was checked to the minute.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a wake-up stays a minute after the sleep's start
Given a sleep that started 10 minutes ago, just ended with Woke up
When the parent opens Time from its Logged and taps −5m twice
Then the time stops at the first whole minute at least a minute after the start, to the second: from a start at 5:42:50, a wake-up at 5:53:05 goes back to 5:44:05, "Woke up · −9m", and −5m can't be tapped any more
And Done shows Logged "Woke up at" that time over how long the baby slept in clock minutes ("Slept 2m" there, "Slept 1m" when the seconds allow)
```

**Test data**

- a sleep started on the watch, its start moved back to 3:26 PM, about 10 minutes before the clock's 3:36 PM
- that sleep ended with Woke up at 3:37 PM, then its wake-up moved back to 3:28 PM

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 0.7 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 0.7 s">

3. after: click at 228,191<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 228,191">

4. after: click at 155,324<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 155,324">

5. after: click at 155,324<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 155,324">

6. after: click at 227,508<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,508">

7. after: click at 695,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 695,712">

8. after: click at 228,191<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 228,191">

9. after: scroll down at 227,400<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll down at 227,400">

10. after: click at 825,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 825,712">

11. after: click at 825,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 825,712">

12. after: click at 825,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 825,712">

13. after: click at 825,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 825,712">

14. after: click at 155,324<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 155,324">

15. after: click at 155,324<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 155,324">

**The screen it ended on**, after: click at 825,712

<img src="final.png" width="512" alt="a wake-up stays a minute after the sleep's start: the final screen">
