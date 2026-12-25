# Watch · a fresh watch has nothing logged

✅ **Holds.** After a fresh install of the watch ("New watch"), the app opened on Main: the Feed row reads "No feeds yet", the Diaper row reads "No diapers yet", the sleep edge button reads only "Start sleep" with no time under it, and the title line between the system time and the Feed row is empty.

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

- a fresh install of the watch app, made with New watch, with nothing logged

**Steps** (2)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 912,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 912,712">

**The screen it ended on**, after: click at 572,712

<img src="final.png" width="512" alt="a fresh watch has nothing logged: the final screen">
