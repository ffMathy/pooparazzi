# Account · a build without a backup

✅ **Holds.** On the new install the app opened on Your baby, with no Welcome and no sign-in, and its hint read "Names and birth dates stay on this phone and your watch." After skipping the first run and opening Settings, Account reads "Backup isn't set up in this build. Everything is saved on this phone."; the screen reader doesn't call it a button, and tapping it left Settings unchanged. The screen reader's list of Settings, read to its end, has Account, Baby, Appearance, Language, Watch, On the watch face, Notifications, What comes next and About, and no Family section.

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

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. after: wait 2 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 2 s">

5. after: scroll down at 640,130<br>
   <img src="step-05.png" width="512" alt="step 5: after: scroll down at 640,130">

6. after: scroll down at 640,130<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 640,130">

7. after: scroll down at 640,130<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll down at 640,130">

**The screen it ended on**, after: scroll down at 640,130

<img src="final.png" width="512" alt="a build without a backup: the final screen">
