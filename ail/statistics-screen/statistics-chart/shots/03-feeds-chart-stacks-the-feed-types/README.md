# StatisticsChart · Feeds' chart stacks the feed types

❌ **Does not hold.** not decided after 60 actions

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Feeds' chart stacks the feed types
Given on each of the last four days a Breast feed at 7:00 AM, a Bottle at 11:00 AM and a feed with Just the time at 3:00 PM, and Food at 6:00 PM yesterday
When the parent opens Statistics, then taps Feeds
Then Feeds reads "3.3"
And the legend reads "Breast 1.0", "Bottle 1.0", "Food 0.3" and "Just the time 1.0"
And it is spoken with "Breast 1.0 a day. Bottle 1.0 a day. Food 0.3 a day. Just the time 1.0 a day."
And pressing yesterday's bar reads yesterday's short date, "· 4", and the legend "Breast 1", "Bottle 1", "Food 1" and "Just the time 1"
```

**Test data**

- typed “00”

**Steps** (32)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,124<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,124">

3. after: click at 259,252<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 259,252">

4. 👁 watched, 0.6 s after click at 259,252<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 259,252">

5. 👁 watched, 1.1 s after click at 259,252<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 259,252">

6. 👁 watched, click at 940,650<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 940,650">

7. after: click at 259,252<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 259,252">

8. after: click at 940,400<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 940,400">

9. after: click at 940,400<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 940,400">

10. after: click at 940,400<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 940,400">

11. after: click at 940,400<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 940,400">

12. after: click at 182,66<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 182,66">

13. after: click at 159,151<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,151">

14. after: click at 250,376<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 250,376">

15. after: click at 233,614<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 233,614">

16. after: click at 243,654<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 243,654">

17. after: click at 940,400<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 940,400">

18. after: click at 940,400<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 940,400">

19. after: click at 117,162<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 117,162">

20. after: click at 252,50<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 252,50">

21. after: click at 940,400<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 940,400">

22. after: drag from 112,300 to 159,152<br>
   <img src="step-22.png" width="512" alt="step 22: after: drag from 112,300 to 159,152">

23. after: click at 940,400<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 940,400">

24. after: click at 940,400<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 940,400">

25. after: click at 940,400<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 940,400">

26. after: click at 940,400<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 940,400">

27. after: click at 940,400<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 940,400">

28. after: click at 940,400<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 940,400">

29. after: click at 940,400<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 940,400">

30. after: click at 940,400<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 940,400">

31. after: click at 940,400<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 940,400">

32. after: click at 940,400<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 940,400">

**The screen it ended on**, after: click at 940,400

<img src="final.png" width="512" alt="Feeds' chart stacks the feed types: the final screen">
