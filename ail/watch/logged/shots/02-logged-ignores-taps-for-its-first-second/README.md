# WatchLogged · logged ignores taps for its first second

✅ **Holds.** Tapping the background (first run) and Undo (second run) within the first second did nothing: Logged stayed on "Food at 4:55 PM" and never turned to Undone, while Dismiss, the time and Undo were all read as "button, disabled". After the first run Main's Feed row read "just now", so the feed was kept. About a second after Logged appeared, the screen reader list shows "Food at 4:55 PM · button" and "Undo · button", no longer disabled, with Logged still up.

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

- the watch reset with New watch, its clock set to 0.85 s a step
- a food feed logged on the watch at 4:55 PM, background tapped at once
- a second food feed logged on the watch at 4:55 PM, Undo tapped at once

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,271">

5. after: click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,484">

6. after: click at 100,270<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 100,270">

7. after: wait 0.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 0.5 s">

8. after: wait 0.5 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 0.5 s">

9. after: wait 0.2 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 0.2 s">

**The screen it ended on**, after: wait 0.3 s

<img src="final.png" width="512" alt="logged ignores taps for its first second: the final screen">
