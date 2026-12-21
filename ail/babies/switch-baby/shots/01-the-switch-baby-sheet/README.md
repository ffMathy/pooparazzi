# SwitchBaby · the switch baby sheet

✅ **Holds.** After tapping the top bar's button (TalkBack: "Noa. Switch baby · button"), a bottom sheet titled "Switch baby" shows Cancel at the end and rows Noa (radio filled, spoken "Noa · selected · radiobutton") and Ida (empty radio).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the switch baby sheet
Given two babies, "Noa" and "Ida", with Noa the current baby on Home
When the parent taps the top bar's button spoken "Noa. Switch baby"
Then a sheet titled "Switch baby" lists Noa and Ida, with Noa chosen, and Cancel
```

**Test data**

- typed “Noa”
- typed “Ida”
- first baby "Noa" made during onboarding
- second baby "Ida" added via Settings &gt; Add a baby; Noa stayed the current baby

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,150<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,150">

3. after: click at 159,375<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,375">

4. after: click at 159,605<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,605">

5. after: click at 159,605<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,605">

6. after: click at 159,605<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,605">

7. after: click at 159,605<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,605">

8. after: click at 159,605<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,605">

9. after: click at 159,605<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,605">

10. after: click at 289,27<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 289,27">

11. after: click at 73,317<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 73,317">

12. after: type “Ida” at 159,89<br>
   <img src="step-12.png" width="512" alt="step 12: after: type “Ida” at 159,89">

13. after: click at 275,287<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 275,287">

14. after: click at 26,26<br>
   <img src="step-14.png" width="512" alt="step 14: after: click at 26,26">

15. after: click at 175,711<br>
   <img src="step-15.png" width="512" alt="step 15: after: click at 175,711">

**The screen it ended on**, after: click at 40,26

<img src="final.png" width="512" alt="the switch baby sheet: the final screen">
