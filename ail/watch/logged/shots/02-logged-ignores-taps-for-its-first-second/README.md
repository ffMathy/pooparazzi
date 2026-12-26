# WatchLogged · logged ignores taps for its first second

✅ **Holds.** In Logged's first second, Dismiss, "Food at 12:41 AM" and Undo were all read as "button, disabled". Tapping the background and then Undo at once changed nothing: Logged stayed, still reading "Food at 12:41 AM" and "Synced with phone · 12:41 AM", with no "Undone", so the feed is kept. Now that the first second is over, the time and Undo are read as plain "button", no longer disabled, so they can be tapped.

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

- a food feed logged on the watch at 12:41 AM, with the phone in reach

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 0.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 0.5 s">

3. after: wait 0.1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 0.1 s">

**The screen it ended on**, after: click at 227,508

<img src="final.png" width="512" alt="logged ignores taps for its first second: the final screen">
