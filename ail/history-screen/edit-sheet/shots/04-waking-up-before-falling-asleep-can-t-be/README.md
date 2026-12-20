# EditSheet · waking up before falling asleep can't be saved

✅ **Holds.** After setting Woke up to 12:00 PM (it shows "12:00 PM was 2:00 PM"), the sheet reads "Waking up must come after falling asleep." in red and "Duration &lt;1m · was 1h 00m". The Save button is greyed out (dim fill and label), so it can't be tapped.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: waking up before falling asleep can't be saved
Given the edit sheet of a sleep yesterday from 1:00 PM to 2:00 PM
When the parent sets Woke up to 12:00 PM
Then it reads "Waking up must come after falling asleep." and "Duration <1m · was 1h 00m"
And Save can't be tapped
```

**Test data**

- a sleep logged yesterday (Sat 19 Dec) from 1:00 PM to 2:00 PM, opened from its History row

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 146,334<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 146,334">

3. after: click at 159,151<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,151">

**The screen it ended on**, after: click at 250,377

<img src="final.png" width="512" alt="waking up before falling asleep can't be saved: the final screen">
