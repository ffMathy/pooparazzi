# WatchSettings · what the watch face shows

✅ **Holds.** Settings shows "On the watch face" listing "Next feed", "Next poop" and "Next sleep and wake-up", with the hint "The watch face shows the earliest of these, while the baby sleeps and while awake." under them. All three were ticked on the screen before the tap (step 6). After one tap on "Next poop" its box is empty, and "Next feed" and "Next sleep and wake-up" are still ticked.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: what the watch face shows
Given Settings on a new install
Then "On the watch face" lists "Next feed", "Next poop" and "Next sleep and wake-up", all ticked
And under them "The watch face shows the earliest of these, while the baby sleeps and while awake."
When the parent taps "Next poop"
Then "Next poop" is no longer ticked, and the other two still are
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 289,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,26">

6. after: scroll down at 160,500<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 160,500">

**The screen it ended on**, after: click at 159,493

<img src="final.png" width="512" alt="what the watch face shows: the final screen">
