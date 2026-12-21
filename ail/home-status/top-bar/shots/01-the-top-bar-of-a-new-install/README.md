# TopBar · the top bar of a new install

✅ **Holds.** After the new install, Home's top bar reads "Baby" with the History, Statistics and Settings icon buttons on its line, in that order. The TalkBack list reads "History · button", "Statistics · button", "Settings · button", "Baby", then "Syncing with watch… · image" for the watch icon under the name, though no watch was paired.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the top bar of a new install
Given a new install, its first run skipped without a name
Then the top bar reads "Baby" with the buttons History, Statistics and Settings
And the watch icon is spoken "Syncing with watch…", though no watch was ever paired
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 364,712

<img src="final.png" width="512" alt="the top bar of a new install: the final screen">
