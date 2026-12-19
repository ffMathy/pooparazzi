# DiaperWhileAsleep · a diaper before the sleep began leaves it running

✅ **Holds.** After −15m and −10m the Diaper sheet's time was 8:15 PM, before the sleep's 8:19 PM start, and "Woke up will be logged too" was gone (seen before saving). After Save, Home's Lamp reads "Asleep" for 21 m since 8:19 PM, which is the sleep's start. The sleep button reads "Woke up". The diaper row shows the change at 8:15 PM.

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

- a sleep started at 8:19 PM (20 minutes before), its start moved back with −5m four times in Edit sleep
- a diaper with Pee logged at 8:15 PM, before the sleep's start

**Steps** (23)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 52,591<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 52,591">

4. after: click at 52,592<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 52,592">

5. 👁 watched, 0.6 s after click at 52,591<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 52,591">

6. 👁 watched, 1.1 s after click at 52,591<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 52,591">

7. 👁 watched, wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, wait 1.5 s">

8. after: click at 52,591<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 52,591">

9. after: click at 52,234<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 52,234">

10. after: click at 363,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 363,712">

11. after: click at 159,429<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,429">

12. after: click at 288,22<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 288,22">

13. after: click at 159,641<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,641">

14. after: click at 62,647<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 62,647">

15. after: click at 52,234<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 52,234">

16. after: click at 52,234<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 52,234">

17. after: click at 52,234<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 52,234">

18. after: click at 52,234<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 52,234">

19. after: click at 233,614<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 233,614">

20. after: click at 233,553<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 233,553">

21. after: click at 52,466<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 52,466">

22. after: click at 124,466<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 124,466">

23. after: click at 87,566<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 87,566">

**The screen it ended on**, after: click at 264,298

<img src="final.png" width="512" alt="a diaper before the sleep began leaves it running: the final screen">
