# EditSheet · waking up before falling asleep can't be saved

✅ **Holds.** With Woke up set to 12:00 PM ("was 2:00 PM") and Fell asleep at 1:00 PM, the sheet reads "Waking up must come after falling asleep." and "Duration &lt;1m · was 1h 00m". Save is dimmed, and tapping it did nothing: the sheet stayed open and unchanged.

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

- a sleep yesterday (Sat 26 Dec) from 1:00 PM to 2:00 PM, logged with "sleep 1d 13:00 to 1d 14:00"

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,335<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,335">

3. after: click at 159,151<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,151">

4. after: click at 250,377<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 250,377">

5. after: click at 52,394<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 52,394">

**The screen it ended on**, after: click at 234,615

<img src="final.png" width="512" alt="waking up before falling asleep can't be saved: the final screen">
