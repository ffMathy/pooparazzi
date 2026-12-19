# HistoryScreen · stepping back to yesterday

✅ **Holds.** Previous day showed "Yesterday · Fri 18 Dec" with "1h 00m" sleep. Its row read "Sleep · 1h 00m" over "1:00 PM – 2:00 PM", spoken "Sleep, 1 hour, 1:00 PM to 2:00 PM", and Previous day was disabled. After Next day the day reads "Today · Sat 19 Dec" and the list reads "Nothing logged on this day." TalkBack reads "Previous day · button" with no "disabled", so it can be tapped; Next day is now disabled.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: stepping back to yesterday
Given a sleep yesterday from 1:00 PM to 2:00 PM, and nothing before it
When the parent taps Previous day
Then the day reads "Yesterday ·" and yesterday's short date, and the counts "1h 00m" sleep
And the list reads "Sleep · 1h 00m" over "1:00 PM – 2:00 PM", spoken "Sleep, 1 hour, 1:00 PM to 2:00 PM"
And Previous day can't be tapped
When the parent taps Next day
Then the day reads "Today ·" and today's short date again, its list "Nothing logged on this day.", and Previous day can be tapped
```

**Test data**

- on a new US install, a sleep added from History's Add entry: yesterday (Fri 18 Dec) 1:00 PM to 2:00 PM, the only entry

**Steps** (30)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 204,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,26">

6. after: click at 243,654<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 243,654">

7. after: click at 52,126<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 52,126">

8. 👁 watched, 0.6 s after click at 259,171<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 259,171">

9. 👁 watched, 1.1 s after click at 259,171<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 259,171">

10. 👁 watched, click at 145,225<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 145,225">

11. after: click at 259,171<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 259,171">

12. after: click at 201,162<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 201,162">

13. after: click at 159,151<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 159,151">

14. after: click at 250,377<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 250,377">

15. after: click at 145,384<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 145,384">

16. after: click at 231,192<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 231,192">

17. after: click at 159,151<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 159,151">

18. after: click at 250,377<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 250,377">

19. 👁 watched, 0.6 s after click at 259,171<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 0.6 s after click at 259,171">

20. 👁 watched, 1.1 s after click at 259,171<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.1 s after click at 259,171">

21. 👁 watched, 1.6 s after click at 259,171<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.6 s after click at 259,171">

22. 👁 watched, click at 237,256<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, click at 237,256">

23. after: click at 259,171<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 259,171">

24. 👁 watched, 0.6 s after click at 259,330<br>
   <img src="step-24.png" width="512" alt="step 24: 👁 watched, 0.6 s after click at 259,330">

25. 👁 watched, 1.1 s after click at 259,330<br>
   <img src="step-25.png" width="512" alt="step 25: 👁 watched, 1.1 s after click at 259,330">

26. 👁 watched, 1.6 s after click at 259,330<br>
   <img src="step-26.png" width="512" alt="step 26: 👁 watched, 1.6 s after click at 259,330">

27. 👁 watched, click at 237,415<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, click at 237,415">

28. after: click at 259,330<br>
   <img src="step-28.png" width="512" alt="step 28: after: click at 259,330">

29. after: click at 233,615<br>
   <img src="step-29.png" width="512" alt="step 29: after: click at 233,615">

30. after: click at 36,78<br>
   <img src="step-30.png" width="512" alt="step 30: after: click at 36,78">

**The screen it ended on**, after: click at 283,78

<img src="final.png" width="512" alt="stepping back to yesterday: the final screen">
