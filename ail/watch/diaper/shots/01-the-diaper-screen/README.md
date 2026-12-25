# WatchDiaper · the diaper screen

✅ **Holds.** Tapping the Diaper row on Main at 4:48 opened Diaper, titled "Diaper · 4:48 AM", over the Pee and Poop tiles, both "not checked", and Save. No Colour or Texture is shown. On the watched screens at 0.5 s and 0.7 s after the tap, Pee, Poop and Save were all dimmed and read as "disabled"; from 0.9 s they were enabled, which fits the half second in which nothing can be tapped.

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

- a bottle feed at 4:46 AM, already on the watch's Main before the Diaper row was tapped; no diapers logged yet

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 75,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 75,712">

3. after: click at 75,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 75,712">

4. 👁 watched, 0.3 s after click at 227,376<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.3 s after click at 227,376">

5. 👁 watched, 0.5 s after click at 227,376<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.5 s after click at 227,376">

6. 👁 watched, 0.7 s after click at 227,376<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 0.7 s after click at 227,376">

7. 👁 watched, 0.9 s after click at 227,376<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.9 s after click at 227,376">

8. 👁 watched, 1.1 s after click at 227,376<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 227,376">

9. 👁 watched, 1.3 s after click at 227,376<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.3 s after click at 227,376">

10. 👁 watched, 1.5 s after click at 227,376<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.5 s after click at 227,376">

**The screen it ended on**, after: click at 227,376

<img src="final.png" width="512" alt="the diaper screen: the final screen">
