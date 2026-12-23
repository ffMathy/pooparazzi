# WatchLogged · undo takes a watch log back

✅ **Holds.** With Logged showing "Food at 8:35 PM" for more than a second (1.7 s on the stepped clock), one tap on Undo showed "Undone". Two clock steps later (1.7 s, just past a second and a half) Main is back and its Feed row reads "No feeds yet".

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

- a new watch with no logs (New watch)
- a food feed logged on the watch at 8:35 PM, then undone

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 695,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 695,712">

5. after: click at 825,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 825,712">

6. 👁 watched, 0.4 s after click at 227,508<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.4 s after click at 227,508">

7. 👁 watched, 0.7 s after click at 227,508<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.7 s after click at 227,508">

8. 👁 watched, 0.9 s after click at 227,508<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.9 s after click at 227,508">

9. 👁 watched, 1.3 s after click at 227,508<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.3 s after click at 227,508">

10. 👁 watched, click at 825,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 825,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="undo takes a watch log back: the final screen">
