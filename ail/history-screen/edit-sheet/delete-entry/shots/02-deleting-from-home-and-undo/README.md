# DeleteEntry · deleting from Home, and Undo

✅ **Holds.** After Delete, the receipt read "Feed deleted" with Undo and Done, with no nudges and no Edit, and the Lamp read "No feeds yet". After tapping Undo, the notice "Undone" showed for about two seconds (watched screens 1–4, TalkBack lists "Undone"). The Lamp again reads "Last fed 16 m, 5:04 PM", counting from the restored feed.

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

- a feed logged at 5:04 PM (15 minutes before) with Just the time, on a fresh US install

**Steps** (23)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 382,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 382,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 85,552<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,552">

6. after: click at 52,467<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 52,467">

7. after: click at 52,387<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 52,387">

8. after: click at 264,338<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 264,338">

9. after: click at 85,552<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 85,552">

10. after: click at 52,371<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 52,371">

11. after: click at 159,641<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,641">

12. after: click at 160,130<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 160,130">

13. 👁 watched, 0.6 s after click at 263,59<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 263,59">

14. 👁 watched, 1.1 s after click at 263,59<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 263,59">

15. 👁 watched, 1.6 s after click at 263,59<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 263,59">

16. 👁 watched, 2.1 s after click at 263,59<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.1 s after click at 263,59">

17. 👁 watched, click at 263,589<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, click at 263,589">

18. 👁 watched, 0.6 s after click at 263,589<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 0.6 s after click at 263,589">

19. 👁 watched, 1.1 s after click at 263,589<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 1.1 s after click at 263,589">

20. 👁 watched, 1.6 s after click at 263,589<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 1.6 s after click at 263,589">

21. 👁 watched, 2.1 s after click at 263,589<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 2.1 s after click at 263,589">

22. 👁 watched, 2.6 s after click at 263,589<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 2.6 s after click at 263,589">

23. 👁 watched, 3.1 s after click at 263,589<br>
   <img src="step-23.png" width="512" alt="step 23: 👁 watched, 3.1 s after click at 263,589">

**The screen it ended on**, after: click at 263,59

<img src="final.png" width="512" alt="deleting from Home, and Undo: the final screen">
