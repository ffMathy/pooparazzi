# FeedWhileAsleep · the sheet says the sleep will end

✅ **Holds.** After tapping Feed during a sleep that started at 2:12 PM (Home: "Asleep, 20 minutes, since 2:12 PM"), the Feed sheet at 2:32 PM shows the row "Woke up will be logged too" directly under the nudge buttons (−15m, −10m, −5m, +5m).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the sheet says the sleep will end
Given a sleep that started 20 minutes ago
When the parent taps Feed
Then the Feed sheet reads "Woke up will be logged too" under the nudges
```

**Test data**

- a sleep started on Home and nudged back to 2:12 PM, 20 minutes before the Feed tap at 2:32 PM

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,711">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 159,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,641">

6. after: click at 52,591<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,591">

7. after: click at 196,591<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 196,591">

8. after: click at 233,647<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 233,647">

**The screen it ended on**, after: click at 85,553

<img src="final.png" width="512" alt="the sheet says the sleep will end: the final screen">
