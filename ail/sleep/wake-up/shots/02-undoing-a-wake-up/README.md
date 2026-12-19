# WakeUp · undoing a wake-up

✅ **Holds.** After tapping Undo, the notice reads "Undone" (gone again by 2.6 s). The Lamp reads "Asleep" since 7:02 PM, the sleep's start 20 minutes before the 7:22 PM wake-up; it shows 21 m only because a minute has passed. The sleep button reads "Woke up" (TalkBack: "Woke up, end sleep · Asleep since 7:02 PM").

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

- a sleep started at 7:02 PM and ended with Woke up at 7:22 PM (Slept 20m), on a fresh US install

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.5 s after click at 263,540<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.5 s after click at 263,540">

3. 👁 watched, 1 s after click at 263,540<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1 s after click at 263,540">

4. 👁 watched, 1.4 s after click at 263,540<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.4 s after click at 263,540">

5. 👁 watched, 1.8 s after click at 263,540<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.8 s after click at 263,540">

6. 👁 watched, 2.2 s after click at 263,540<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.2 s after click at 263,540">

7. 👁 watched, 2.6 s after click at 263,540<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.6 s after click at 263,540">

8. 👁 watched, 3 s after click at 263,540<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 3 s after click at 263,540">

**The screen it ended on**, after: click at 263,540

<img src="final.png" width="512" alt="undoing a wake-up: the final screen">
