# TopBar · the top bar of a new install

✅ **Holds.** On Home after a new install with the first run skipped without a name, the top bar reads "Baby" with three icon buttons that the screen reader list names "History · button", "Statistics · button" and "Settings · button". The watch icon under the name is spoken "Synced with watch · 5:56 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the top bar of a new install
Given a new install, its first run skipped without a name, on a phone with its watch
Then the top bar reads "Baby" with the buttons History, Statistics and Settings
And the watch icon is spoken "Synced with watch ·" and a time, once the watch has answered
```

**Test data**

- a new US install with no logs, its first run skipped without a baby name and the welcome tour skipped

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 957,453<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 957,453">

3. after: click at 357,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 357,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

**The screen it ended on**, after: click at 288,23

<img src="final.png" width="512" alt="the top bar of a new install: the final screen">
