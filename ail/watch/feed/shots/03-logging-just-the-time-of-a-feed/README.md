# WatchFeed · logging just the time of a feed

✅ **Holds.** After tapping Just the time once, Logged read "Feed at 1:35 AM", the time of the Feed tap shown in Feed type's title, with an Undo button below it (the screen reader list also reads "Feed at 1:35 AM · button" and "Undo · button"). Logged then closed by itself back to Main.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging just the time of a feed
Given Feed type, opened just now
When the parent taps Just the time
Then Logged reads "Feed at" the time of the Feed tap, with Undo
```

**Test data**

- a feed with no type logged on the watch at 1:35 AM through Feed, Just the time

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 0.6 s after click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 0.6 s after click at 227,271">

3. 👁 watched, scroll down at 227,400<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, scroll down at 227,400">

4. after: click at 227,271<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,271">

5. 👁 watched, 0.6 s after click at 212,487<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 212,487">

6. 👁 watched, 1.1 s after click at 212,487<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 212,487">

7. 👁 watched, 1.6 s after click at 212,487<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 212,487">

8. 👁 watched, 2.1 s after click at 212,487<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.1 s after click at 212,487">

9. 👁 watched, 2.6 s after click at 212,487<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.6 s after click at 212,487">

10. 👁 watched, 3.1 s after click at 212,487<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 212,487">

**The screen it ended on**, after: click at 212,487

<img src="final.png" width="512" alt="logging just the time of a feed: the final screen">
