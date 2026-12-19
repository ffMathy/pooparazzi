# HomeStatus · a new install has nothing to show yet

❌ **Does not hold.** The app's only window (untitled, full screen at 0,0, 1024 × 768) stayed entirely black for about 12 s of waiting and a hover. No top bar, Lamp, Today or Feed/Diaper/Start sleep buttons ever drew, so no Then line could be checked. The app opened a window but never rendered Home.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new install has nothing to show yet
Given a new install, its first run skipped
Then the top bar reads "Baby" with History, Statistics and Settings
And the Lamp reads "Last fed" over "–" and "No feeds yet"
And there are no since-rows
And Today reads 0 feeds, 0 pee, 0 poop and "<1m" sleep
And Feed, Diaper and Start sleep have no forecast line
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: wait 5 s

<img src="final.png" width="512" alt="a new install has nothing to show yet: the final screen">
