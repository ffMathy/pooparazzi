# WatchComplications · complications before anything is logged

✅ **Holds.** On a newly installed watch with nothing logged, the face shows all four complications: "Since last feed" reads "--" (spoken "No feeds yet"), "Last diaper" reads "--" (spoken "No diapers yet"), "Asleep or awake" reads "--" (spoken "No sleep yet"), and "Sleep and last feed" reads "No sleep yet".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: complications before anything is logged
Given a new install, with nothing logged
When the parent looks at a face with all four complications
Then "Since last feed" reads "--", spoken "No feeds yet"; "Last diaper" reads "--", spoken "No diapers yet"
And "Asleep or awake" reads "--", spoken "No sleep yet"; "Sleep and last feed" reads "No sleep yet"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 572,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 572,712">

**The screen it ended on**, after: click at 226,712

<img src="final.png" width="512" alt="complications before anything is logged: the final screen">
