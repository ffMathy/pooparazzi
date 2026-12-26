# FeedWhileAsleep · a feed before the sleep began leaves it running

✅ **Holds.** After tapping Just the time with the feed nudged back 25 minutes, Home shows "Last fed 26m · 2:48 PM", and the sleep keeps running: the Lamp reads "Asleep", 21m, since 2:53 PM (its start), and the sleep button reads "Woke up".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed before the sleep began leaves it running
Given the Feed sheet of a sleep that started 20 minutes ago, nudged back 25 minutes
When the parent taps Just the time
Then the sleep keeps running: the Lamp reads "Asleep" since its start, and the sleep button "Woke up"
```

**Test data**

- a running sleep started 20 minutes ago, at 2:53 PM (New: US with "sleep 20m to now")
- a feed with just the time at 2:48 PM, nudged back 25 minutes, before the sleep began

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.7 s after click at 359,712">

3. 👁 watched, click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 85,553">

4. after: click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 359,712">

5. after: click at 52,348<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 52,348">

6. after: click at 124,348<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 124,348">

7. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 159,641">

8. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 159,641">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="a feed before the sleep began leaves it running: the final screen">
