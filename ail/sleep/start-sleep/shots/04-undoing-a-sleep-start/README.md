# StartSleep · undoing a sleep start

✅ **Holds.** After the Undo tap the receipt closed: by 1.1 s the bottom sheet and its controls are gone from the TalkBack list. The card in place of Today read "Undone" with the undo icon, and the sleep button read "Start sleep". At 0.7–2.1 s the notice was still there; by 2.6 s it was gone and Today showed again (0 feeds, 0 pee, 0 poop, &lt;1m sleep). The button still reads "Start sleep" now.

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

- a sleep started from Home with Start sleep, then taken back with Undo on its receipt

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. after: click at 233,647<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 233,647">

4. 👁 watched, 0.7 s after click at 263,539<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.7 s after click at 263,539">

5. 👁 watched, 1.1 s after click at 263,539<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 263,539">

6. 👁 watched, 1.6 s after click at 263,539<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 263,539">

7. 👁 watched, 2.1 s after click at 263,539<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 263,539">

8. 👁 watched, 2.6 s after click at 263,539<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.6 s after click at 263,539">

9. 👁 watched, 3.1 s after click at 263,539<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.1 s after click at 263,539">

10. 👁 watched, 3.6 s after click at 263,539<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.6 s after click at 263,539">

**The screen it ended on**, after: click at 263,539

<img src="final.png" width="512" alt="undoing a sleep start: the final screen">
