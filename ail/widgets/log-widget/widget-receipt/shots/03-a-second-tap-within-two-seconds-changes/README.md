# WidgetReceipt · a second tap within two seconds changes nothing

✅ **Holds.** After Start sleep, one tap on Woke up within the two-second guard made the status row read "Already asleep since 2:05 AM", the sleep's start, while the button stayed "Woke up" with &lt;1m, so the sleep kept running. After two 0.85 s clock steps the row reads "Sleep started at 2:05 AM" with Undo again, and the button still reads "Woke up" &lt;1m.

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

- a sleep started at 2:05 AM with the 4×2 widget's Start sleep, still running

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1 s">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
