# SinceRows · tapping the diaper row opens the diaper

✅ **Holds.** Tapping the Poop row opened the sheet titled "Edit diaper" (Today · Fri 25 Dec). It shows Time at 7:48 PM, matching the logged 19:48, the Pee (unticked) and Poop (ticked) tiles, Colour (Yellow, Green, Brown, Black, Red, Pale) and Texture (Watery, Seedy, Mushy, Formed, Hard).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the diaper row opens the diaper
Given a poop diaper logged now
When the parent taps its row
Then "Edit diaper" opens with its Time, Pee, Poop, Colour and Texture
```

**Test data**

- typed “poop now”
- a poop diaper logged now (Fri 25 Dec 19:48) on a freshly installed US phone

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “poop now” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “poop now” at 630,490">

3. after: click at 956,498<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,498">

4. after: type “poop now” at 630,497<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “poop now” at 630,497">

5. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.2 s after click at 359,712">

6. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.2 s after click at 359,712">

7. 👁 watched, click at 160,356<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 160,356">

8. 👁 watched, 1.1 s after click at 160,356<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 160,356">

9. 👁 watched, 2.1 s after click at 160,356<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 160,356">

10. 👁 watched, 3.1 s after click at 160,356<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 160,356">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="tapping the diaper row opens the diaper: the final screen">
