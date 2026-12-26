# LeavingTheFeedSheet · a tap outside the sheet logs nothing

✅ **Holds.** After tapping the dimmed Home above the open Feed sheet, the sheet closed: Home is shown in full and the screen reader lists only Home's items. The Lamp still reads "No feeds yet", and Today shows 0 feeds.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a tap outside the sheet logs nothing
Given the Feed sheet opened now
When the parent taps the dimmed Home above it
Then the sheet closes and the Lamp still reads "No feeds yet"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 86,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 86,553">

3. 👁 watched, 0.7 s after click at 60,180<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.7 s after click at 60,180">

4. 👁 watched, 1.2 s after click at 60,180<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.2 s after click at 60,180">

5. 👁 watched, 1.7 s after click at 60,180<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.7 s after click at 60,180">

6. 👁 watched, 2.2 s after click at 60,180<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.2 s after click at 60,180">

**The screen it ended on**, after: click at 60,180

<img src="final.png" width="512" alt="a tap outside the sheet logs nothing: the final screen">
