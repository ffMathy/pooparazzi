# WatchFeed · logging just the time of a feed

✅ **Holds.** Feed type's title read "Feed · 5:53 AM" (the time of the Feed tap). After one tap on Just the time, Logged read "Feed at 5:53 AM" with an Undo button below it, as the watched screens show. It then closed by itself to Main, whose Feed row is spoken "Feed. Last feed, just now, at 5:53 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging just the time of a feed
Given Feed type, opened just now
When the parent taps Just the time
Then Logged reads "Feed at" the time of the Feed tap, with Undo
```

**Test data**

- a feed with no type logged on the watch at 5:53 AM through Feed, then Just the time

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,271">

3. after: scroll down at 227,376<br>
   <img src="step-03.png" width="512" alt="step 3: after: scroll down at 227,376">

4. 👁 watched, 0.6 s after click at 227,420<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 227,420">

5. 👁 watched, 1.1 s after click at 227,420<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 227,420">

6. 👁 watched, 1.6 s after click at 227,420<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 227,420">

7. 👁 watched, 2.1 s after click at 227,420<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 227,420">

8. 👁 watched, 2.6 s after click at 227,420<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 2.6 s after click at 227,420">

9. 👁 watched, 3.1 s after click at 227,420<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 3.1 s after click at 227,420">

**The screen it ended on**, after: click at 227,420

<img src="final.png" width="512" alt="logging just the time of a feed: the final screen">
