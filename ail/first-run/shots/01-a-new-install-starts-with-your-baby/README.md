# FirstRun · a new install starts with your baby

✅ **Holds.** After "New: US" started a fresh install with nothing logged, the first screen is "Your baby": the Name field, "Add birth date", Continue and "Skip for now". It is not Home. Across the six screens watched over about 9 s and the screen now, nothing about an account, sign-in or backup was asked before it. The only related text is the note "Names and birth dates stay on this phone and your watch".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a new install starts with your baby
Given a new install with nothing logged
When the app opens
Then "Your baby" shows, not Home
And nothing about an account or a backup is asked first
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 1.6 s after click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 1.6 s after click at 363,712">

3. 👁 watched, 3.1 s after click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 363,712">

4. 👁 watched, 4.6 s after click at 363,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 4.6 s after click at 363,712">

5. 👁 watched, 6.1 s after click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 6.1 s after click at 363,712">

6. 👁 watched, 7.6 s after click at 363,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 7.6 s after click at 363,712">

7. 👁 watched, 9.1 s after click at 363,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 9.1 s after click at 363,712">

**The screen it ended on**, after: click at 363,712

<img src="final.png" width="512" alt="a new install starts with your baby: the final screen">
