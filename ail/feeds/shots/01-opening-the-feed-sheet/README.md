# Feeds · opening the Feed sheet

✅ **Holds.** After tapping Feed on the awake Home with nothing logged ("No feeds yet"), the sheet "Feed" is open over the time 10:02 AM, with Cancel. It offers −15m, −10m, −5m and +5m; +5m is dimmed and TalkBack reads "5 minutes later · button, disabled", while the other three are enabled buttons. The rows are Breast "Then the sides, if you like", Bottle "Then milk or formula and the amount, if you like", Food and Just the time.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: opening the Feed sheet
Given the baby is awake on Home with nothing logged
When the parent taps Feed
Then the sheet "Feed" opens over the time now, with Cancel
And it offers the nudges −15m, −10m, −5m and +5m, of which +5m can't be tapped
And it offers Breast "Then the sides, if you like", Bottle "Then milk or formula and the amount, if you like", Food and Just the time
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: wait 2 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 2 s">

4. after: click at 85,553<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 85,553">

5. after: scroll down at 160,625<br>
   <img src="step-05.png" width="512" alt="step 5: after: scroll down at 160,625">

6. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 85,553">

7. 👁 watched, scroll down at 600,120<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, scroll down at 600,120">

8. after: click at 85,553<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 85,553">

**The screen it ended on**, after: scroll up at 600,120

<img src="final.png" width="512" alt="opening the Feed sheet: the final screen">
