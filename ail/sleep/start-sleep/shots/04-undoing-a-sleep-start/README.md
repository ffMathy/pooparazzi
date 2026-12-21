# StartSleep · undoing a sleep start

✅ **Holds.** After tapping Undo the receipt closed. Watched screen 1 (0.6 s) shows the notice card "Undone" with the undo icon in place of Today, and the sleep button reads "Start sleep" again. The notice still showed at 2.1 s (screen 4), with the 2.1 s mark counted from the tap, not from when the notice appeared. By 2.6 s (screen 5) and now, it is gone and Today (0 feeds, 0 pee, 0 poop, &lt;1m sleep) is back, so it lasted about two seconds.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: undoing a sleep start
Given the receipt of a sleep started now
When the parent taps Undo
Then the receipt closes and the notice reads "Undone"
And the sleep button reads "Start sleep" again
And two seconds later the notice is gone
```

**Test data**

- a fresh US install, onboarding skipped, then a sleep started with Start sleep and undone from its receipt

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 159,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,641">

6. 👁 watched, 0.6 s after click at 263,539<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 263,539">

7. 👁 watched, 1.2 s after click at 263,539<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.2 s after click at 263,539">

8. 👁 watched, 1.6 s after click at 263,539<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 263,539">

9. 👁 watched, 2.1 s after click at 263,539<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 263,539">

10. 👁 watched, 2.6 s after click at 263,539<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.6 s after click at 263,539">

11. 👁 watched, 3.1 s after click at 263,539<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after click at 263,539">

**The screen it ended on**, after: click at 263,539

<img src="final.png" width="512" alt="undoing a sleep start: the final screen">
