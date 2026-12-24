# Watch · a fresh watch has nothing logged

✅ **Holds.** After a fresh install (New watch), Main shows the Feed row "No feeds yet", the Diaper row "No diapers yet", and the sleep edge button "Start sleep" with no time under it. The title line between the system time (4:46) and the Feed row is empty.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a fresh watch has nothing logged
Given a new install of the watch app, with nothing logged
When the parent opens the app
Then Main shows the Feed row reading "No feeds yet" and the Diaper row reading "No diapers yet"
And the sleep edge button reads "Start sleep", with no time under it
And the title line says nothing
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 912,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 912,712">

3. after: click at 572,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 572,712">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="a fresh watch has nothing logged: the final screen">
