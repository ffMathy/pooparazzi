# YourBaby · what your baby asks

✅ **Holds.** After New: US (fresh install) the app opens on Your baby: "Your baby" over "Both are optional. You can skip them now and add them later in Settings › Baby.", a Name field, "Add birth date", Continue and "Skip for now"; the why line "The birth date is optional, but it improves the predictions and estimates: they then follow the baby's age." and the hint "Names and birth dates stay on this phone and your watch." are shown.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: what your baby asks
Given a new install
When the app opens
Then the screen reads "Your baby" over "Both are optional. You can skip them now and add them later in Settings › Baby."
And it offers a Name field, "Add birth date", Continue and "Skip for now"
And it says why a birth date helps, and that names and birth dates stay on this phone and the watch
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 2.1 s after click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 2.1 s after click at 363,712">

3. 👁 watched, 4.1 s after click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 4.1 s after click at 363,712">

4. 👁 watched, 6.1 s after click at 363,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 363,712">

5. 👁 watched, 8.1 s after click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 8.1 s after click at 363,712">

6. 👁 watched, 10.1 s after click at 363,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 10.1 s after click at 363,712">

**The screen it ended on**, after: click at 363,712

<img src="final.png" width="512" alt="what your baby asks: the final screen">
