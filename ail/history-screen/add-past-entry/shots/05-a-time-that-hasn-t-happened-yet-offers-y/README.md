# AddPastEntry · a time that hasn't happened yet offers yesterday

✅ **Holds.** With the feed's time set to 11:55 PM today (phone time about 11:50 PM), the sheet read "11:55 PM hasn't happened yet. Log it for yesterday?" with "Use yesterday". Tapping it moved the day chip to "Yesterday" and cleared the message. After Save, History's "Yesterday · Thu 24 Dec" shows 1 feed and lists "Breast" at 11:55 PM.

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

- a new US install with nothing logged, phone time about 11:50 PM on Fri 25 Dec
- a past Breast feed set to 11:55 PM today, moved to yesterday (Thu 24 Dec) with Use yesterday and saved

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 710,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 710,712">

6. after: click at 830,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 830,712">

7. after: click at 830,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 830,712">

8. after: click at 830,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 830,712">

9. after: click at 830,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 830,712">

10. after: click at 830,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 830,712">

11. after: click at 830,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 830,712">

12. after: click at 830,712<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 830,712">

13. after: click at 830,712<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 830,712">

14. after: click at 830,712<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 830,712">

15. after: click at 830,712<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="a time that hasn't happened yet offers yesterday: the final screen">
