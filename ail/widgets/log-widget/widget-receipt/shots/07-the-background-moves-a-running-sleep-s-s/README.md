# WidgetReceipt · the background moves a running sleep's start

✅ **Holds.** Tapping the widget's background, after its receipt had gone, opened the app on "Edit sleep" (Today · Sun 27 Dec). Fell asleep reads 9:56 PM, the start the widget's status row had given, Woke up reads "Still asleep", and no receipt is shown.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the background moves a running sleep's start
Given a sleep started on the widget, its receipt gone after ten seconds
When the parent taps the widget outside its buttons
Then the app opens on "Edit sleep", with Fell asleep at the sleep's start and Woke up reading "Still asleep", and no receipt
```

**Test data**

- typed “feed 3h”
- a feed logged 3 h before the install (Sun 27 Dec 18:55), baby awake
- a sleep started with the 4×2 widget's Start sleep at 9:56 PM, still running

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 3h” at 600,444<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 3h” at 600,444">

3. after: click at 957,453<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,453">

4. after: type “feed 3h” at 600,444<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “feed 3h” at 600,444">

5. after: click at 356,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 356,712">

6. after: click at 160,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,712">

7. after: click at 252,164<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 252,164">

8. after: let 11 s pass<br>
   <img src="step-08.png" width="512" alt="step 8: after: let 11 s pass">

**The screen it ended on**, after: click at 160,84

<img src="final.png" width="512" alt="the background moves a running sleep's start: the final screen">
