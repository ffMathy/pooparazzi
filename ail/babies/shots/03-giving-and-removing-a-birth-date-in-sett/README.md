# Babies · giving and removing a birth date in settings

✅ **Holds.** After tapping OK the pill read "Born Dec 20, 2026" (today) and the line about why a birth date helps was gone. After tapping that pill and then Remove, the pill reads "Add birth date" again on the screen now. The line about why a birth date helps has come back too, which fits: no baby has a birth date now.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: giving and removing a birth date in settings
Given Settings with one baby without a birth date
When the parent taps "Add birth date", picks today and taps OK
Then the pill reads "Born" and today's date, and the line about why a birth date helps is gone
When the parent taps that pill and then Remove
Then the pill reads "Add birth date" again
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 83,274<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 83,274">

3. after: click at 41,320<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 41,320">

4. after: click at 278,438<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 278,438">

5. after: click at 98,274<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 98,274">

**The screen it ended on**, after: click at 150,438

<img src="final.png" width="512" alt="giving and removing a birth date in settings: the final screen">
