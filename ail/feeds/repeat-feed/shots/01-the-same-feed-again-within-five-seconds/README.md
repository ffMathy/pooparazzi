# RepeatFeed · the same feed again within five seconds

✅ **Holds.** After Feed and Food were tapped again within the 5 s window, the notice read "Food" over "Already logged at 8:22 PM", the first feed's time, in place of Today. About two seconds later on the phone's stepped clock (0.85 s a step) the notice was gone, and Today is back showing "1 feed" (screen reader: "Today: 1 feed, 0 pee, 0 poop").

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

- a Food feed logged from the Feed sheet at 8:22 PM
- a second Food tapped from the Feed sheet within five seconds of the first, refused as a repeat

**Steps** (15)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. after: click at 710,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 710,712">

5. after: wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1 s">

6. after: wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1 s">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. 👁 watched, 0.6 s after click at 160,576<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 160,576">

10. 👁 watched, 1.1 s after click at 160,576<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 160,576">

11. 👁 watched, 1.6 s after click at 160,576<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 160,576">

12. 👁 watched, click at 830,712<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 830,712">

13. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 830,712">

14. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 830,712">

15. 👁 watched, 1.6 s after click at 830,712<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 830,712">

**The screen it ended on**, after: click at 160,576

<img src="final.png" width="512" alt="the same feed again within five seconds: the final screen">
