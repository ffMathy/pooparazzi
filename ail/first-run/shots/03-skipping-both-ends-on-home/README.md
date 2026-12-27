# FirstRun · skipping both ends on Home

✅ **Holds.** After tapping "Skip for now" on Your baby and then Skip on the introduction, Home shows with its top bar reading "Baby" (unnamed). Last fed shows a dash and "No feeds yet", and Today reads 0 feeds, 0 pee, 0 poop. Sleep reads "&lt;1m", with no sleep running (the button says "Start sleep").

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: skipping both ends on Home
Given a new install on Your baby
When the parent taps "Skip for now" and then Skip on the introduction
Then Home shows with the baby unnamed, its top bar reading "Baby"
And nothing is logged: Last fed reads "No feeds yet"
```

**Test data**

- a new US install with nothing logged and an unnamed baby

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 956,498<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 956,498">

3. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, click at 160,429<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 160,429">

6. 👁 watched, 1.1 s after click at 160,429<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 160,429">

7. 👁 watched, click at 288,23<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 288,23">

8. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.2 s after click at 288,23">

9. 👁 watched, 2.2 s after click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.2 s after click at 288,23">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="skipping both ends on Home: the final screen">
