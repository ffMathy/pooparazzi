# BackupConsent · not now signs out

❌ **Does not hold.** The app never opened again. After "New: US" (pressed three times, with waits of 10 s or more each time), the phone area stays blank and the close-up is black. The screen reader still reads only "(a fresh install: the app starts again)". The Welcome never appears, so I could not sign in as parent@example.com or reach the consent screen and tap "Not now, sign out". On the first try the app showed Your baby instead of the Welcome, and Back did nothing there.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: not now signs out
Given the consent screen on a new install, signed in on the Welcome as "parent@example.com"
When the parent taps "Not now, sign out"
Then Your baby follows, its hint reading "Names and birth dates stay on this phone and your watch."
And after the first run, Settings › Account reads "Not signed in", and nothing was uploaded
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. 👁 watched, 1.6 s after click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.6 s after click at 363,712">

4. 👁 watched, 3.1 s after click at 363,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 3.1 s after click at 363,712">

5. 👁 watched, 4.6 s after click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 4.6 s after click at 363,712">

6. 👁 watched, 6.1 s after click at 363,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 363,712">

7. 👁 watched, 7.6 s after click at 363,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 7.6 s after click at 363,712">

8. 👁 watched, click at 363,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 363,712">

9. 👁 watched, 2.6 s after click at 363,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.6 s after click at 363,712">

10. 👁 watched, 5.1 s after click at 363,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 5.1 s after click at 363,712">

11. 👁 watched, 7.6 s after click at 363,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 7.6 s after click at 363,712">

12. 👁 watched, wait 10 s<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, wait 10 s">

**The screen it ended on**, after: click at 363,712

<img src="final.png" width="512" alt="not now signs out: the final screen">
