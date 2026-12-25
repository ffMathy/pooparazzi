# WatchOngoing · tapping the ongoing activity opens main

✅ **Holds.** With a sleep running since 10:18 AM and the app left on Diaper, tapping the Ongoing Activity on the watch face opened the app on Main: the title line reads "Asleep &lt;1m", the Feed and Diaper rows show, and the sleep edge button reads "Woke up" (just now).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the ongoing activity opens main
Given a sleep started on the watch a moment ago, and the app left on Diaper
When the parent taps the Ongoing Activity
Then the app opens on Main, its sleep edge button reading "Woke up"
```

**Test data**

- a sleep started on the watch at 10:18 AM, still running
- no feeds or diapers logged; the app left on the Diaper screen before going to the face

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,430<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,430">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

4. after: click at 227,250<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,250">

5. after: click at 76,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 76,712">

6. after: click at 227,376<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,376">

7. after: click at 225,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 225,712">

**The screen it ended on**, after: click at 227,456

<img src="final.png" width="512" alt="tapping the ongoing activity opens main: the final screen">
