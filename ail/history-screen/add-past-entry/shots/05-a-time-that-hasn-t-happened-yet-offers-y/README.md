# AddPastEntry · a time that hasn't happened yet offers yesterday

✅ **Holds.** Setting the new feed to 5:03 PM, later than now (about 4:58 PM), showed "5:03 PM hasn't happened yet. Log it for yesterday?" with "Use yesterday". Tapping it moved the day chip to "Yesterday", and Save closed the sheet. History's previous day (Yesterday · Fri 18 Dec) now lists "Breast 5:03 PM", with 1 feed counted.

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

- a Breast feed added from History at 5:03 PM, moved to yesterday (Fri 18 Dec) by Use yesterday

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 204,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,27">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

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

12. after: click at 233,615<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 233,615">

**The screen it ended on**, after: click at 36,78

<img src="final.png" width="512" alt="a time that hasn't happened yet offers yesterday: the final screen">
