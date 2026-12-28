# WatchDiaper · the diaper screen

✅ **Holds.** Tapping the Diaper row on Main at 2:46 opened Diaper, titled "Diaper · 2:46 AM", over the Pee and Poop tiles, both "not checked", and Save, with no Colour or Texture shown. On the 0.3 s step clock all controls were listed as disabled right after opening, and a tap on Pee within the half second left it unticked. One step later, past the half second, Pee, Poop and Save are no longer listed as disabled and both tiles are still unticked.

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

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 951,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 951,712">

3. after: click at 840,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 840,712">

4. after: click at 840,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 840,712">

5. after: click at 227,376<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,376">

**The screen it ended on**, after: click at 952,712

<img src="final.png" width="512" alt="the diaper screen: the final screen">
