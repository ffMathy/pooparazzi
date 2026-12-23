# WatchComplications · complications while asleep

✅ **Holds.** On the face at 11:26 PM, "Asleep or awake" reads "&lt;1m" with the title "Asleep", spoken "Asleep less than a minute, since 11:26 PM", which is the sleep's start; "Sleep and last feed" reads "Asleep &lt;1m".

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

- a sleep started on the watch's Main screen at 11:26 PM, still running

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 226,455<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 226,455">

3. after: click at 226,494<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 226,494">

4. 👁 watched, 1.1 s after click at 226,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 226,712">

5. 👁 watched, 2.1 s after click at 226,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 226,712">

6. 👁 watched, 3.1 s after click at 226,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 3.1 s after click at 226,712">

**The screen it ended on**, after: click at 226,712

<img src="final.png" width="512" alt="complications while asleep: the final screen">
