# FeedWhileAsleep · a nudge to before the sleep began hides the note

✅ **Holds.** The sleep started at 2:13 PM. After −15m and −10m the Feed sheet's time read 2:08 PM (25 minutes ago, before the sleep began), and the "Woke up will be logged too" note was gone. After a tap on +5m the sheet now reads "2:13 PM · was 2:33 PM", and "Woke up will be logged too" shows again under the nudges.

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

- a sleep started from Home with its start nudged back 20 minutes, to 2:13 PM

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 159,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,641">

6. after: click at 53,592<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 53,592">

7. after: click at 195,592<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 195,592">

8. after: click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 233,647">

9. after: click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 85,553">

10. after: click at 53,347<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 53,347">

11. after: click at 124,347<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 124,347">

**The screen it ended on**, after: click at 266,371

<img src="final.png" width="512" alt="a nudge to before the sleep began hides the note: the final screen">
