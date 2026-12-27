# WidgetReceipt · a second tap within two seconds changes nothing

✅ **Holds.** After Start sleep on the 4×2 widget ("Sleep started at 9:52 PM"), one tap on Woke up within two seconds made the status row read "Already asleep since 9:52 PM", with the button still "Woke up" and &lt;1m. About two seconds later on the stepped clock, the row reads "Sleep started at 9:52 PM" with Undo again, and the button still reads "Woke up" &lt;1m, so the sleep keeps running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap within two seconds changes nothing
Given a sleep just started on the widget
When the parent taps its Woke up within two seconds
Then the status row reads "Already asleep since" the sleep's start, and the sleep keeps running
And two seconds later the status row reads "Sleep started at" that time again
```

**Test data**

- typed “feed 1h”
- a feed logged 1 hour before the install (feed 1h, at 20:51)
- a sleep started on the 4×2 widget at 9:52 PM, still running

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. after: click at 784,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 784,712">

4. after: let 2 s pass<br>
   <img src="step-04.png" width="512" alt="step 4: after: let 2 s pass">

5. after: type “feed 1h” at 630,444<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “feed 1h” at 630,444">

6. after: click at 356,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 356,712">

7. after: click at 160,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,712">

8. after: click at 680,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 680,712">

9. after: click at 784,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 784,712">

10. after: click at 784,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 784,712">

**The screen it ended on**, after: click at 784,712

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
