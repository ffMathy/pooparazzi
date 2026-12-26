# WatchComplications · complications while asleep

✅ **Holds.** With the clock at 6:50 AM and the sleep started at 6:50 AM, "Asleep or awake" reads "&lt;1m" with the title "Asleep", spoken "Asleep less than a minute, since 6:50 AM". "Sleep and last feed" reads "Asleep &lt;1m" (title "Fed 1m ago").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: complications while asleep
Given a sleep started on the watch a moment ago
When the parent looks at the face
Then "Asleep or awake" reads how long in clock minutes ("<1m" within the start's minute) with the title "Asleep", spoken "Asleep" that duration ", since" the sleep's start ("Asleep less than a minute, since")
And "Sleep and last feed" reads "Asleep" and that duration ("Asleep <1m")
```

**Test data**

- a sleep started on the watch at 6:50 AM with Main's sleep edge button, still running

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 226,455<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 226,455">

3. after: click at 227,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,494">

**The screen it ended on**, after: click at 226,712

<img src="final.png" width="512" alt="complications while asleep: the final screen">
