# WatchLogged · logged ignores taps for its first second

✅ **Holds.** The clock moves 0.85 s per action, so only one tap fits in Logged's first second; I tapped the background and Undo in two separate runs, each as the first action after a new food feed was logged. In both runs Dismiss, the time and Undo were disabled when Logged appeared, and Logged stayed after the tap. After the Undo tap it still reads "Food at 8:33 PM" with "Synced with phone · 8:33 PM", not "Undone", so the feed is kept. Now, past the first second, the screen reader list gives "Food at 8:33 PM · button" and "Undo · button" as enabled. I judged that they can be tapped from this list and did not tap them again.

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

- run 1: a food feed logged on a freshly reset watch, background tapped in Logged's first second
- run 2: a food feed logged at 8:33 PM on a freshly reset watch, Undo tapped in Logged's first second
- the watch clock set to step mode, 0.85 s a step

**Steps** (10)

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

7. after: click at 572,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 572,712">

8. after: click at 695,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 695,712">

9. after: click at 227,271<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 227,271">

10. after: click at 227,484<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 227,484">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="logged ignores taps for its first second: the final screen">
