# WatchTime · a feed moved to before the sleep began leaves it running

✅ **Holds.** With the sleep running since 9:28 PM and the clock at 9:33, Logged for the new food feed read "Food at 9:33 PM" with "Woke up too". After −5m twice ("Feed · −10m", 9:23 PM) and Done, Logged read "Food at 9:23 PM" and "Woke up too" was gone. With Logged closed (by Back), Main's title reads "Asleep 5m" and the sleep edge button reads "Woke up"; the Feed row reads 10m, at 9:23 PM.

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

- a sleep started on the watch at 9:33 PM, its start moved to 9:28 PM (5 minutes ago)
- a food feed logged on the watch at 9:33 PM during that sleep, moved to 9:23 PM

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 0.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 0.5 s">

3. after: click at 227,382<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,382">

4. after: click at 155,324<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 155,324">

5. after: wait 0.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 0.5 s">

6. after: wait 0.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 0.5 s">

7. after: wait 0.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 0.5 s">

8. after: wait 0.5 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 0.5 s">

9. after: click at 227,360<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,360">

10. after: wait 0.5 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 0.5 s">

11. after: wait 0.5 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 0.5 s">

12. after: wait 0.5 s<br>
   <img src="step-12.png" width="512" alt="step 12: after: wait 0.5 s">

**The screen it ended on**, after: wait 0.5 s

<img src="final.png" width="512" alt="a feed moved to before the sleep began leaves it running: the final screen">
