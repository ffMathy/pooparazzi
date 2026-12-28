# RepeatFeed · the same feed again within five seconds

✅ **Holds.** Feed was tapped again about 4.25 s after the first tap on Feed, then Food. The notice in place of Today read "Food" over "Already logged at 2:46 AM", the first feed's time. It was still shown one 0.85 s step later and gone after the next, about two seconds in all. Today is back and counts "1 feed" (the screen reader list also says "Today: 1 feed").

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

- a Food feed logged from the Feed sheet at 2:46 AM on a fresh install
- a second Food tapped from a Feed sheet opened about 4.25 s after the first, refused as a repeat

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. after: click at 680,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 680,712">

5. after: click at 784,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 784,712">

6. after: click at 784,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 784,712">

7. after: click at 784,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 784,712">

8. after: click at 784,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 784,712">

**The screen it ended on**, after: click at 784,712

<img src="final.png" width="512" alt="the same feed again within five seconds: the final screen">
