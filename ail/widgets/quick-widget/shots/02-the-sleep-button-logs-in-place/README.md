# QuickWidget · the sleep button logs in place

✅ **Holds.** After one tap on Start sleep, the 260 × 100 widget's sleep button read "Woke up", spoken "Woke up, end sleep", and the widget showed only its three buttons with no receipt. The app's Home now reads "Asleep", just now, since 1:57 PM.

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

- a sleep started at 1:57 PM by tapping Start sleep on the 260 × 100 widget, still running

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 2 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 2 s">

3. after: scroll down at 600,120<br>
   <img src="step-03.png" width="512" alt="step 3: after: scroll down at 600,120">

**The screen it ended on**, after: click at 102,390

<img src="final.png" width="512" alt="the sleep button logs in place: the final screen">
