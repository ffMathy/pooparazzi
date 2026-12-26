# WatchOngoing · no ongoing activity while awake with nothing predicted

✅ **Holds.** On a freshly installed watch with nothing logged, the watch face shows only the time (6:51 AM), the four complications ("--" for Last diaper, Since last feed and Asleep or awake, and "No sleep yet") and the Pooparazzi launcher button. There is no Ongoing Activity on the face, and the screen reader list has no entry for one.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: no ongoing activity while awake with nothing predicted
Given a new install, with nothing logged
When the parent looks at the watch face
Then there is no Ongoing Activity
```

**Test data**

- a new watch install (New watch), with no feeds, diapers or sleeps logged

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

**The screen it ended on**, after: click at 226,712

<img src="final.png" width="512" alt="no ongoing activity while awake with nothing predicted: the final screen">
