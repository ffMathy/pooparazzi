# WatchTime · a feed moved to before the sleep began leaves it running

✅ **Holds.** After −5m twice and Done, Logged read "Food at 7:13 PM" (10 minutes before 7:23) and "Woke up too" was gone. Once Logged closed, Main at 7:23 shows the title "Asleep 5m" (asleep since 7:18 PM) and the sleep edge button "Woke up".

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

- a sleep started on the watch at 7:18 PM, still running
- a food feed logged on the watch at 7:23 PM, during the sleep, then moved back to 7:13 PM

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 950,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 950,712">

3. after: click at 227,250<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,250">

4. after: click at 950,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 950,712">

5. after: click at 950,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 950,712">

6. after: click at 950,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 950,712">

7. after: click at 227,336<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,336">

8. after: click at 950,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 950,712">

9. after: click at 155,324<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 155,324">

10. after: click at 950,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 950,712">

11. after: click at 227,508<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,508">

12. after: click at 950,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 950,712">

13. after: click at 950,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 950,712">

14. after: click at 950,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 950,712">

15. after: click at 950,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 950,712">

16. after: click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 950,712">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="a feed moved to before the sleep began leaves it running: the final screen">
