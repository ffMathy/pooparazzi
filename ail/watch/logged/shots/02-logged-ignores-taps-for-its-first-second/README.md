# WatchLogged · logged ignores taps for its first second

✅ **Holds.** With the clock stepped, Logged listed Dismiss, the time and Undo as disabled when it appeared. A background tap (first food log) and an Undo tap (second food log) within that first second were both ignored: Logged stayed, still reading "Food at 6:21 PM" with "Synced with phone", not "Undone", so the feed is kept. After the first second the list shows "Food at 6:21 PM · button" and "Undo · button" enabled, and on the first log tapping Undo then did open Undone.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logged ignores taps for its first second
Given a food feed logged on the watch just now
When the parent taps the background and Undo at once
Then Logged stays, Undo and the time can't be tapped, and the feed is kept
And a second after Logged appeared, Undo and the time can be tapped
```

**Test data**

- a food feed logged on the watch at 6:20 PM, background tapped in its first second, then undone after it
- a food feed logged on the watch at 6:21 PM, Undo tapped in its first second and the feed kept

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 695,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 695,712">

4. after: click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,271">

5. after: click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,484">

6. after: click at 60,270<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 60,270">

7. after: click at 240,508<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 240,508">

8. after: click at 825,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 825,712">

9. after: click at 227,271<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,271">

10. after: click at 75,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 75,712">

11. after: click at 227,484<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 227,484">

**The screen it ended on**, after: click at 240,508

<img src="final.png" width="512" alt="logged ignores taps for its first second: the final screen">
