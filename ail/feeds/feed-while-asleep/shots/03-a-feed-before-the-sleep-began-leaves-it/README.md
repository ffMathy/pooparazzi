# FeedWhileAsleep · a feed before the sleep began leaves it running

✅ **Holds.** After Just the time, the feed is logged at 1:12 PM ("Last fed 25m · 1:12 PM", Today shows 1 feed). The sleep keeps running: the Lamp reads "Asleep" with 20m since 1:17 PM, its start. The sleep button reads "Woke up", and the screen reader also reads "Woke up, end sleep · Asleep since 1:17 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed before the sleep began leaves it running
Given the Feed sheet of a sleep that started 20 minutes ago, nudged back 25 minutes
When the parent taps Just the time
Then the sleep keeps running: the Lamp reads "Asleep" since its start, and the sleep button "Woke up"
```

**Test data**

- a sleep started at 1:17 PM (20 minutes ago), its start nudged back from now
- a feed logged as Just the time, nudged back 25 minutes to 1:12 PM

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,711">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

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

9. after: click at 85,553<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 85,553">

10. after: click at 52,347<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 52,347">

11. after: click at 124,347<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 124,347">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="a feed before the sleep began leaves it running: the final screen">
