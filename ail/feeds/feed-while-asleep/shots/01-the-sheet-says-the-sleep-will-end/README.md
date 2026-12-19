# FeedWhileAsleep · the sheet says the sleep will end

✅ **Holds.** Home shows the sleep running (Asleep, 21 m, since 11:44 AM). After tapping Feed, the Feed sheet (12:05 PM) reads "Woke up will be logged too" in a row directly under the nudges.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the sheet says the sleep will end
Given a sleep that started 20 minutes ago
When the parent taps Feed
Then the Feed sheet reads "Woke up will be logged too" under the nudges
```

**Test data**

- a sleep started at 11:44 AM, moved back 20 minutes on its Sleep started sheet with −15m and −5m (an accidental Woke up was undone)

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,641<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,641">

3. after: click at 52,592<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 52,592">

4. after: click at 195,592<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 195,592">

5. after: click at 233,647<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,647">

6. after: wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1 s">

**The screen it ended on**, after: click at 85,552

<img src="final.png" width="512" alt="the sheet says the sleep will end: the final screen">
