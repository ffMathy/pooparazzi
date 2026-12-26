# AddPastEntry · every kind of past diaper is listed by its kind

✅ **Holds.** History on "Yesterday · Fri 25 Dec" lists "Pee + poop" 12:00 PM above "Diaper" 11:00 AM: each named by its kind, newest first, each with its time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: every kind of past diaper is listed by its kind
Given past diapers yesterday: one with nothing ticked at 11:00 AM and one with Pee and Poop at 12:00 PM
Then yesterday lists "Pee + poop" and "Diaper", newest first, each with its time
```

**Test data**

- a past diaper yesterday at 11:00 AM with nothing ticked
- a past diaper yesterday at 12:00 PM with Pee and Poop ticked

**Steps** (27)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 4.1 s after click at 359,712">

3. 👁 watched, click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 160,429">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,23">

6. after: click at 204,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 204,27">

7. after: click at 243,654<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 243,654">

8. after: click at 253,125<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 253,125">

9. after: click at 259,171<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 259,171">

10. after: click at 237,256<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 237,256">

11. after: click at 146,225<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 146,225">

12. after: click at 118,162<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 118,162">

13. after: click at 159,151<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,151">

14. after: click at 252,50<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 252,50">

15. after: click at 250,377<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 250,377">

16. after: click at 234,615<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 234,615">

17. after: click at 243,654<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 243,654">

18. after: click at 253,125<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 253,125">

19. after: click at 259,171<br>
   <img src="step-19.png" width="512" alt="step 19: after: click at 259,171">

20. after: click at 237,256<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 237,256">

21. after: click at 146,225<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 146,225">

22. after: click at 159,151<br>
   <img src="step-22.png" width="512" alt="step 22: after: click at 159,151">

23. after: click at 159,151<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 159,151">

24. after: click at 250,377<br>
   <img src="step-24.png" width="512" alt="step 24: after: click at 250,377">

25. after: click at 87,362<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 87,362">

26. after: click at 231,362<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 231,362">

27. after: wait 1.5 s<br>
   <img src="step-27.png" width="512" alt="step 27: after: wait 1.5 s">

**The screen it ended on**, after: click at 36,78

<img src="final.png" width="512" alt="every kind of past diaper is listed by its kind: the final screen">
