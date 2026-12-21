# TopBar · the top bar opens History, Statistics and Settings

✅ **Holds.** History opened the "History" screen and Back returned to Home. Statistics opened the "Statistics" screen and Back returned to Home. Tapping Settings now shows the screen titled "Settings" (Account, Baby, Appearance, Language). The scenario's actions end with tapping Settings, so back from Settings wasn't part of it.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the top bar opens History, Statistics and Settings
Given a new install
When the parent taps History, goes back, taps Statistics, goes back and taps Settings
Then each opens its screen ("History", "Statistics", "Settings"), and back returns to Home
```

**Test data**

- a new US install with its first run skipped without a name

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 204,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 204,26">

6. after: click at 26,26<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 26,26">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. after: click at 246,26<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 246,26">

9. after: click at 26,26<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 26,26">

10. after: click at 288,26<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 288,26">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="the top bar opens History, Statistics and Settings: the final screen">
