# DeleteEntry · deleting from Home, and Undo

✅ **Holds.** After Delete, the receipt read "Feed deleted" with Undo and Done, with no nudges and no Edit, and the Lamp read "No feeds yet". After tapping Undo, the notice "Undone" showed for about two seconds and the Lamp again read "Last fed 15m, 11:53 PM", counting from the restored feed.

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
- a feed logged 15 minutes ago (11:53 PM) with just the time, on a freshly installed US phone

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 15m” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 15m” at 630,490">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “feed 15m”<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 15m”">

5. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.2 s after click at 359,712">

6. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 359,712">

7. 👁 watched, click at 160,183<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,183">

8. 👁 watched, 1.1 s after click at 160,183<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 160,183">

9. 👁 watched, click at 263,59<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 263,59">

10. 👁 watched, 1.1 s after click at 263,59<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 263,59">

11. 👁 watched, 2.1 s after click at 263,59<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 263,59">

12. 👁 watched, click at 264,589<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 264,589">

13. 👁 watched, 0.5 s after click at 264,589<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.5 s after click at 264,589">

14. 👁 watched, 0.9 s after click at 264,589<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.9 s after click at 264,589">

15. 👁 watched, 1.3 s after click at 264,589<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.3 s after click at 264,589">

16. 👁 watched, 1.7 s after click at 264,589<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.7 s after click at 264,589">

17. 👁 watched, 2.1 s after click at 264,589<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.1 s after click at 264,589">

18. 👁 watched, 2.5 s after click at 264,589<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.5 s after click at 264,589">

19. 👁 watched, 2.9 s after click at 264,589<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 2.9 s after click at 264,589">

20. 👁 watched, 3.3 s after click at 264,589<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.3 s after click at 264,589">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="deleting from Home, and Undo: the final screen">
