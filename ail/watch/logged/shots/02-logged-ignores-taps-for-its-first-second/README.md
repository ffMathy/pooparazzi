# WatchLogged · logged ignores taps for its first second

✅ **Holds.** In Logged's first second the reader panel marked Dismiss, the time and Undo as disabled. Tapping the background and then Undo did nothing: Logged stayed, still reading "Food at 8:47 PM" with "Synced with phone · 8:47 PM", and no "Undone" appeared, so the feed is kept. Now that the first second has passed, the reader panel lists "Food at 8:47 PM · button" and "Undo · button" without disabled, so both can be tapped.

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

- a food feed logged on the watch at 8:47 PM, with the test clock set to 0.85 s a step

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,271">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: wait 0.3 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 0.3 s">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="logged ignores taps for its first second: the final screen">
