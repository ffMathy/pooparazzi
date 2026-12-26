# WatchLogged · logged closes after five seconds

✅ **Holds.** With nothing tapped on the watch after logging, Logged still read "Food at 12:41 AM" about 4.2 s after it appeared (app clock stepped 0.85 s at a time, about 45° of the bezel arc left). At about 5.1 s the arc was gone and Logged was closing, and on the next step Main was back alone with the Feed row reading "just now" at 12:41, the feed's own minute.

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

- a food feed logged on the watch at 12:41 AM, with no diapers or sleep logged and the phone in reach

**Steps** (34)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. 👁 watched, 0.6 s after click at 200,484<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 200,484">

4. 👁 watched, 1.1 s after click at 200,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 200,484">

5. 👁 watched, 1.6 s after click at 200,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 200,484">

6. 👁 watched, 2.1 s after click at 200,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after click at 200,484">

7. 👁 watched, 2.6 s after click at 200,484<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.6 s after click at 200,484">

8. 👁 watched, 3.1 s after click at 200,484<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3.1 s after click at 200,484">

9. 👁 watched, 3.6 s after click at 200,484<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.6 s after click at 200,484">

10. 👁 watched, 4.1 s after click at 200,484<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 4.1 s after click at 200,484">

11. 👁 watched, 4.6 s after click at 200,484<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 4.6 s after click at 200,484">

12. 👁 watched, 5.1 s after click at 200,484<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 5.1 s after click at 200,484">

13. 👁 watched, 5.6 s after click at 200,484<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 5.6 s after click at 200,484">

14. 👁 watched, 6.1 s after click at 200,484<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 6.1 s after click at 200,484">

15. 👁 watched, 6.6 s after click at 200,484<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 6.6 s after click at 200,484">

16. 👁 watched, click at 950,712<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 950,712">

17. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.6 s after click at 950,712">

18. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.1 s after click at 950,712">

19. 👁 watched, click at 950,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 950,712">

20. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 950,712">

21. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.1 s after click at 950,712">

22. 👁 watched, click at 950,712<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 950,712">

23. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 950,712">

24. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 950,712">

25. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.6 s after click at 950,712">

26. 👁 watched, click at 950,712<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, click at 950,712">

27. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 950,712">

28. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 950,712">

29. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.6 s after click at 950,712">

30. 👁 watched, click at 950,712<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, click at 950,712">

31. 👁 watched, 0.6 s after click at 950,712<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 0.6 s after click at 950,712">

32. 👁 watched, 1.1 s after click at 950,712<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 1.1 s after click at 950,712">

33. 👁 watched, 1.6 s after click at 950,712<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 1.6 s after click at 950,712">

34. 👁 watched, 2.1 s after click at 950,712<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 2.1 s after click at 950,712">

**The screen it ended on**, after: click at 200,484

<img src="final.png" width="512" alt="logged closes after five seconds: the final screen">
