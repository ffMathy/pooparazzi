# AddPastEntry · a time that hasn't happened yet offers yesterday

✅ **Holds.** Setting the past feed's time to 6:00 PM, later than now, showed "6:00 PM hasn't happened yet. Log it for yesterday?" with a "Use yesterday" button. Tapping Use yesterday moved the day chip to "Yesterday". After Save, History's previous day (Yesterday · Sun 20 Dec) lists "Breast 6:00 PM" with 1 feed.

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

- a Breast feed logged at 6:00 PM yesterday (Sun 20 Dec) through Add past entry and Use yesterday

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 204,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,26">

6. after: click at 243,654<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 243,654">

7. after: click at 267,364<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 267,364">

8. after: click at 267,364<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 267,364">

9. after: click at 267,364<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 267,364">

10. after: click at 267,364<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 267,364">

11. after: click at 244,576<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 244,576">

12. after: click at 233,614<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 233,614">

13. after: wait 1.5 s<br>
   <img src="step-13.png" width="512" alt="step 13: after: wait 1.5 s">

**The screen it ended on**, after: click at 35,78

<img src="final.png" width="512" alt="a time that hasn't happened yet offers yesterday: the final screen">
