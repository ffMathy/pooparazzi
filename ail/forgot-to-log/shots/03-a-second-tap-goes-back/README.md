# ForgotToLog · a second tap goes back

✅ **Holds.** With the week logged and Food logged an hour ago (1:25 AM), the Feed sheet offered "Expected 1:55 AM". The first tap changed the time to 1:55 AM, "was 2:25 AM", with the chip picked. After the second tap the sheet's time reads "2:25 AM" again, which is the time now, with no "was". The Expected 1:55 AM chip is outlined and unfilled with its upcoming icon back instead of the check, so it is not picked.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap goes back
Given the same week, Food logged an hour ago, and the Feed sheet offering Expected
When the parent taps Expected twice
Then the sheet's time is the time now again, with no "was", and Expected is not picked
```

**Test data**

- typed “food 3d 01:00; food 3d 01:30; food 2d 0…”
- Food 3 days ago at 01:00 and 01:30
- Food 2 days ago at 01:00, 01:30 and 02:00
- Food 1 day ago at 01:00, 01:30 and 02:00
- Food logged 1 hour ago (1:25 AM, with the phone's time at 2:25 AM)

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “food 3d 01:00; food 3d 01:30; food 2d 0…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “food 3d 01:00; food 3d 01:30; food 2d 0…” at 630,496">

3. after: click at 957,497<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 957,497">

4. after: type “food 3d 01:00; food 3d 01:30; food 2d 0…” at 630,496<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “food 3d 01:00; food 3d 01:30; food 2d 0…” at 630,496">

5. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 3.2 s after click at 359,712">

6. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 6.1 s after click at 359,712">

7. 👁 watched, click at 85,552<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 85,552">

8. after: click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 359,712">

9. after: click at 98,372<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 98,372">

**The screen it ended on**, after: click at 98,372

<img src="final.png" width="512" alt="a second tap goes back: the final screen">
