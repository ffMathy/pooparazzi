# QuickWidget · the sleep button logs in place

✅ **Holds.** After one tap on Start sleep, the 3×1 widget's sleep button read "Woke up", was spoken "Woke up, end sleep", and the widget showed no receipt. The app's Home now reads "Asleep", 1 m, since 12:12 PM.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the sleep button logs in place
Given a 3×1 widget at 260 × 100, with the baby awake
When the parent taps its Start sleep
Then its sleep button reads "Woke up", spoken "Woke up, end sleep", and the app's Home reads "Asleep"
And the widget shows no receipt
```

**Test data**

- a running sleep started at 12:12 PM by tapping Start sleep on the 3×1 widget

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 2 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 2 s">

3. after: scroll down at 600,130<br>
   <img src="step-03.png" width="512" alt="step 3: after: scroll down at 600,130">

4. after: click at 72,390<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 72,390">

5. after: click at 26,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 26,27">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. after: click at 26,27<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 26,27">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="the sleep button logs in place: the final screen">
