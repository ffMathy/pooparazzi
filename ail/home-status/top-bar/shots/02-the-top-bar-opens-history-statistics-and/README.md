# TopBar · the top bar opens History, Statistics and Settings

✅ **Holds.** On a new install, tapping History opened the screen titled "History", tapping Statistics opened "Statistics", and tapping Settings opened "Settings". Back returned to Home each time, and the screen now shows Home with "Baby", the three top bar buttons, Feed, Diaper and Start sleep.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the top bar opens History, Statistics and Settings
Given a new install
When the parent taps History, goes back, taps Statistics, goes back and taps Settings
Then each opens its screen ("History", "Statistics", "Settings"), and back returns to Home
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 204,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 204,27">

3. after: click at 26,27<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 26,27">

4. after: click at 247,27<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 247,27">

5. after: click at 26,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 26,27">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. after: click at 290,27<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 290,27">

**The screen it ended on**, after: click at 26,27

<img src="final.png" width="512" alt="the top bar opens History, Statistics and Settings: the final screen">
