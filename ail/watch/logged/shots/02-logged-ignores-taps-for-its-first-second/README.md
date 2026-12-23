# WatchLogged · logged ignores taps for its first second

✅ **Holds.** In Logged's first second, Dismiss, the time and Undo were all read as "button, disabled", and tapping Undo left Logged in place (no "Undone"). In a separate run, tapping the background first also left Logged in place; the Undo tap that followed it gave "Undone", which I put down to the stepped clock advancing about 0.85 s per tap, so that it landed after the first second. Now, one clock step later, Logged still reads "Food at 2:44 PM" with "Synced with phone · 2:44 PM", so the feed is kept, and the time and Undo are read as plain buttons, no longer disabled. I did not tap them again after they became enabled in this run.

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

- a new watch with its clock stepped at 0.85 s a step
- a food feed logged on the watch at 2:44 PM
- an earlier food feed from a first run, undone and then cleared with New watch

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

6. after: click at 90,270<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 90,270">

7. after: click at 227,508<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 227,508">

8. after: click at 572,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 572,712">

9. after: click at 695,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 695,712">

10. after: wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1 s">

11. after: wait 1 s<br>
   <img src="step-11.png" width="512" alt="step 11: after: wait 1 s">

**The screen it ended on**, after: click at 826,712

<img src="final.png" width="512" alt="logged ignores taps for its first second: the final screen">
