# RepeatFeed · the same feed again within five seconds

✅ **Holds.** After Feed and Food were tapped again within five seconds of the first Feed tap, the notice in place of Today read "Food" over "Already logged at 3:16 PM", the first feed's time. It still showed 0.85 s later and was gone by the step after that, about 2 s after it appeared. Today is back and still counts 1 feed ("Today: 1 feed, 0 pee, 0 poop"), with the last feed at 3:16 PM · Food.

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

- a Food feed logged from the Feed sheet at 3:16 PM, on a freshly installed app with no earlier feeds
- a second Food tapped from the Feed sheet, opened about 3.4 to 4.25 s after the first tap on Feed, with the phone's clock stepped at 0.85 s a step

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: wait 2 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 2 s">

4. after: click at 710,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 710,712">

5. after: click at 830,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 830,712">

6. after: click at 830,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 830,712">

7. after: click at 830,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 830,712">

8. after: click at 830,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 830,712">

**The screen it ended on**, after: click at 830,712

<img src="final.png" width="512" alt="the same feed again within five seconds: the final screen">
