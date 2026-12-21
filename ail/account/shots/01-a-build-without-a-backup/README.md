# Account · a build without a backup

✅ **Holds.** After New: US, the app opened on Your baby with no Welcome or sign-in. Its hint read "Names and birth dates stay on this phone and your watch." After skipping the first-run guide I opened Settings. The Account section reads "Backup isn't set up in this build. Everything is saved on this phone." Tapping that row did nothing: Settings stayed open. TalkBack reads it as plain text, not a button. The reader list, read top to bottom and down past Language and Watch, shows the sections Account, Baby, Appearance, Language and Watch, and no Family section.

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

**Steps** (6)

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

6. after: scroll down at 640,300<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 640,300">

**The screen it ended on**, after: scroll up at 640,250

<img src="final.png" width="512" alt="a build without a backup: the final screen">
