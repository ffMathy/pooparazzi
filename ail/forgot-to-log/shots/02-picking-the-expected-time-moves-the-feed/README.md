# ForgotToLog · picking the expected time moves the feed there

✅ **Holds.** After tapping Expected, the Feed sheet's time moved to the expected 2:30 AM, shown with "was" and the time now (2:58 AM), and the Expected chip was picked. After tapping Food, the Lamp reads "Last fed" with 28m and "2:30 AM · Food", and TalkBack reads "Last feed, food, 28 minutes ago, at 2:30 AM". The "Couldn't save" chip is the test phone's missing Play services, as the harness notes.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: picking the expected time moves the feed there
Given the same week, Food logged an hour ago, and the Feed sheet offering Expected
When the parent taps Expected and then Food
Then the sheet's time reads the expected time, followed by "was" and the time now, and Expected is picked
And the Lamp reads "Last fed" at the expected time, with "Food"
```

**Test data**

- a week of food logs at about this time of day, 30 minutes apart (3d 02:30, 03:00; 2d 02:00, 02:30, 03:00; 1d 02:00, 02:30, 03:00), plus Food logged 1h ago

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 98,372<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 98,372">

5. after: click at 159,575<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,575">

6. after: click at 364,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 364,712">

7. after: click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 85,553">

8. after: click at 98,372<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 98,372">

9. 👁 watched, 0.6 s after click at 159,575<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 159,575">

10. 👁 watched, 1.1 s after click at 159,575<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 159,575">

11. 👁 watched, 1.6 s after click at 159,575<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 159,575">

12. 👁 watched, 2.1 s after click at 159,575<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 159,575">

**The screen it ended on**, after: click at 159,575

<img src="final.png" width="512" alt="picking the expected time moves the feed there: the final screen">
