# Account · a build without a backup

✅ **Holds.** On a new install without a backup, Your baby came first with no Welcome or sign-in, and its hint read "Names and birth dates stay on this phone and your watch." After skipping the first run, Settings › Account reads "Backup isn't set up in this build. Everything is saved on this phone."; it is not announced as a button and tapping it did nothing. Scrolling Settings to the end showed only Account, Baby, Appearance, Language, Watch, Notifications and About: no Family section.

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

- a new install (New: US) of the build without a backup, with the first run and the intro tour skipped

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 289,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,27">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. after: scroll down at 160,500<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll down at 160,500">

8. after: scroll down at 160,500<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll down at 160,500">

**The screen it ended on**, after: scroll up at 160,400

<img src="final.png" width="512" alt="a build without a backup: the final screen">
