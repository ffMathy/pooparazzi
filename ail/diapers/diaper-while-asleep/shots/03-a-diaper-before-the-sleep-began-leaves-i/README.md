# DiaperWhileAsleep · a diaper before the sleep began leaves it running

✅ **Holds.** After −15m and −10m the Diaper sheet's time was 2:43 PM, before the 2:47 PM sleep start, and "Woke up will be logged too" was no longer shown. After Save, Home's Lamp reads "Asleep", 21 m since 2:47 PM (the sleep's start), and the sleep button reads "Woke up". The diaper row shows 2:43 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a diaper before the sleep began leaves it running
Given the Diaper sheet of a sleep that started 20 minutes ago
When the parent taps −15m and then −10m
Then "Woke up will be logged too" is gone
And after Save the sleep keeps running: the Lamp reads "Asleep" since its start, and the sleep button "Woke up"
```

**Test data**

- a sleep started at 3:07 PM and moved back to 2:47 PM (20 minutes ago) on a fresh US install
- a diaper logged at 2:43 PM, before the sleep's start

**Steps** (17)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 52,592<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 52,592">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. after: click at 54,592<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 54,592">

6. after: click at 63,647<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 63,647">

7. after: click at 52,234<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 52,234">

8. after: click at 382,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 382,712">

9. after: click at 159,429<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,429">

10. after: click at 288,22<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 288,22">

11. after: click at 159,641<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,641">

12. after: click at 52,591<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 52,591">

13. after: click at 196,591<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 196,591">

14. after: click at 233,647<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 233,647">

15. after: click at 233,553<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 233,553">

16. after: click at 52,466<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 52,466">

17. after: click at 124,466<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 124,466">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="a diaper before the sleep began leaves it running: the final screen">
