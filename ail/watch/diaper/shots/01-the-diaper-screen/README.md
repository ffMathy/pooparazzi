# WatchDiaper · the diaper screen

✅ **Holds.** Tapping the Diaper row on Main at 1:29 opened Diaper, which reads "Diaper · 1:29 AM" over the Pee and Poop tiles, both "not checked", and Save. No colour or texture is shown. On watched screens 2 and 3 (0.5 s and 0.7 s after the click, just after Diaper appeared) Pee, Poop and Save were all dimmed and read as "disabled"; by watched screen 4 (0.9 s) all three were enabled, which fits the half second in which nothing can be tapped.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the diaper screen
Given the watch's Main
When the parent taps the Diaper row
Then Diaper reads "Diaper · " and the time of the tap, over the Pee and Poop tiles, both unticked, and Save
And there is no colour or texture yet, and for half a second nothing can be tapped
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 76,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 76,712">

3. after: click at 76,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 76,712">

4. 👁 watched, 0.3 s after click at 240,376<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.3 s after click at 240,376">

5. 👁 watched, 0.5 s after click at 240,376<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.5 s after click at 240,376">

6. 👁 watched, 0.7 s after click at 240,376<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.7 s after click at 240,376">

7. 👁 watched, 0.9 s after click at 240,376<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.9 s after click at 240,376">

8. 👁 watched, 1.1 s after click at 240,376<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 240,376">

**The screen it ended on**, after: click at 240,376

<img src="final.png" width="512" alt="the diaper screen: the final screen">
