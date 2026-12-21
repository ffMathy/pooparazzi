# TodayGrid · tapping Today opens History

✅ **Holds.** After tapping the Today block on Home (new install, nothing logged), the History screen opened with the day header "Today · Mon 21 Dec", today's date. The screen reader also reads "History" and "Today · Mon 21 Dec".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping Today opens History
Given a new install
When the parent taps Today
Then History opens on "Today ·" and today's date
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: click at 363,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 363,712">

5. after: click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,429">

6. after: click at 288,22<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,22">

**The screen it ended on**, after: click at 155,430

<img src="final.png" width="512" alt="tapping Today opens History: the final screen">
