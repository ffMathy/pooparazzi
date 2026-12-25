# Settings · the sections of settings

✅ **Holds.** Tapping Settings on a fresh Home opened a screen titled "Settings" with a Back arrow. Scrolling down showed the sections in order: Account, Baby, Appearance, Language, Watch, Notifications, About. At the very bottom it reads "Made with ❤️ by a father in Aarhus, Denmark" and "Pooparazzi is open source", with the GitHub and LinkedIn logos under them. The screen reader list ends with "Source code on GitHub · button" and "The maker on LinkedIn · button".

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

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 289,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 289,27">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: scroll down at 160,500<br>
   <img src="step-04.png" width="512" alt="step 4: after: scroll down at 160,500">

5. after: scroll down at 160,500<br>
   <img src="step-05.png" width="512" alt="step 5: after: scroll down at 160,500">

**The screen it ended on**, after: scroll down at 600,120

<img src="final.png" width="512" alt="the sections of settings: the final screen">
