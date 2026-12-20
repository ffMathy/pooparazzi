# Account · a build without a backup

✅ **Holds.** On the fresh install with no backup set up, Your baby came first, with no Welcome or sign-in, and its hint read "Names and birth dates stay on this phone and your watch." After skipping the first run, Settings › Account reads "Backup isn't set up in this build. Everything is saved on this phone.", and tapping it opened nothing. The screen reader's list of every Settings line, scrolled to the end, has no Family section; the last lines are the About links.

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

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 1.6 s after click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 1.6 s after click at 363,712">

3. 👁 watched, 3.1 s after click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 363,712">

4. 👁 watched, 4.6 s after click at 363,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.6 s after click at 363,712">

5. 👁 watched, 6.1 s after click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 363,712">

6. 👁 watched, 7.6 s after click at 363,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 7.6 s after click at 363,712">

7. 👁 watched, click at 160,429<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,429">

8. after: click at 363,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 363,712">

9. after: click at 288,22<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 288,22">

10. after: click at 289,26<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 289,26">

11. after: scroll down at 640,300<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll down at 640,300">

**The screen it ended on**, after: scroll down at 640,300

<img src="final.png" width="512" alt="a build without a backup: the final screen">
