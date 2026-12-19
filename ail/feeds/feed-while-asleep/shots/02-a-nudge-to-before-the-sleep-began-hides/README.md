# FeedWhileAsleep · a nudge to before the sleep began hides the note

✅ **Holds.** In the Feed sheet opened at 12:06 PM during a sleep since 11:44 AM, the parent tapped −15m and then −10m. The time read 11:41 AM, 25 minutes ago and before the sleep began, and the note "Woke up will be logged too" was gone (the screen before the last step). A tap on +5m now shows "11:46 AM · was 12:06 PM" with "Woke up will be logged too" back under the nudges.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a nudge to before the sleep began hides the note
Given the Feed sheet opened during a sleep that started 20 minutes ago
When the parent taps −15m and then −10m
Then the time reads 25 minutes ago, before the sleep began, and "Woke up will be logged too" is gone
And a tap on +5m brings it back
```

**Test data**

- a sleep started at 11:44 AM, about 20 minutes before the Feed sheet was opened at 12:06 PM

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. after: click at 124,347<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 124,347">

4. after: click at 267,371<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 267,371">

5. after: click at 195,347<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 195,347">

6. after: click at 267,371<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 267,371">

7. after: click at 264,298<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 264,298">

8. after: click at 85,552<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 85,552">

9. after: click at 53,347<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 53,347">

10. after: click at 124,347<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 124,347">

**The screen it ended on**, after: click at 267,371

<img src="final.png" width="512" alt="a nudge to before the sleep began hides the note: the final screen">
