# Settings · the sections of settings

✅ **Holds.** I opened Settings from Home after a new install with the first run skipped. The screen-reader list reads, top to bottom: Back, "Settings", then the section headings Account, Baby, Appearance, Language, Watch, Notifications and About, in that order. At the very bottom it reads "Made with ❤ by a father in Aarhus, Denmark", "Pooparazzi is open source", "Source code on GitHub · button" and "The maker on LinkedIn · button". The screen shows the "Settings" title with the back arrow.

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

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 289,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,27">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. after: scroll down at 640,140<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll down at 640,140">

8. after: scroll down at 640,140<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll down at 640,140">

9. after: scroll down at 640,140<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll down at 640,140">

10. after: scroll up at 640,140<br>
   <img src="step-10.png" width="512" alt="step 10: after: scroll up at 640,140">

**The screen it ended on**, after: scroll up at 640,140

<img src="final.png" width="512" alt="the sections of settings: the final screen">
