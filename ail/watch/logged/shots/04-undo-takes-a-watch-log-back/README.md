# WatchLogged · undo takes a watch log back

❌ **Does not hold.** The app never showed: the display stayed entirely black after a 5 s wait, a click in the middle (watched) and Escape (watched for 10 s), with only an untitled 1024 × 768 window open. No Main, Feed row or Logged was visible, so a food feed could not be logged and Undo could not be tapped; the spec says Undone reads "Undone" and then Main is back with the Feed row reading "No feeds yet", and neither was shown.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undo takes a watch log back
Given Logged for a food feed, after its first second
When the parent taps Undo
Then Undone reads "Undone"
And a second and a half later Main is back, the Feed row reading "No feeds yet"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 1.1 s after click at 512,384<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 1.1 s after click at 512,384">

3. 👁 watched, 2.1 s after click at 512,384<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.1 s after click at 512,384">

4. 👁 watched, 3 s after click at 512,384<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 3 s after click at 512,384">

5. 👁 watched, 4 s after click at 512,384<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 4 s after click at 512,384">

6. 👁 watched, press Escape<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, press Escape">

7. 👁 watched, 2 s after press Escape<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2 s after press Escape">

8. 👁 watched, 4 s after press Escape<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 4 s after press Escape">

9. 👁 watched, 6 s after press Escape<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 6 s after press Escape">

10. 👁 watched, 8 s after press Escape<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 8 s after press Escape">

11. 👁 watched, 10 s after press Escape<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 10 s after press Escape">

**The screen it ended on**, after: click at 512,384

<img src="final.png" width="512" alt="undo takes a watch log back: the final screen">
