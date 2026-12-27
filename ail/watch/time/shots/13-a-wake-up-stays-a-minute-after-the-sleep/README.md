# WatchTime · a wake-up stays a minute after the sleep's start

✅ **Holds.** After −5m twice from a 7:39 PM wake-up (sleep started 7:29 PM), Time stopped at 7:30 PM reading "Woke up · −9m", and "5 minutes earlier" was disabled. Done then brought Logged back, reading "Woke up at 7:30 PM" over "Slept 1m", the clock minutes from 7:29 to 7:30, which the scenario allows when the seconds allow. The app shows no seconds, so the stop was checked to the minute.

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

- a sleep started on the watch at 7:29 PM
- the same sleep ended with Woke up at 7:39 PM, 10 minutes later, then moved back to 7:30 PM

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 952,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 952,712">

4. after: click at 227,250<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,250">

5. after: click at 952,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 952,712">

6. after: click at 248,336<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 248,336">

7. after: click at 952,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 952,712">

8. after: click at 155,324<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 155,324">

9. after: click at 952,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 952,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="a wake-up stays a minute after the sleep's start: the final screen">
