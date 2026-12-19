# TypicalDay · a typical day needs three logged days

✅ **Holds.** On Statistics, the Typical day card (Last 30 days) reads "A typical day shows once 3 days in this range are logged." TalkBack reads that line too.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a typical day needs three logged days
Given a pee diaper at 9:00 AM yesterday and two days ago
When the parent opens Statistics
Then the Typical day card reads "A typical day shows once 3 days in this range are logged."
```

**Test data**

- a pee diaper at 9:00 AM on Fri 18 Dec (yesterday)
- a pee diaper at 9:00 AM on Thu 17 Dec (two days ago)
- set up on a fresh US install with onboarding skipped

**Steps** (34)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,711">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 204,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,26">

6. after: wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1 s">

7. after: click at 243,654<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 243,654">

8. after: click at 253,126<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 253,126">

9. after: click at 87,362<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 87,362">

10. after: click at 259,171<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 259,171">

11. after: click at 237,256<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 237,256">

12. after: click at 146,225<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 146,225">

13. after: click at 77,233<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 77,233">

14. after: click at 159,152<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 159,152">

15. after: click at 252,50<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 252,50">

16. after: click at 250,377<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 250,377">

17. after: click at 233,614<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 233,614">

18. after: click at 36,78<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 36,78">

19. after: click at 243,654<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 243,654">

20. after: click at 253,126<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 253,126">

21. after: click at 87,362<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 87,362">

22. after: click at 249,171<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 249,171">

23. after: click at 247,295<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 247,295">

24. after: click at 198,281<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 198,281">

25. after: click at 278,438<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 278,438">

26. after: click at 146,225<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 146,225">

27. after: click at 77,233<br>
   <img src="step-27.png" width="512" alt="step 27: after: click at 77,233">

28. after: click at 159,152<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 159,152">

29. after: click at 252,50<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 252,50">

30. after: click at 250,377<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 250,377">

31. after: click at 233,614<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 233,614">

32. after: click at 36,78<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 36,78">

33. after: click at 263,26<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 263,26">

34. after: wait 1 s<br>
   <img src="step-34.png" width="512" alt="step 34: after: wait 1 s">

**The screen it ended on**, after: scroll down at 160,450

<img src="final.png" width="512" alt="a typical day needs three logged days: the final screen">
