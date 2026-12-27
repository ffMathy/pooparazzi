# WidgetReceipt · Woke up on the widget

✅ **Holds.** After one tap on Woke up, the 4×2 widget's status row reads "Woke up at 10:09 PM", matching the phone's clock (10:09 PM), with Undo at its end; the screen reader list reads "Undo woke up · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Woke up on the widget
Given a 4×2 widget, and a sleep started 15 minutes ago on Home
When the parent taps the widget's Woke up
Then its status row reads "Woke up at" the time now, with Undo, spoken "Undo woke up"
```

**Test data**

- a fresh US install with a feed logged 1 hour ago
- a sleep started on Home at 9:53 PM, about 15 minutes before the widget's Woke up was tapped

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 357,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 357,712">

3. after: click at 160,641<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,641">

4. after: click at 159,378<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,378">

5. after: let 15 min pass<br>
   <img src="step-05.png" width="512" alt="step 5: after: let 15 min pass">

6. after: click at 160,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,712">

**The screen it ended on**, after: click at 252,164

<img src="final.png" width="512" alt="Woke up on the widget: the final screen">
