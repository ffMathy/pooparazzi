# AddPastEntry · a time that hasn't happened yet offers yesterday

✅ **Holds.** With the feed's time set to 11:50 PM today, the sheet read "11:50 PM hasn't happened yet. Log it for yesterday?" with "Use yesterday" and Save greyed out. Tapping Use yesterday moved the day chip to "Yesterday" and enabled Save. After Save, History's "Yesterday · Fri 25 Dec" shows 1 feed and lists "Breast" at 11:50 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a time that hasn't happened yet offers yesterday
Given a new install, on History
When the parent sets a past feed's time later today
Then it reads that time and "hasn't happened yet. Log it for yesterday?" with "Use yesterday"
And tapping Use yesterday moves the day chip to "Yesterday", and Save lists the feed on yesterday
```

**Test data**

- a new install (US) with nothing logged
- a past Breast feed set to 11:50 PM today, moved to yesterday with Use yesterday and saved

**Steps** (23)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.6 s after click at 359,712">

3. 👁 watched, click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 160,429">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.2 s after click at 288,23">

6. 👁 watched, click at 204,26<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 204,26">

7. 👁 watched, 1.1 s after click at 204,26<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 204,26">

8. 👁 watched, click at 243,654<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 243,654">

9. 👁 watched, 1.1 s after click at 243,654<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 243,654">

10. 👁 watched, click at 146,305<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 146,305">

11. 👁 watched, 1.1 s after click at 146,305<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 146,305">

12. 👁 watched, click at 118,162<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 118,162">

13. 👁 watched, 1.1 s after click at 118,162<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.1 s after click at 118,162">

14. 👁 watched, click at 250,377<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 250,377">

15. 👁 watched, 1.1 s after click at 250,377<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.1 s after click at 250,377">

16. 👁 watched, scroll down at 160,480<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, scroll down at 160,480">

17. after: click at 288,23<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 288,23">

18. 👁 watched, 0.8 s after click at 244,552<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.8 s after click at 244,552">

19. 👁 watched, click at 234,615<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 234,615">

20. 👁 watched, 0.9 s after click at 234,615<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.9 s after click at 234,615">

21. 👁 watched, click at 36,78<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, click at 36,78">

22. 👁 watched, 0.9 s after click at 36,78<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 0.9 s after click at 36,78">

23. 👁 watched, 1.8 s after click at 36,78<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 1.8 s after click at 36,78">

**The screen it ended on**, after: click at 244,552

<img src="final.png" width="512" alt="a time that hasn't happened yet offers yesterday: the final screen">
