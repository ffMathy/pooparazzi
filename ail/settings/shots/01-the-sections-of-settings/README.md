# Settings · the sections of settings

✅ **Holds.** Tapping Settings on Home opened a screen titled "Settings" with a Back arrow. Scrolling down it showed the sections in order: Account, Baby, Appearance, Language, Watch, Notifications, About. At the very bottom it shows "Made with ❤️ by a father in Aarhus, Denmark", "Pooparazzi is open source", and the GitHub and LinkedIn icons, which the TalkBack list reads as "Source code on GitHub · button" and "The maker on LinkedIn · button".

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

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 289,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 289,27">

3. after: scroll down at 160,500<br>
   <img src="step-03.png" width="512" alt="step 3: after: scroll down at 160,500">

4. after: scroll down at 160,500<br>
   <img src="step-04.png" width="512" alt="step 4: after: scroll down at 160,500">

**The screen it ended on**, after: scroll down at 500,120

<img src="final.png" width="512" alt="the sections of settings: the final screen">
