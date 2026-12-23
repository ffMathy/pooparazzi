# WatchLogged · undoing a wake-up resumes the sleep

❌ **Does not hold.** The app never showed: the screen stayed entirely black, with only an untitled 1024 × 768 window, after waits of 5 s and 15 s, a click in the middle and F1. No Main, Logged or Undo appeared, so the 10-minute sleep could not be set up and the scenario was not performed. The spec expects Main to read "Asleep 10m" with the edge button "Woke up"; the app shows nothing. This is a failure of the app to open or draw on this display, not an observed fault in Undo. The spec describes a Wear OS app, so check that the watch emulator or app actually started here.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a wake-up resumes the sleep
Given a sleep that started 10 minutes ago, just ended with Woke up
When the parent taps Undo on its Logged
Then Main shows the sleep running again: the title reads "Asleep" and how long since its start in clock minutes ("Asleep 10m" right then) and the sleep edge button "Woke up"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 1 s after click at 512,384<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 1 s after click at 512,384">

3. 👁 watched, 2 s after click at 512,384<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2 s after click at 512,384">

4. 👁 watched, press F1<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, press F1">

5. 👁 watched, 2 s after press F1<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2 s after press F1">

6. 👁 watched, 4 s after press F1<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 4 s after press F1">

7. 👁 watched, wait 15 s<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, wait 15 s">

**The screen it ended on**, after: click at 512,384

<img src="final.png" width="512" alt="undoing a wake-up resumes the sleep: the final screen">
