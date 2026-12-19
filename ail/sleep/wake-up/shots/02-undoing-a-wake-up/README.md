# WakeUp · undoing a wake-up

✅ **Holds.** After tapping Undo on the Woke up receipt, the notice reads "Undone" (watched screens 1–3, gone by screen 4, about two seconds). The sleep runs again from its original start: the Lamp reads "Asleep" 22m with 10:34 AM, the time the sleep began, and the sleep button reads "Woke up" (screen reader: "Woke up, end sleep · Asleep since 10:34 AM"). A "Couldn't save · Tap to retry" indicator also appears at the top left; the scenario doesn't mention it.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a wake-up
Given a sleep that started 20 minutes ago has just been ended with Woke up
When the parent taps Undo on its receipt
Then the notice reads "Undone"
And the sleep runs again: the Lamp reads "Asleep" since its start 20 minutes ago, and the sleep button "Woke up"
```

**Test data**

- a sleep started at 10:34 AM, ended with Woke up at 10:55 AM (Slept 21m), then undone

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 263,540<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 263,540">

3. 👁 watched, 1.1 s after click at 263,540<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 263,540">

4. 👁 watched, 1.6 s after click at 263,540<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.6 s after click at 263,540">

5. 👁 watched, 2.1 s after click at 263,540<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 263,540">

6. 👁 watched, 2.6 s after click at 263,540<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.6 s after click at 263,540">

7. 👁 watched, 3.1 s after click at 263,540<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 3.1 s after click at 263,540">

**The screen it ended on**, after: click at 263,540

<img src="final.png" width="512" alt="undoing a wake-up: the final screen">
