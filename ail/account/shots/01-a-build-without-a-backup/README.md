# Account · a build without a backup

✅ **Holds.** After the new install, Your baby came first with no Welcome or sign-in, and its hint read "Names and birth dates stay on this phone and your watch." Settings › Account reads "Backup isn't set up in this build. Everything is saved on this phone." and tapping it left the app on Settings. The Baby section follows Account directly, and the screen-reader list read to its end (About, Source code on GitHub, The maker on LinkedIn) has no Family section.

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

- a new US install, with the first-run tour skipped

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 289,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,27">

6. after: scroll down at 640,150<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 640,150">

7. after: scroll down at 640,150<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll down at 640,150">

**The screen it ended on**, after: scroll down at 640,150

<img src="final.png" width="512" alt="a build without a backup: the final screen">
