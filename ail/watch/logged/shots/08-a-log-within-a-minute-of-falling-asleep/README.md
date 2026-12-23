# WatchLogged · a log within a minute of falling asleep cancels the sleep

❌ **Does not hold.** The app shows nothing: the only window is an untitled 1024 × 768 one that stayed entirely black through repeated waits, a click in the centre and Escape. Main never appeared, so no sleep could be started and no diaper change logged; the scenario says Logged reads "Diaper at" the time now over "Sleep cancelled too", and neither that nor the "Start sleep" edge button is on the screen.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a log within a minute of falling asleep cancels the sleep
Given a sleep started a few seconds ago, its Logged closed
When the parent logs a plain diaper change
Then Logged reads "Diaper at" the time now over "Sleep cancelled too"
And once Logged has closed, the sleep edge button reads "Start sleep" with no state
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (13)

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

9. 👁 watched, wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

10. 👁 watched, 2.5 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.5 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

11. 👁 watched, 5 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 5 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

12. 👁 watched, 7.5 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 7.5 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

13. 👁 watched, 10 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 10 s after wait 15 s, not the 20 s asked for: a wait is at most 15 s, so a longer one takes several">

**The screen it ended on**, after: click at 512,384

<img src="final.png" width="512" alt="a log within a minute of falling asleep cancels the sleep: the final screen">
