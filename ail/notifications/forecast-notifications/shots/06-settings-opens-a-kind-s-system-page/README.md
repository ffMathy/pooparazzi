# ForecastNotifications · Settings opens a kind's system page

✅ **Holds.** After tapping Next feed under What comes next in Settings, the system's notification settings opened on the app's channel: the page is headed "Pooparazzi" / "Next feed", with "When the next feed is expected, from the past week", a "Show notifications" switch (currently Off, a state this scenario doesn't mention) and "All Pooparazzi notifications".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: Settings opens a kind's system page
Given notifications allowed, on Settings
When the parent taps Next feed under What comes next
Then the system's notification settings open on the app's "Next feed"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 158,283

<img src="final.png" width="512" alt="Settings opens a kind's system page: the final screen">
