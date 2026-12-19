# HistoryScreen · a sleep across midnight is listed on both days

✅ **Holds.** Yesterday (Fri 18 Dec) listed "Sleep · 4h 00m" over "Thu 10:00 PM – 2:00 AM" with "2h 00m" sleep. Two days ago is now headed by its short date alone, "Thu 17 Dec" (no Today/Yesterday prefix). It lists "Sleep · 4h 00m" over "10:00 PM – 2:00 AM" and counts "2h 00m" sleep.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a sleep across midnight is listed on both days
Given a sleep from 10:00 PM two days ago to 2:00 AM yesterday
Then yesterday lists "Sleep · 4h 00m" over the start's short weekday, "10:00 PM – 2:00 AM", and counts "2h 00m" sleep
And two days ago, headed by its short date alone, lists "10:00 PM – 2:00 AM" and counts "2h 00m" sleep
```

**Test data**

- a fresh US install with one sleep, from Thu 17 Dec 10:00 PM to Fri 18 Dec 2:00 AM (today being Sat 19 Dec)

**Steps** (34)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 243,654<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 243,654">

3. after: click at 66,126<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 66,126">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. after: click at 247,295<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 247,295">

6. after: click at 198,281<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 198,281">

7. after: click at 277,438<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 277,438">

8. after: click at 145,225<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 145,225">

9. after: click at 88,192<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 88,192">

10. after: click at 159,151<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 159,151">

11. after: click at 250,377<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 250,377">

12. after: click at 382,711<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 382,711">

13. after: click at 159,429<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,429">

14. after: click at 288,23<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 288,23">

15. after: click at 204,26<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 204,26">

16. after: click at 243,654<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 243,654">

17. after: click at 66,124<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 66,124">

18. after: click at 259,171<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 259,171">

19. after: click at 247,295<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 247,295">

20. after: click at 198,281<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 198,281">

21. after: click at 277,438<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 277,438">

22. after: click at 145,225<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 145,225">

23. after: click at 88,192<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 88,192">

24. after: click at 159,151<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 159,151">

25. after: click at 250,377<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 250,377">

26. after: click at 259,330<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 259,330">

27. after: click at 237,415<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 237,415">

28. after: click at 145,384<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 145,384">

29. after: click at 231,192<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 231,192">

30. after: click at 159,151<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 159,151">

31. after: click at 252,50<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 252,50">

32. after: click at 250,377<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 250,377">

33. after: click at 233,614<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 233,614">

34. after: click at 36,78<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 36,78">

**The screen it ended on**, after: click at 36,78

<img src="final.png" width="512" alt="a sleep across midnight is listed on both days: the final screen">
