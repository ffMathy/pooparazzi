# AddPastEntry · every kind of past feed is listed by its kind

✅ **Holds.** Under "Yesterday · Fri 25 Dec" the list reads "Breast · Left" 10:00 AM, "Food" 9:00 AM and "Bottle · Milk" 8:00 AM, in that order (newest first), each with its time; the summary counts 3 feeds.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: every kind of past feed is listed by its kind
Given past feeds yesterday: a Bottle of Milk at 8:00 AM, a Food at 9:00 AM and a Breast on the Left at 10:00 AM
Then yesterday lists "Breast · Left", "Food" and "Bottle · Milk", newest first, each with its time
```

**Test data**

- a new US install with onboarding and the intro tour skipped
- a past feed yesterday at 8:00 AM: Bottle, Milk
- a past feed yesterday at 9:00 AM: Food
- a past feed yesterday at 10:00 AM: Breast, Left

**Steps** (38)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 204,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,26">

6. after: wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1 s">

7. after: click at 243,654<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 243,654">

8. after: click at 160,205<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 160,205">

9. after: click at 75,450<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 75,450">

10. after: click at 260,252<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 260,252">

11. after: click at 237,337<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 237,337">

12. after: click at 145,305<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 145,305">

13. after: click at 88,275<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 88,275">

14. after: click at 159,151<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 159,151">

15. after: click at 252,50<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 252,50">

16. after: click at 250,377<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 250,377">

17. after: click at 234,615<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 234,615">

18. after: click at 243,654<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 243,654">

19. after: click at 253,205<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 253,205">

20. after: click at 260,252<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 260,252">

21. after: click at 237,337<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 237,337">

22. after: click at 145,305<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 145,305">

23. after: click at 77,233<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 77,233">

24. after: click at 159,151<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 159,151">

25. after: click at 252,50<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 252,50">

26. after: click at 250,377<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 250,377">

27. after: wait 1.5 s<br>
   <img src="step-27.png" width="512" alt="step 27: after: wait 1.5 s">

28. after: wait 1.5 s<br>
   <img src="step-28.png" width="512" alt="step 28: after: wait 1.5 s">

29. after: click at 65,205<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 65,205">

30. after: click at 86,477<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 86,477">

31. after: click at 260,252<br>
   <img src="step-31.png" width="512" alt="step 31: after: click at 260,252">

32. after: click at 237,337<br>
   <img src="step-32.png" width="512" alt="step 32: after: click at 237,337">

33. after: click at 145,305<br>
   <img src="step-33.png" width="512" alt="step 33: after: click at 145,305">

34. after: click at 88,192<br>
   <img src="step-34.png" width="512" alt="step 34: after: click at 88,192">

35. after: click at 159,151<br>
   <img src="step-35.png" width="512" alt="step 35: after: click at 159,151">

36. after: click at 252,50<br>
   <img src="step-36.png" width="512" alt="step 36: after: click at 252,50">

37. after: click at 250,377<br>
   <img src="step-37.png" width="512" alt="step 37: after: click at 250,377">

38. after: click at 234,615<br>
   <img src="step-38.png" width="512" alt="step 38: after: click at 234,615">

**The screen it ended on**, after: click at 35,78

<img src="final.png" width="512" alt="every kind of past feed is listed by its kind: the final screen">
