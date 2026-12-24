# WatchLogged · logged ignores taps for its first second

✅ **Holds.** Tapping the background and then Undo within Logged's first second did nothing: Logged stayed on "Food at 7:03 AM", with Dismiss, the time and Undo all read as disabled, and "Undone" never appeared, so the feed was not taken back. Once the clock was stepped past a second, Logged is still up for the same feed, and "Food at 7:03 AM" and "Undo" are read as buttons that are no longer disabled.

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

- a food feed logged on the watch at 7:03 AM, with the clock at 0.3 s a step
- an earlier 7:03 AM food feed, logged at 0.85 s a step and undone before the retry
- a food feed from 7:02 AM was already there from before

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 227,271<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,271">

4. after: click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,484">

5. after: click at 227,508<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,508">

6. after: click at 840,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 840,712">

7. after: click at 950,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 950,712">

8. after: click at 227,271<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 227,271">

9. after: click at 950,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 950,712">

10. after: click at 227,484<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,484">

11. after: click at 90,270<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 90,270">

**The screen it ended on**, after: click at 950,712

<img src="final.png" width="512" alt="logged ignores taps for its first second: the final screen">
