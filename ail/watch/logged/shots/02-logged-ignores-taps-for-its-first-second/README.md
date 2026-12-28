# WatchLogged · logged ignores taps for its first second

✅ **Holds.** Right after Logged appeared, the background and then Undo were tapped at 0.3 s a step. Dismiss, the time and Undo were listed as disabled, and neither tap did anything. Logged still reads "Food at 7:00 PM" with "Synced with phone · 7:00 PM" and no "Undone", so the feed is kept. With the first second over, the screen reader list shows "Food at 7:00 PM · button" and "Undo · button" without disabled, so both can be tapped.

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

- a food feed logged on the watch at 7:00 PM, with the clock at 0.3 s a step

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 841,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 841,712">

4. after: click at 841,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 841,712">

5. after: click at 227,271<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,271">

6. after: click at 950,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 950,712">

7. after: click at 950,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 950,712">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="logged ignores taps for its first second: the final screen">
