# WatchLogged · a feed during a sleep wakes the baby too

❌ **Does not hold.** The app shows nothing: the whole 1024 × 768 screen stayed black through repeated waits, a click in the centre and Escape, with only an untitled full-screen window listed. Main never appeared, so the sleep and the food feed could not be logged, and neither Logged's "Food at" over "Woke up too" nor Main's "Start sleep" with "Awake since" was shown.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a feed during a sleep wakes the baby too
Given a sleep that started 5 minutes ago
When the parent logs a food feed and Logged closes
Then Logged read "Food at" the time now over "Woke up too"
And Main's sleep edge button reads "Start sleep", in the state "Awake since" the feed's time
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 1 s after click at 512,384<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 1 s after click at 512,384">

3. 👁 watched, 2 s after click at 512,384<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2 s after click at 512,384">

4. 👁 watched, 3 s after click at 512,384<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 3 s after click at 512,384">

5. 👁 watched, press Escape<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, press Escape">

6. 👁 watched, 2 s after press Escape<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2 s after press Escape">

7. 👁 watched, 4 s after press Escape<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 4 s after press Escape">

8. 👁 watched, 6 s after press Escape<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 6 s after press Escape">

9. 👁 watched, 8 s after press Escape<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 8 s after press Escape">

10. 👁 watched, wait 15 s, not the 30 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, wait 15 s, not the 30 s asked for: a wait is at most 15 s, so a longer one takes several">

**The screen it ended on**, after: click at 512,384

<img src="final.png" width="512" alt="a feed during a sleep wakes the baby too: the final screen">
