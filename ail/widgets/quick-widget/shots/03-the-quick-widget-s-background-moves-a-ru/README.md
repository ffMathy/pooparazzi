# QuickWidget · the quick widget's background moves a running sleep's start

✅ **Holds.** After one tap on the 3×1 widget's background, outside its buttons, the app opened on the sheet titled "Edit sleep". Fell asleep shows Today 9:46 PM, the start of the running sleep (logged Sun 27 Dec 21:46, with the time now 22:01), and Woke up reads "Still asleep", with Duration 15m.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the quick widget's background moves a running sleep's start
Given a sleep that started 15 minutes ago, and a 3×1 widget at 260 × 100
When the parent taps the widget outside its buttons
Then the app opens on "Edit sleep", with Fell asleep at the sleep's start and Woke up reading "Still asleep"
```

**Test data**

- typed “feed 3h; sleep 15m to now”
- a feed logged 3 hours ago (Sun 27 Dec 19:01)
- a running sleep that started 15 minutes ago (Sun 27 Dec 21:46, now 22:01)

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 3h; sleep 15m to now” at 620,444<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 3h; sleep 15m to now” at 620,444">

3. after: click at 957,453<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,453">

4. after: type “feed 3h; sleep 15m to now” at 620,444<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 3h; sleep 15m to now” at 620,444">

5. after: click at 357,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 357,712">

6. after: click at 160,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,712">

**The screen it ended on**, after: click at 159,339

<img src="final.png" width="512" alt="the quick widget's background moves a running sleep's start: the final screen">
