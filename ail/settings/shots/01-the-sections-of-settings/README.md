# Settings · the sections of settings

✅ **Holds.** After one tap on Settings from Home, the screen read "Settings" with a Back arrow, and scrolling down showed the sections in order: Account, Baby, Appearance, Language, Watch, Notifications, About. At the very bottom it shows "Made with ❤️ by a father in Aarhus, Denmark" and "Pooparazzi is open source", then the GitHub and LinkedIn logos, which the screen reader list reads as "Source code on GitHub · button" and "The maker on LinkedIn · button".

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

- a new install (New: US) with the baby step and the introduction skipped, nothing logged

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

7. after: scroll down at 160,520<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll down at 160,520">

8. after: scroll down at 160,520<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll down at 160,520">

**The screen it ended on**, after: scroll down at 640,120

<img src="final.png" width="512" alt="the sections of settings: the final screen">
