# WakeUp · undoing a wake-up

✅ **Holds.** After tapping Undo on the "Woke up" receipt, the notice read "Undone", the Lamp read "Asleep" 20m since 4:34 PM (the sleep's original start, 20 minutes before 4:54 PM), and the sleep button read "Woke up". The notice then went away and the sleep was still running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a wake-up
Given a sleep that started 20 minutes ago has just been ended with Woke up
When the parent taps Undo on its receipt
Then the notice reads "Undone"
And the sleep runs again: the Lamp reads "Asleep" since its start 20 minutes ago, and the sleep button "Woke up"
```

**Test data**

- a running sleep started 20 minutes ago (4:34 PM, now 4:54 PM), logged with "sleep 20m to now" on a new US install
- that sleep ended at 4:54 PM with Woke up, then undone from its receipt

**Steps** (30)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 357,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 357,712">

3. after: click at 159,641<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,641">

4. 👁 watched, 0.4 s after click at 264,661<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.4 s after click at 264,661">

5. 👁 watched, 0.7 s after click at 264,661<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.7 s after click at 264,661">

6. 👁 watched, 1 s after click at 264,661<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1 s after click at 264,661">

7. 👁 watched, 1.3 s after click at 264,661<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.3 s after click at 264,661">

8. 👁 watched, 1.6 s after click at 264,661<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 264,661">

9. 👁 watched, 1.9 s after click at 264,661<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.9 s after click at 264,661">

10. 👁 watched, 2.2 s after click at 264,661<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.2 s after click at 264,661">

11. 👁 watched, 2.5 s after click at 264,661<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.5 s after click at 264,661">

12. 👁 watched, 2.8 s after click at 264,661<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.8 s after click at 264,661">

13. 👁 watched, click at 357,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, click at 357,712">

14. 👁 watched, 3.2 s after click at 357,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.2 s after click at 357,712">

15. 👁 watched, 6.2 s after click at 357,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 6.2 s after click at 357,712">

16. 👁 watched, click at 159,641<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 159,641">

17. 👁 watched, 0.6 s after click at 159,641<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 159,641">

18. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 159,641">

19. 👁 watched, 1.6 s after click at 159,641<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.6 s after click at 159,641">

20. 👁 watched, click at 264,540<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, click at 264,540">

21. 👁 watched, 0.4 s after click at 264,540<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 0.4 s after click at 264,540">

22. 👁 watched, 0.7 s after click at 264,540<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.7 s after click at 264,540">

23. 👁 watched, 1 s after click at 264,540<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1 s after click at 264,540">

24. 👁 watched, 1.3 s after click at 264,540<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.3 s after click at 264,540">

25. 👁 watched, 1.6 s after click at 264,540<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.6 s after click at 264,540">

26. 👁 watched, 1.9 s after click at 264,540<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.9 s after click at 264,540">

27. 👁 watched, 2.2 s after click at 264,540<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.2 s after click at 264,540">

28. 👁 watched, 2.5 s after click at 264,540<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.5 s after click at 264,540">

29. 👁 watched, 2.8 s after click at 264,540<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.8 s after click at 264,540">

30. 👁 watched, 3.1 s after click at 264,540<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 3.1 s after click at 264,540">

**The screen it ended on**, after: click at 264,661

<img src="final.png" width="512" alt="undoing a wake-up: the final screen">
