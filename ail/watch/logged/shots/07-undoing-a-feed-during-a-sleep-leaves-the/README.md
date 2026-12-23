# WatchLogged · undoing a feed during a sleep leaves the sleep running

❌ **Does not hold.** The app shows no screen at all: the display stayed entirely black after repeated waits, a click in the centre and Escape, with only an untitled 1024 × 768 window that draws nothing. The sleep could not be started and no feed could be logged, so Main never showed the title "Asleep 5m", the sleep edge button "Woke up" or the Feed row "No feeds yet" that the spec requires.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a feed during a sleep leaves the sleep running
Given a sleep that started 5 minutes ago
When the parent logs a food feed and taps Undo on its Logged
Then Main's title reads "Asleep" and how long since its start ("Asleep 5m" right then), the sleep edge button "Woke up", and the Feed row "No feeds yet"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 1 s after click at 512,384<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 1 s after click at 512,384">

3. 👁 watched, 2 s after click at 512,384<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2 s after click at 512,384">

4. 👁 watched, 3 s after click at 512,384<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 3 s after click at 512,384">

5. 👁 watched, press Escape<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, press Escape">

6. 👁 watched, 2.5 s after press Escape<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.5 s after press Escape">

7. 👁 watched, 5 s after press Escape<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 5 s after press Escape">

8. 👁 watched, 7.5 s after press Escape<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 7.5 s after press Escape">

9. 👁 watched, wait 15 s, not the 30 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, wait 15 s, not the 30 s asked for: a wait is at most 15 s, so a longer one takes several">

**The screen it ended on**, after: click at 512,384

<img src="final.png" width="512" alt="undoing a feed during a sleep leaves the sleep running: the final screen">
