# WidgetReceipt · the receipt goes after ten seconds

✅ **Holds.** After starting a sleep on the 4×2 widget (its row read "Sleep started at 9:53 PM" with Undo) and letting ten seconds pass, the status row above the buttons is empty, with no receipt or Undo on screen or in the screen reader list, and the sleep button still reads "Woke up" ("Woke up, end sleep, Asleep 1m").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the receipt goes after ten seconds
Given a sleep just started on the widget
When ten seconds pass
Then the status row is empty, and the sleep button still reads "Woke up"
```

**Test data**

- a feed logged 1 hour before the start (Sun 27 Dec 20:53)
- a sleep started at 9:53 PM with the 4×2 widget's Start sleep

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 357,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 357,712">

3. after: click at 160,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,712">

4. after: click at 680,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 680,712">

5. after: click at 784,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 784,712">

**The screen it ended on**, after: let 10 s pass

<img src="final.png" width="512" alt="the receipt goes after ten seconds: the final screen">
