# AddPastEntry · a time that hasn't happened yet offers yesterday

✅ **Holds.** With a past feed set to 11:01 PM today (phone time about 9:16 PM), the sheet read "11:01 PM hasn't happened yet. Log it for yesterday?" with "Use yesterday" and Save greyed. Tapping Use yesterday moved the day chip to "Yesterday" and cleared the error. After Save, History on "Yesterday · Wed 23 Dec" lists "Breast 11:01 PM" and counts 1 feed.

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

- a fresh US install with nothing logged
- a past Breast feed set to 11:01 PM today, then moved to yesterday (Wed 23 Dec) with Use yesterday and saved

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,23">

7. after: click at 204,27<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 204,27">

8. after: click at 243,654<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 243,654">

9. after: click at 146,305<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 146,305">

10. after: click at 118,163<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 118,163">

11. after: click at 250,377<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 250,377">

12. after: scroll down at 160,470<br>
   <img src="step-12.png" width="512" alt="step 12: after: scroll down at 160,470">

13. after: click at 244,552<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 244,552">

14. after: wait 1.5 s<br>
   <img src="step-14.png" width="512" alt="step 14: after: wait 1.5 s">

**The screen it ended on**, after: click at 36,78

<img src="final.png" width="512" alt="a time that hasn't happened yet offers yesterday: the final screen">
