# TopBar · the top bar of a new install

✅ **Holds.** Home's top bar shows the name "Baby" with three icon buttons at the end of its line. The TalkBack list reads, top to bottom, "History · button", "Statistics · button", "Settings · button", "Baby", then "Syncing with watch… · image", which is the watch icon under the name. No watch was paired on this new install, which was set up with New: US and its first run skipped without a name.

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

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,527<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,527">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

**The screen it ended on**, after: click at 288,22

<img src="final.png" width="512" alt="the top bar of a new install: the final screen">
