# BottleFeed · logging a bottle with nothing picked

✅ **Holds.** After tapping Log feed on the Bottle step with nothing picked (UK phone, sheet time 21:40), the Lamp reads "Last fed" with "21:40 · Bottle", and it is spoken "Last feed, bottle, 1 minute ago, at 21:40", with no milk or formula named.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: logging a bottle with nothing picked
Given a phone in the United Kingdom, and the Bottle step
When the parent taps Log feed
Then the Lamp reads "Last fed" with the feed's time and "Bottle", spoken without contents
```

**Test data**

- a fresh UK install with the baby step and welcome tour skipped
- one bottle feed at 21:40 with no contents and no amount

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 4.1 s after click at 411,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 4.1 s after click at 411,712">

3. 👁 watched, click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 160,429">

4. after: click at 411,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 411,712">

5. 👁 watched, 1.2 s after click at 288,23<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.2 s after click at 288,23">

6. 👁 watched, click at 85,553<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 85,553">

7. 👁 watched, 1.1 s after click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 85,553">

8. 👁 watched, click at 159,503<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 159,503">

9. 👁 watched, 1.1 s after click at 159,503<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 159,503">

10. 👁 watched, click at 233,648<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, click at 233,648">

11. 👁 watched, 1.1 s after click at 233,648<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 233,648">

12. 👁 watched, 2.1 s after click at 233,648<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 233,648">

13. 👁 watched, 3.1 s after click at 233,648<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.1 s after click at 233,648">

**The screen it ended on**, after: click at 288,23

<img src="final.png" width="512" alt="logging a bottle with nothing picked: the final screen">
