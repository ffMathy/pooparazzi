# StartSleep · undoing a sleep start

✅ **Holds.** After tapping Undo the receipt closed and, in place of Today, a card read "Undone" with the undo icon (watched screens 1–3, 0.6–1.6 s). The sleep button read "Start sleep" again. By 2.1 s (watched screen 4) the notice was gone and the Today row (0 feeds, 0 pee, 0 poop, &lt;1m sleep) was back, and it is still gone now. The screen reader list also has an item "Couldn't save · Tap to retry" that doesn't appear on screen; this scenario says nothing about it.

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

- nothing typed or made beyond what the steps below show

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,641<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,641">

3. after: click at 233,647<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 233,647">

4. after: click at 159,641<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,641">

5. 👁 watched, 0.6 s after click at 263,539<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 263,539">

6. 👁 watched, 1.1 s after click at 263,539<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 263,539">

7. 👁 watched, 1.6 s after click at 263,539<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 263,539">

8. 👁 watched, 2.1 s after click at 263,539<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 263,539">

9. 👁 watched, 2.6 s after click at 263,539<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.6 s after click at 263,539">

10. 👁 watched, 3.1 s after click at 263,539<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 263,539">

**The screen it ended on**, after: click at 263,539

<img src="final.png" width="512" alt="undoing a sleep start: the final screen">
