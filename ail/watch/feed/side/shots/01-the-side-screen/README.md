# WatchSide · the side screen

✅ **Holds.** After one tap on Breast from Feed type ("Feed · 6:03 PM"), Side showed "Which side?" over "Breast · 6:03 PM", the time of the Feed tap, and the screen reader panel reads "Breast, 6:03 PM". Left and Right are both unticked ("not checked · checkbox") and Save is shown. At rest "No side" was hidden behind Save; once the list was scrolled, it shows under Right.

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

- a feed started from the watch's Main at 6:03 PM, taken as far as Side with Breast chosen, not saved

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 912,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 912,712">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: click at 227,264<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 227,264">

**The screen it ended on**, after: scroll down at 227,330

<img src="final.png" width="512" alt="the side screen: the final screen">
