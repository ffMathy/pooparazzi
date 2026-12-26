# WatchTime · a diaper moved to before the sleep began leaves it running

✅ **Holds.** With a sleep running since 7:14 PM, a plain diaper logged at 7:20 PM showed "Diaper at 7:20 PM" and "Woke up too". After opening Time from Logged, moving it to "Diaper · −10m" and tapping Done, Logged read "Diaper at 7:10 PM" and "Woke up too" was gone. Once Logged closed, Main at 7:22 reads "Asleep 8m" (since 7:14 PM, so the sleep kept running from its own start), the Diaper row reads 12m (at 7:10 PM), and the sleep edge button reads "Woke up". It reads 8m rather than the example's 5m because the sleep was already about 6 minutes old at the log and Logged was held open on a slowed clock.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper moved to before the sleep began leaves it running
Given a sleep that started 5 minutes ago, and Logged for a plain diaper change logged just now, reading "Woke up too"
When the parent opens Time from its Logged, taps −5m twice and Done
Then Logged reads "Diaper at" the time 10 minutes ago, and "Woke up too" is gone
And once Logged has closed, Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), and the sleep edge button "Woke up"
```

**Test data**

- a sleep started on the watch at 7:19 PM, its start moved back 5 minutes to 7:14 PM
- a plain diaper change logged at 7:20 PM during that sleep, moved back 10 minutes to 7:10 PM

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: click at 227,382<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,382">

5. after: click at 75,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 75,712">

6. after: click at 229,191<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 229,191">

7. after: click at 155,324<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 155,324">

8. after: click at 227,508<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,508">

9. after: click at 227,376<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,376">

10. after: click at 841,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 841,712">

11. after: click at 227,494<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,494">

12. after: click at 227,360<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 227,360">

13. after: click at 155,324<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 155,324">

14. after: wait 0.5 s<br>
   <img src="step-14.png" width="512" alt="step 14: after: wait 0.5 s">

15. after: wait 0.3 s<br>
   <img src="step-15.png" width="512" alt="step 15: after: wait 0.3 s">

16. after: click at 841,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 841,712">

**The screen it ended on**, after: click at 841,712

<img src="final.png" width="512" alt="a diaper moved to before the sleep began leaves it running: the final screen">
