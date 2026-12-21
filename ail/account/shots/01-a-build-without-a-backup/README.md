# Account · a build without a backup

❌ **Does not hold.** After "New: US" (a fresh install) and about 34 s of waiting, the app never appeared. The screen-reader list only reads "(a fresh install: the app starts again)", and the phone close-up stays black. Neither Your baby, its hint, nor Settings › Account is ever shown, so the scenario's Then lines can't be checked: the app did not open.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a build without a backup
Given a new install of a build without a Firebase configuration
When the app opens
Then no Welcome and no sign-in is offered: Your baby comes first
And Your baby's hint reads "Names and birth dates stay on this phone and your watch."
When the parent skips the first run and opens Settings
Then Account reads "Backup isn't set up in this build. Everything is saved on this phone." and can't be tapped
And there is no Family section
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: wait 10 s

<img src="final.png" width="512" alt="a build without a backup: the final screen">
