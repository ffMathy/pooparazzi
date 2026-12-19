# StartSleep · undoing a sleep start

✅ **Holds.** After tapping Undo the receipt closed. From 0.7 s to 2.2 s after the tap, a card with the undo icon and "Undone" showed where Today goes, and TalkBack read "Undone". The sleep button read "Start sleep" again. By 2.7 s the notice was gone and the Today row (0 feeds, 0 pee, 0 poop, &lt;1m sleep) was back. That is about two seconds after it appeared, and the screen now still shows Today and "Start sleep".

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

- a sleep started from Home on a fresh US install, then undone from its receipt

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

6. 👁 watched, 0.7 s after click at 263,539<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.7 s after click at 263,539">

7. 👁 watched, 1.2 s after click at 263,539<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.2 s after click at 263,539">

8. 👁 watched, 1.7 s after click at 263,539<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.7 s after click at 263,539">

9. 👁 watched, 2.2 s after click at 263,539<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.2 s after click at 263,539">

10. 👁 watched, 2.7 s after click at 263,539<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.7 s after click at 263,539">

11. 👁 watched, 3.2 s after click at 263,539<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.2 s after click at 263,539">

12. 👁 watched, 3.6 s after click at 263,539<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.6 s after click at 263,539">

**The screen it ended on**, after: click at 263,539

<img src="final.png" width="512" alt="undoing a sleep start: the final screen">
