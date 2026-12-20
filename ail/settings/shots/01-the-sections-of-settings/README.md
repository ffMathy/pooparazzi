# Settings · the sections of settings

✅ **Holds.** Settings opened from Home after skipping first run. The top bar shows a back arrow and "Settings", and the reader speaks "Back · button" and "Settings". Scrolling down showed the section headings in order: Account, Baby, Appearance, Language, Watch, Notifications, About. At the very bottom the screen shows "Made with ❤️ by a father in Aarhus, Denmark" and "Pooparazzi is open source", then the GitHub and LinkedIn icons. The reader speaks these as "Source code on GitHub · button" and "The maker on LinkedIn · button".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the sections of settings
Given a new install, its first run skipped, on Home
When the parent taps Settings
Then the screen reads "Settings" with Back, and its sections in order: Account, Baby, Appearance, Language, Watch, Notifications and About
And at the very bottom "Made with ❤️ by a father in Aarhus, Denmark", "Pooparazzi is open source", and buttons spoken "Source code on GitHub" and "The maker on LinkedIn"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (8)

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

7. after: scroll down at 160,450<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll down at 160,450">

8. after: scroll down at 640,300<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll down at 640,300">

**The screen it ended on**, after: scroll down at 640,300

<img src="final.png" width="512" alt="the sections of settings: the final screen">
