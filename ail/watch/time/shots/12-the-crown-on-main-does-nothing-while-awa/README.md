# WatchTime · the crown on main does nothing while awake

✅ **Holds.** With the baby awake on Main ("Start sleep", "Awake since 7:28 PM"), turning the crown three notches left Main as it was: the same "No feeds yet" and "No diapers yet" rows and "Start sleep" edge button in the same places, with no Time screen on any watched screen or now. Only the clock minute moved on (7:28 to 7:29, awake time "just now" to "1m").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown on main does nothing while awake
Given the baby is awake on Main
When the parent turns the crown
Then Main stays as it was
```

**Test data**

- a running sleep left by an earlier scenario, ended with Woke up on the watch at 7:28 PM, so the baby is awake

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 76,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 76,712">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after scroll down at 227,345">

5. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after scroll down at 227,345">

6. 👁 watched, 1.6 s after scroll down at 227,345<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after scroll down at 227,345">

7. 👁 watched, 2.1 s after scroll down at 227,345<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after scroll down at 227,345">

**The screen it ended on**, after: scroll down at 227,345

<img src="final.png" width="512" alt="the crown on main does nothing while awake: the final screen">
