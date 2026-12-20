# StartSleep · undoing a sleep start

✅ **Holds.** Watched screens 1–4 (0.6 s to 2.1 s after Undo) show the receipt closed and a card reading "Undone" with the undo icon in place of Today. The sleep button reads "Start sleep" again. From watched screen 5 (2.6 s) and on the screen now, the notice is gone and the Today summary is back, so it disappeared about two seconds later.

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

- a fresh US install with onboarding skipped and the baby awake; one sleep started from Home and then undone

**Steps** (12)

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

6. 👁 watched, 0.6 s after click at 264,539<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.6 s after click at 264,539">

7. 👁 watched, 1.1 s after click at 264,539<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 264,539">

8. 👁 watched, 1.6 s after click at 264,539<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.6 s after click at 264,539">

9. 👁 watched, 2.1 s after click at 264,539<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 264,539">

10. 👁 watched, 2.6 s after click at 264,539<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.6 s after click at 264,539">

11. 👁 watched, 3.1 s after click at 264,539<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after click at 264,539">

12. 👁 watched, 3.6 s after click at 264,539<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.6 s after click at 264,539">

**The screen it ended on**, after: click at 264,539

<img src="final.png" width="512" alt="undoing a sleep start: the final screen">
