# HomeLamp · tapping the Lamp opens the last feed

❌ **Does not hold.** The app never drew. The only window, untitled and 1024×768 at 0,0, stayed entirely black after about 10 s of waiting and a hover to prompt a redraw. No Lamp, top bar or any Home content appeared, so no feed could be logged and the Lamp couldn't be tapped.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the Lamp opens the last feed
Given a feed logged 15 minutes ago with Just the time
When the parent taps the Lamp
Then "Edit feed" opens with Time at the feed's time, Delete, Cancel and Save
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: hover over at 512,700

<img src="final.png" width="512" alt="tapping the Lamp opens the last feed: the final screen">
