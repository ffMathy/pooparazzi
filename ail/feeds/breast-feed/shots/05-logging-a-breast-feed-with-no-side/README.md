# BreastFeed · logging a breast feed with no side

✅ **Holds.** After tapping Log feed on the Breast step with no side ticked, the Lamp reads "Last fed" over "just now" with "10:09 PM · Breast", the feed's time and "Breast". TalkBack reads "Last feed, breast, just now, at 10:09 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a breast feed with no side
Given the Breast step with nothing ticked
When the parent taps Log feed
Then the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) with the feed's time and "Breast"
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: wait 2 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 2 s">

6. after: click at 917,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 917,712">

7. after: click at 159,430<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,430">

**The screen it ended on**, after: wait 2 s

<img src="final.png" width="512" alt="logging a breast feed with no side: the final screen">
