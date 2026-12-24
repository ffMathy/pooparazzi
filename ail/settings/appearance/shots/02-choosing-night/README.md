# Appearance · choosing night

✅ **Holds.** After tapping Night, the Appearance group showed Night filled with a check, and Auto and Day unfilled with no check. After going back to Home and opening Settings again, it still shows "✓ Night" chosen, with Auto and Day not chosen.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: choosing night
Given Settings with Auto chosen
When the parent taps Night
Then Night is chosen, and Auto and Day are not
And it is still chosen after going back to Home and opening Settings again
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,485<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,485">

3. after: click at 26,27<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 26,27">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. after: click at 289,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,27">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="choosing night: the final screen">
