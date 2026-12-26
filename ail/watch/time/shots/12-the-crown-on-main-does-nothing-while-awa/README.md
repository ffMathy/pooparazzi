# WatchTime · the crown on main does nothing while awake

✅ **Holds.** With the baby awake (edge button "Start sleep", no "Asleep" title), turning the crown 3 notches on Main changed nothing: all watched screens and the current one still show 1:28, "No feeds yet", "No diapers yet" and "Start sleep" in the same places, and Time did not open.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the crown on main does nothing while awake
Given the baby is awake on Main
When the parent turns the crown
Then Main stays as it was
```

**Test data**

- a freshly reset watch (New watch) with no feeds, diapers or sleeps logged, so the baby is awake

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. 👁 watched, 0.6 s after scroll down at 227,345<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after scroll down at 227,345">

4. 👁 watched, 1.1 s after scroll down at 227,345<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after scroll down at 227,345">

5. 👁 watched, 1.6 s after scroll down at 227,345<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after scroll down at 227,345">

6. 👁 watched, 2.1 s after scroll down at 227,345<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.1 s after scroll down at 227,345">

**The screen it ended on**, after: scroll down at 227,345

<img src="final.png" width="512" alt="the crown on main does nothing while awake: the final screen">
