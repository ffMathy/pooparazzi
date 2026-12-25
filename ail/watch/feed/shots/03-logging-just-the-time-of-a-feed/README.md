# WatchFeed · logging just the time of a feed

✅ **Holds.** After one tap on Just the time, Logged showed "Feed at 9:05 AM", the time of the Feed tap as shown in the Feed type title, with an Undo button below it (watched screen 3). Logged then closed by itself and Main's Feed row reads "just now", spoken "Last feed, just now, at 9:05 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging just the time of a feed
Given Feed type, opened just now
When the parent taps Just the time
Then Logged reads "Feed at" the time of the Feed tap, with Undo
```

**Test data**

- a feed with no type logged on the watch at 9:05 AM through Feed, then Just the time

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,271">

3. after: scroll down at 227,380<br>
   <img src="step-03.png" width="512" alt="step 3: after: scroll down at 227,380">

4. 👁 watched, 0.6 s after click at 227,487<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 227,487">

5. 👁 watched, 1.1 s after click at 227,487<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 227,487">

6. 👁 watched, 1.6 s after click at 227,487<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 227,487">

7. 👁 watched, 2.1 s after click at 227,487<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 227,487">

8. 👁 watched, 2.6 s after click at 227,487<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.6 s after click at 227,487">

9. 👁 watched, 3.1 s after click at 227,487<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.1 s after click at 227,487">

**The screen it ended on**, after: click at 227,487

<img src="final.png" width="512" alt="logging just the time of a feed: the final screen">
