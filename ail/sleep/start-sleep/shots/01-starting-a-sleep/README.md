# StartSleep · starting a sleep

✅ **Holds.** After one tap on Start sleep, the receipt reads "Sleep started" over 1:03 PM with Undo; it offers −15m, −10m, −5m and a dimmed +5m (read as "button, disabled" by the screen reader list in the first run), then Edit and Done. The sleep button behind the sheet is read as "Woke up, end sleep · Asleep since 1:03 PM", and the Lamp reads "Asleep", "just now", 1:03 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: starting a sleep
Given the baby is awake on Home
When the parent taps Start sleep
Then the receipt reads "Sleep started" over the time now, with Undo
And it offers the nudges −15m, −10m, −5m and +5m, then Edit and Done
And +5m can't be tapped, because the start would be in the future
And the sleep button now reads "Woke up"
And the Lamp reads "Asleep" since the time now, "just now" while the minute hasn't turned
```

**Test data**

- a fresh US install with onboarding skipped, baby awake on Home with nothing logged
- a first sleep started at 1:02 PM, taken back with Undo
- a sleep started at 1:03 PM, still running

**Steps** (28)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. 👁 watched, 0.6 s after click at 160,641<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 160,641">

6. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 160,641">

7. 👁 watched, 1.6 s after click at 160,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 160,641">

8. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 160,641">

9. 👁 watched, 2.6 s after click at 160,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.6 s after click at 160,641">

10. 👁 watched, click at 159,378<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 159,378">

11. 👁 watched, 0.6 s after click at 159,378<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 159,378">

12. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 159,378">

13. 👁 watched, 1.6 s after click at 159,378<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 159,378">

14. 👁 watched, scroll down at 600,120<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, scroll down at 600,120">

15. after: click at 160,641<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 160,641">

16. after: scroll up at 600,120<br>
   <img src="step-16.png" width="512" alt="step 16: after: scroll up at 600,120">

17. 👁 watched, 0.6 s after click at 264,540<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 264,540">

18. 👁 watched, 1.1 s after click at 264,540<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 264,540">

19. 👁 watched, 1.6 s after click at 264,540<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 264,540">

20. 👁 watched, 2.1 s after click at 264,540<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 2.1 s after click at 264,540">

21. 👁 watched, 2.6 s after click at 264,540<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.6 s after click at 264,540">

22. 👁 watched, click at 160,641<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 160,641">

23. 👁 watched, 0.6 s after click at 160,641<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 160,641">

24. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 160,641">

25. 👁 watched, 1.6 s after click at 160,641<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.6 s after click at 160,641">

26. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 2.1 s after click at 160,641">

27. 👁 watched, 2.6 s after click at 160,641<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.6 s after click at 160,641">

28. 👁 watched, scroll down at 600,120<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, scroll down at 600,120">

**The screen it ended on**, after: click at 264,540

<img src="final.png" width="512" alt="starting a sleep: the final screen">
