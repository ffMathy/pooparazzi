# BottleFeed · logging a bottle with nothing picked

✅ **Holds.** After Log feed with nothing picked, the sheet closed and the Lamp reads "Last fed" with "13:30 · Bottle". TalkBack reads it as "Last feed, bottle, 1 minute ago, at 13:30 · button", with no Milk or Formula, so it is spoken without contents.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a bottle with nothing picked
Given a phone in the United Kingdom, and the Bottle step
When the parent taps Log feed
Then the Lamp reads "Last fed" with the feed's time and "Bottle", spoken without contents
```

**Test data**

- a fresh UK install with onboarding skipped, then one bottle feed logged at 13:30 with no contents and no amount

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 494,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 494,711">

3. after: wait 3 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 3 s">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 288,22<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 288,22">

6. after: click at 85,552<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 85,552">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. after: click at 159,502<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,502">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="logging a bottle with nothing picked: the final screen">
