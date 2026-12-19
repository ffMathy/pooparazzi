# HomeLamp · the Lamp just after a feed

❌ **Does not hold.** The app's only window (untitled, full screen at 0,0, 1024 × 768) stayed entirely black. I waited about 10 seconds and clicked its centre, and it never drew. Home and the Lamp never appeared, so I couldn't log a feed or check the Lamp.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Lamp just after a feed
Given a feed logged now with Just the time
Then the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) and the feed's time
And it is spoken "Last feed, just now, at" the feed's time
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 512,384

<img src="final.png" width="512" alt="the Lamp just after a feed: the final screen">
