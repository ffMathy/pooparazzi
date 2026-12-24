# WatchDiaper · the diaper screen

✅ **Holds.** Tapping the Diaper row on Main opened Diaper, reading "Diaper · 11:13 PM" with the watch's clock at 11:13, over the Pee and Poop tiles, both "not checked", and Save. No Colour or Texture is shown. 0.3 s after the tap, Pee, Poop and Save were all dimmed and read as "disabled"; by 0.6 s all three were enabled, which fits the half-second hold. The hold is judged from that disabled state: the second tap of the double-click fell on empty space, not on a control.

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

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 76,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 76,712">

3. 👁 watched, 0.6 s after click at 76,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 0.6 s after click at 76,712">

4. 👁 watched, 1.1 s after click at 76,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 76,712">

5. 👁 watched, 1.6 s after click at 76,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.6 s after click at 76,712">

6. 👁 watched, double-click at 140,376<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, double-click at 140,376">

7. 👁 watched, 0.3 s after double-click at 140,376<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 0.3 s after double-click at 140,376">

8. 👁 watched, 0.6 s after double-click at 140,376<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after double-click at 140,376">

9. 👁 watched, 0.8 s after double-click at 140,376<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.8 s after double-click at 140,376">

10. 👁 watched, 1.1 s after double-click at 140,376<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after double-click at 140,376">

11. 👁 watched, 1.3 s after double-click at 140,376<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.3 s after double-click at 140,376">

12. 👁 watched, 1.6 s after double-click at 140,376<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.6 s after double-click at 140,376">

13. 👁 watched, 1.8 s after double-click at 140,376<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.8 s after double-click at 140,376">

14. 👁 watched, 2.1 s after double-click at 140,376<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after double-click at 140,376">

**The screen it ended on**, after: click at 76,712

<img src="final.png" width="512" alt="the diaper screen: the final screen">
