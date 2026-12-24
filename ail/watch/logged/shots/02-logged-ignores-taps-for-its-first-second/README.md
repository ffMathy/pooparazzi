# WatchLogged · logged ignores taps for its first second

✅ **Holds.** Within Logged's first second, Dismiss, the time and Undo were all listed as "button, disabled". An Undo tap then was ignored: Logged stayed on "Food at 3:27 AM" and never turned to Undone. The background tap was ignored the same way in an earlier run; the two taps were checked in separate runs because the stepped clock moves 0.85 s per action. The feed is kept: Logged still reads "Food at 3:27 AM" and its sync icon is spoken "Synced with phone · 3:27 AM". After the first second, the reader lists "Food at 3:27 AM · button" and "Undo · button" without "disabled", so both can be tapped.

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

- a food feed logged on a new watch at 3:26 AM, for the background tap in the first second (later undone, then reset with New watch)
- a food feed logged on a new watch at 3:27 AM, for the Undo tap in the first second
- the app's clock set to 0.85 s a step

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 571,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 571,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: wait 1 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1 s">

5. after: wait 0.3 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 0.3 s">

6. after: click at 227,510<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 227,510">

7. after: click at 571,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 571,712">

8. after: click at 840,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 840,712">

9. after: wait 1 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 1 s">

10. after: wait 0.3 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 0.3 s">

**The screen it ended on**, after: wait 0.3 s

<img src="final.png" width="512" alt="logged ignores taps for its first second: the final screen">
