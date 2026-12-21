# RepeatFeed · the same feed again within five seconds

✅ **Holds.** After the second Feed → Food within the 5 s window, the screens I watched showed the notice card "Food" over "Already logged at 9:07 AM" in place of Today; 9:07 AM is the first feed's time. After stepping the clock about 2.5 s, the notice is gone and Today shows "1 feed". The last feed is still 9:07 AM · Food, so no second feed was counted.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the same feed again within five seconds
Given Food logged from the Feed sheet a moment ago
When the parent taps Feed again within five seconds of the first tap on Feed, and taps Food
Then the notice reads "Food" over "Already logged at" the first feed's time
And Today still counts 1 feed
And two seconds later the notice is gone
```

**Test data**

- one Food feed logged from the Feed sheet at 9:07 AM, then a repeat Food tap within 5 s

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,429">

3. after: click at 288,22<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,22">

4. after: click at 787,711<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 787,711">

5. after: wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1 s">

6. after: click at 918,711<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 918,711">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. 👁 watched, 0.6 s after click at 160,575<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 160,575">

9. 👁 watched, 1.1 s after click at 160,575<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 160,575">

10. 👁 watched, 1.6 s after click at 160,575<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 160,575">

11. 👁 watched, 2.1 s after click at 160,575<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 160,575">

12. 👁 watched, 2.7 s after click at 160,575<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.7 s after click at 160,575">

13. 👁 watched, 3.2 s after click at 160,575<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.2 s after click at 160,575">

14. 👁 watched, click at 918,711<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, click at 918,711">

**The screen it ended on**, after: click at 160,575

<img src="final.png" width="512" alt="the same feed again within five seconds: the final screen">
