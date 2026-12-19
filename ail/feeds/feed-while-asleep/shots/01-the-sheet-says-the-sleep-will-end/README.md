# FeedWhileAsleep · the sheet says the sleep will end

✅ **Holds.** After tapping Feed during a sleep that started at 7:54 PM (Home reads Asleep 21 m), the Feed sheet at 8:15 PM shows the row "Woke up will be logged too" with the wake icon, directly under the −15m/−10m/−5m/+5m nudges.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the sheet says the sleep will end
Given a sleep that started 20 minutes ago
When the parent taps Feed
Then the Feed sheet reads "Woke up will be logged too" under the nudges
```

**Test data**

- a sleep started from Home, its start nudged back to 7:54 PM (about 20 minutes before the Feed tap)

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 160,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,641">

6. after: click at 52,591<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,591">

7. after: click at 266,592<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 266,592">

8. after: click at 266,592<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 266,592">

9. after: click at 195,592<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 195,592">

10. after: click at 233,647<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 233,647">

**The screen it ended on**, after: click at 85,553

<img src="final.png" width="512" alt="the sheet says the sleep will end: the final screen">
