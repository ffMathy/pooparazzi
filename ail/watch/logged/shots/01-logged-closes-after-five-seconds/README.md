# WatchLogged · logged closes after five seconds

✅ **Holds.** With nothing touched after logging, Logged still read "Food at 8:46 PM" on the watched screens at 4.6 s and 5.1 s after the tap, its bezel arc nearly drained. At 5.6 s Main was back with the Feed row reading "just now" at 8:46, and it turned to "1m" when the clock reached 8:47.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logged closes after five seconds
Given a food feed logged on the watch just now
When the parent does nothing
Then Logged still reads "Food at" its time four seconds later
And after five seconds Main is back, the Feed row reading how long since the feed in clock minutes ("just now" within its minute)
```

**Test data**

- an earlier food feed logged on the watch at 8:44 PM
- a food feed logged on the watch at 8:46 PM, with the clock in real time and the phone in reach

**Steps** (38)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 227,484">

5. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 227,484">

6. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 227,484">

7. 👁 watched, 2.1 s after click at 227,484<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 227,484">

8. 👁 watched, 2.6 s after click at 227,484<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.6 s after click at 227,484">

9. 👁 watched, 3.1 s after click at 227,484<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.1 s after click at 227,484">

10. 👁 watched, 3.6 s after click at 227,484<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.6 s after click at 227,484">

11. 👁 watched, 4.1 s after click at 227,484<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 4.1 s after click at 227,484">

12. 👁 watched, 4.6 s after click at 227,484<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 4.6 s after click at 227,484">

13. 👁 watched, 5.1 s after click at 227,484<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 5.1 s after click at 227,484">

14. 👁 watched, 5.6 s after click at 227,484<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 5.6 s after click at 227,484">

15. 👁 watched, 6.1 s after click at 227,484<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 6.1 s after click at 227,484">

16. 👁 watched, 6.6 s after click at 227,484<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 6.6 s after click at 227,484">

17. 👁 watched, 7.1 s after click at 227,484<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 7.1 s after click at 227,484">

18. 👁 watched, 7.6 s after click at 227,484<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 7.6 s after click at 227,484">

19. 👁 watched, click at 952,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 952,712">

20. 👁 watched, 0.6 s after click at 952,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 952,712">

21. 👁 watched, click at 840,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 840,712">

22. after: click at 227,484<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 227,484">

23. after: click at 227,271<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 227,271">

24. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 227,484">

25. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 227,484">

26. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.6 s after click at 227,484">

27. 👁 watched, 2.1 s after click at 227,484<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 2.1 s after click at 227,484">

28. 👁 watched, 2.6 s after click at 227,484<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 2.6 s after click at 227,484">

29. 👁 watched, 3.1 s after click at 227,484<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 3.1 s after click at 227,484">

30. 👁 watched, 3.6 s after click at 227,484<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 3.6 s after click at 227,484">

31. 👁 watched, 4.1 s after click at 227,484<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 4.1 s after click at 227,484">

32. 👁 watched, 4.6 s after click at 227,484<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 4.6 s after click at 227,484">

33. 👁 watched, 5.1 s after click at 227,484<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 5.1 s after click at 227,484">

34. 👁 watched, 5.6 s after click at 227,484<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 5.6 s after click at 227,484">

35. 👁 watched, 6.1 s after click at 227,484<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 6.1 s after click at 227,484">

36. 👁 watched, 6.6 s after click at 227,484<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 6.6 s after click at 227,484">

37. 👁 watched, 7.1 s after click at 227,484<br>
   <img src="step-37.png" width="512" alt="step 37: 👁 watched, 7.1 s after click at 227,484">

38. 👁 watched, 7.6 s after click at 227,484<br>
   <img src="step-38.png" width="512" alt="step 38: 👁 watched, 7.6 s after click at 227,484">

**The screen it ended on**, after: click at 227,484

<img src="final.png" width="512" alt="logged closes after five seconds: the final screen">
