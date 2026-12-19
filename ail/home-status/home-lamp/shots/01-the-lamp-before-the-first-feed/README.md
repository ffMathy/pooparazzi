# HomeLamp · the Lamp before the first feed

❌ **Does not hold.** The app's only window (untitled, 0,0, 1024 × 768) stayed entirely black after about 10 s of waiting and a click at its centre. Nothing of Home renders: no top bar, no Lamp, no "Last fed", "–" or "No feeds yet". The app has not opened its UI, so the Lamp before the first feed can't be seen or tapped.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Lamp before the first feed
Given a new install
Then the Lamp reads "Last fed" over "–" and "No feeds yet", spoken "Last fed, No feeds yet"
And tapping it opens nothing
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 512,384

<img src="final.png" width="512" alt="the Lamp before the first feed: the final screen">
