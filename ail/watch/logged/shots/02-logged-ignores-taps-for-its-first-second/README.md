# WatchLogged · logged ignores taps for its first second

✅ **Holds.** Right after logging, Logged read "Food at 8:12 PM" with Dismiss, the time and Undo all spoken as "button, disabled". Tapping Undo and then the background at once changed nothing: Logged still reads "Food at 8:12 PM", with no "Undone" and no return to Main, so the feed is kept. With the first second now past, the screen reader lists "Food at 8:12 PM · button" and "Undo · button" without "disabled", so both can be tapped. In an earlier attempt, an Undo tap that landed one clock step later (0.85 s a step) did take the log back, which fits Undo going live after the first second.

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

- a watch reset with New watch, its clock set to 0.85 s a step
- a food feed logged on the watch at 8:12 PM
- an earlier food feed logged at 8:11 PM in a first attempt, undone and then cleared with New watch

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 841,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 841,712">

4. after: click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,271">

5. after: wait 0.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 0.5 s">

6. after: click at 240,508<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 240,508">

7. after: click at 572,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 572,712">

8. after: click at 841,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 841,712">

9. after: wait 0.3 s<br>
   <img src="step-09.png" width="512" alt="step 9: after: wait 0.3 s">

10. after: wait 0.3 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 0.3 s">

**The screen it ended on**, after: click at 90,270

<img src="final.png" width="512" alt="logged ignores taps for its first second: the final screen">
