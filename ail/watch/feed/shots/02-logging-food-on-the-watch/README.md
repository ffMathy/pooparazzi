# WatchFeed · logging food on the watch

✅ **Holds.** Feed type was titled "Feed · 9:00 PM"; after tapping Food, Logged read "Food at 9:00 PM" with an Undo button. Once Logged closed, Main (clock 9:00) shows the Feed row reading "just now", spoken "Feed. Last feed, food, just now, at 9:00 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging food on the watch
Given Feed type, opened just now
When the parent taps Food
Then Logged reads "Food at" the time of the Feed tap, with Undo
And once Logged has closed, the Feed row reads how long since the feed in clock minutes ("just now" within its minute), spoken "Feed. Last feed, food," that duration ", at" that time
```

**Test data**

- a new watch with no feeds logged (New watch)
- a food feed logged on the watch at 9:00 PM

**Steps** (33)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 75,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 75,712">

3. 👁 watched, 0.6 s after click at 226,430<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 226,430">

4. 👁 watched, 1.1 s after click at 226,430<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 226,430">

5. 👁 watched, 1.6 s after click at 226,430<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 226,430">

6. 👁 watched, click at 312,281<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 312,281">

7. 👁 watched, 0.6 s after click at 312,281<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.6 s after click at 312,281">

8. 👁 watched, 1.1 s after click at 312,281<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 312,281">

9. 👁 watched, 1.6 s after click at 312,281<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.6 s after click at 312,281">

10. 👁 watched, click at 363,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 363,712">

11. 👁 watched, 0.6 s after click at 363,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 363,712">

12. 👁 watched, 1.1 s after click at 363,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 363,712">

13. 👁 watched, 1.6 s after click at 363,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 363,712">

14. 👁 watched, click at 226,239<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 226,239">

15. 👁 watched, 0.6 s after click at 226,239<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 0.6 s after click at 226,239">

16. 👁 watched, 1.1 s after click at 226,239<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.1 s after click at 226,239">

17. 👁 watched, 1.6 s after click at 226,239<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 1.6 s after click at 226,239">

18. 👁 watched, click at 572,712<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, click at 572,712">

19. 👁 watched, 0.6 s after click at 572,712<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 572,712">

20. 👁 watched, 1.1 s after click at 572,712<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 572,712">

21. 👁 watched, 1.6 s after click at 572,712<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 572,712">

22. 👁 watched, click at 226,271<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 226,271">

23. 👁 watched, 0.6 s after click at 226,271<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 0.6 s after click at 226,271">

24. 👁 watched, 1.1 s after click at 226,271<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 1.1 s after click at 226,271">

25. 👁 watched, click at 200,484<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, click at 200,484">

26. 👁 watched, 0.6 s after click at 200,484<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 0.6 s after click at 200,484">

27. 👁 watched, 1.1 s after click at 200,484<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 1.1 s after click at 200,484">

28. 👁 watched, 1.6 s after click at 200,484<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.6 s after click at 200,484">

29. 👁 watched, 2.1 s after click at 200,484<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 2.1 s after click at 200,484">

30. 👁 watched, 2.6 s after click at 200,484<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.6 s after click at 200,484">

31. 👁 watched, 3.1 s after click at 200,484<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 3.1 s after click at 200,484">

32. 👁 watched, 3.6 s after click at 200,484<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 3.6 s after click at 200,484">

33. 👁 watched, 4.1 s after click at 200,484<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 4.1 s after click at 200,484">

**The screen it ended on**, after: click at 226,430

<img src="final.png" width="512" alt="logging food on the watch: the final screen">
