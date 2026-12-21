# BottleFeed · logging a bottle with nothing picked

✅ **Holds.** After tapping Log feed with nothing picked, the sheet is closed. The Lamp reads "Last fed" over "just now", with "18:39 · Bottle" beneath. The screen reader speaks it as "Last feed, bottle, just now, at 18:39", which names no contents (no Milk or Formula). The "Couldn't save" line comes from the phone having no Play services, as the harness notes say, and the scenario doesn't mention it.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a bottle with nothing picked
Given a phone in the United Kingdom, and the Bottle step
When the parent taps Log feed
Then the Lamp reads "Last fed" with the feed's time and "Bottle", spoken without contents
```

**Test data**

- a bottle feed logged now on a fresh UK phone, with no contents and no amount

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 439,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 439,712">

3. after: click at 159,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,552<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,552">

6. after: click at 159,502<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,502">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="logging a bottle with nothing picked: the final screen">
