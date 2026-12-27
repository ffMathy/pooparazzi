# WatchSide · the side screen

✅ **Holds.** After tapping Breast, Side showed "Which side?" over "Breast · 12:25 AM", the time of the Feed tap, and the screen reader reads "Breast, 12:25 AM". Left and Right are unticked ("not checked"), with Save below. At rest the order line was not visible behind Save; after scrolling the list, "No side" shows under Right.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the side screen
Given Feed type, opened just now
When the parent taps Breast
Then Side reads "Which side?" over the time of the Feed tap, spoken "Breast," and that time
And Left and Right are unticked, with Save; the order line under them reads "No side", behind Save until the list is scrolled
```

**Test data**

- a feed started at 12:25 AM by tapping Feed on the watch's Main, then Breast on Feed type (not saved)

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 227,271<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 227,271">

3. after: click at 227,264<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,264">

**The screen it ended on**, after: scroll down at 227,330

<img src="final.png" width="512" alt="the side screen: the final screen">
