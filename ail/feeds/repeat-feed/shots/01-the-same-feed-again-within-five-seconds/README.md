# RepeatFeed · the same feed again within five seconds

✅ **Holds.** After Feed and Food were tapped again within five seconds of the first tap on Feed, the notice in place of Today read "Food" over "Already logged at 4:59 PM", the first feed's time. About two seconds later on the stepped clock the notice was gone, and Today was back, still counting 1 feed.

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

- one Food feed logged from the Feed sheet at 4:59 PM
- a second Food logged from the Feed sheet within five seconds, refused as a repeat

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: wait 1.5 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1.5 s">

4. after: click at 710,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 710,712">

5. after: wait 1 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1 s">

6. after: click at 830,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 830,712">

7. after: wait 1 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1 s">

8. after: click at 830,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 830,712">

9. 👁 watched, 0.6 s after click at 830,712<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 830,712">

10. 👁 watched, 1.1 s after click at 830,712<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 830,712">

11. 👁 watched, 1.6 s after click at 830,712<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="the same feed again within five seconds: the final screen">
