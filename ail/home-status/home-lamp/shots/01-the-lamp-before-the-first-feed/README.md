# HomeLamp · the Lamp before the first feed

✅ **Holds.** On a new install the Lamp reads "Last fed" over "–" and "No feeds yet", and the screen reader reads "Last fed, No feeds yet" (not a button). After tapping the Lamp, Home stayed unchanged on every watched screen from 0.7 s to 2.2 s and on the screen now: no sheet or dialog opened.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Lamp before the first feed
Given a new install
Then the Lamp reads "Last fed" over "–" and "No feeds yet", spoken "Last fed, No feeds yet"
And tapping it opens nothing
```

**Test data**

- a new install with onboarding skipped and nothing logged

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. 👁 watched, 0.7 s after click at 159,170<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.7 s after click at 159,170">

5. 👁 watched, 1.2 s after click at 159,170<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.2 s after click at 159,170">

6. 👁 watched, 1.7 s after click at 159,170<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.7 s after click at 159,170">

7. 👁 watched, 2.2 s after click at 159,170<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.2 s after click at 159,170">

**The screen it ended on**, after: click at 159,170

<img src="final.png" width="512" alt="the Lamp before the first feed: the final screen">
