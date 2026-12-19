# FeedWhileAsleep · the sheet says the sleep will end

✅ **Holds.** During a sleep that started at 10:44 (21 minutes ago), tapping Feed opened the Feed sheet (11:05 AM). It reads "Woke up will be logged too" with the wake icon, in the row right under the −15m/−10m/−5m/+5m nudges. TalkBack also lists it there.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the sheet says the sleep will end
Given a sleep that started 20 minutes ago
When the parent taps Feed
Then the Feed sheet reads "Woke up will be logged too" under the nudges
```

**Test data**

- a sleep started at 10:44 AM, about 20 minutes before Feed was tapped, set with the Sleep started sheet's nudges

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,641<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,641">

3. after: click at 52,592<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 52,592">

4. after: click at 196,592<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 196,592">

5. after: click at 266,592<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 266,592">

6. after: click at 196,592<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 196,592">

7. after: click at 233,647<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 233,647">

**The screen it ended on**, after: click at 85,552

<img src="final.png" width="512" alt="the sheet says the sleep will end: the final screen">
