# WatchOngoing · no ongoing activity while awake with nothing predicted

✅ **Holds.** On a newly installed watch with nothing logged, the watch face shows only the time (8:33 AM), four empty complications ("--" for Last diaper, Since last feed and Asleep or awake; "No sleep yet" for Sleep and last feed) and the Pooparazzi launcher. No Ongoing Activity appears on the face, and the screen reader list has no entry for one.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: no ongoing activity while awake with nothing predicted
Given a new install, with nothing logged
When the parent looks at the watch face
Then there is no Ongoing Activity
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

**The screen it ended on**, after: click at 225,712

<img src="final.png" width="512" alt="no ongoing activity while awake with nothing predicted: the final screen">
