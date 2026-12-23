# StartSleep · done keeps the sleep running

✅ **Holds.** After one tap on Done, the receipt "Sleep started" closed: no sheet or scrim is left over Home. The sleep button still reads "Woke up" (spoken "Woke up, end sleep · Asleep since 6:49 PM"), and the Lamp reads "Asleep", "just now", 6:49 PM, so the sleep is still running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: done keeps the sleep running
Given the receipt of a sleep started now
When the parent taps Done
Then the receipt closes
And the sleep button still reads "Woke up"
```

**Test data**

- a freshly installed US app with onboarding and the tour skipped, and no earlier logs
- a sleep started now (6:49 PM) by tapping Start sleep on Home, with the notification permission allowed

**Steps** (36)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: wait 10 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 10 s">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: wait 2 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 2 s">

7. 👁 watched, 0.6 s after click at 160,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 160,641">

8. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 160,641">

9. 👁 watched, 1.6 s after click at 160,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 160,641">

10. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 160,641">

11. 👁 watched, 2.6 s after click at 160,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.6 s after click at 160,641">

12. 👁 watched, click at 204,27<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 204,27">

13. 👁 watched, 0.6 s after click at 204,27<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 204,27">

14. 👁 watched, 1.1 s after click at 204,27<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 204,27">

15. 👁 watched, 1.6 s after click at 204,27<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 204,27">

16. 👁 watched, click at 359,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 359,712">

17. after: click at 160,641<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 160,641">

18. after: click at 160,429<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 160,429">

19. after: click at 288,23<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 288,23">

20. 👁 watched, 0.6 s after click at 160,641<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 160,641">

21. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 160,641">

22. 👁 watched, 1.6 s after click at 160,641<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.6 s after click at 160,641">

23. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 2.1 s after click at 160,641">

24. 👁 watched, 2.6 s after click at 160,641<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 2.6 s after click at 160,641">

25. 👁 watched, 3.1 s after click at 160,641<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 3.1 s after click at 160,641">

26. 👁 watched, 3.6 s after click at 160,641<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 3.6 s after click at 160,641">

27. 👁 watched, click at 159,378<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 159,378">

28. 👁 watched, 0.6 s after click at 159,378<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 0.6 s after click at 159,378">

29. 👁 watched, 1.1 s after click at 159,378<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.1 s after click at 159,378">

30. 👁 watched, 1.6 s after click at 159,378<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 1.6 s after click at 159,378">

31. 👁 watched, click at 234,647<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, click at 234,647">

32. 👁 watched, 0.6 s after click at 234,647<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 0.6 s after click at 234,647">

33. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.1 s after click at 234,647">

34. 👁 watched, 1.6 s after click at 234,647<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 1.6 s after click at 234,647">

35. 👁 watched, 2.1 s after click at 234,647<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 2.1 s after click at 234,647">

36. 👁 watched, 2.6 s after click at 234,647<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 2.6 s after click at 234,647">

**The screen it ended on**, after: click at 160,641

<img src="final.png" width="512" alt="done keeps the sleep running: the final screen">
