# WatchLogged · logged ignores taps for its first second

✅ **Holds.** Within the first second the screen reader list showed Dismiss, the time and Undo as disabled. Tapping the background and then Undo changed nothing: Logged still reads "Food at 11:14 AM" with its check, not "Undone" or Main, so the feed is kept. Now that the first second has passed, "Food at 11:14 AM" and "Undo" are listed as buttons, no longer disabled, so they can be tapped.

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

- a new watch with one food feed logged at 11:14 AM, with the clock set to 0.85 s a step

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,271">

5. after: wait 0.3 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 0.3 s">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="logged ignores taps for its first second: the final screen">
