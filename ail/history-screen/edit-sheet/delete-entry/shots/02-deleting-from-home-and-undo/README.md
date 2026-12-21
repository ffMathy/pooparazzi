# DeleteEntry · deleting from Home, and Undo

✅ **Holds.** After Delete, the receipt read "Feed deleted" with Undo and Done, with no nudges and no Edit, and the Lamp read "No feeds yet". I tapped Undo once. The notice "Undone" then showed (watched screens 1–5, gone by about 2.6 s). The Lamp counts from the feed again: "Last fed 15m", then 16m, at 3:16 PM. The screen reader also reads "Last feed, 15 minutes ago, at 3:16 PM". The "Couldn't save" line comes from the phone having no Play services, which the harness explains; it is not part of this scenario.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: deleting from Home, and Undo
Given a feed logged 15 minutes ago with Just the time, its edit sheet open from the Lamp
When the parent taps Delete
Then the receipt reads "Feed deleted" with Undo and Done, with no nudges and no Edit, and the Lamp reads "No feeds yet"
And tapping Undo shows the notice "Undone" and the Lamp counts from the feed again
```

**Test data**

- typed “feed 15m”
- a fresh US install with one feed (just the time) logged 15 minutes before, at 3:16 PM

**Steps** (18)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m” at 640,519">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “feed 15m” at 640,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 15m” at 640,527">

5. after: click at 364,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 364,712">

6. after: click at 162,175<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 162,175">

7. 👁 watched, 0.7 s after click at 263,59<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.7 s after click at 263,59">

8. 👁 watched, 1.2 s after click at 263,59<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.2 s after click at 263,59">

9. 👁 watched, 1.7 s after click at 263,59<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.7 s after click at 263,59">

10. 👁 watched, 2.2 s after click at 263,59<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.2 s after click at 263,59">

11. after: click at 263,59<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 263,59">

12. 👁 watched, 0.6 s after click at 263,589<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 0.6 s after click at 263,589">

13. 👁 watched, 1 s after click at 263,589<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1 s after click at 263,589">

14. 👁 watched, 1.4 s after click at 263,589<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.4 s after click at 263,589">

15. 👁 watched, 1.8 s after click at 263,589<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.8 s after click at 263,589">

16. 👁 watched, 2.2 s after click at 263,589<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.2 s after click at 263,589">

17. 👁 watched, 2.6 s after click at 263,589<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.6 s after click at 263,589">

18. 👁 watched, 3 s after click at 263,589<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 3 s after click at 263,589">

**The screen it ended on**, after: click at 263,589

<img src="final.png" width="512" alt="deleting from Home, and Undo: the final screen">
