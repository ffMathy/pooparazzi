# RepeatFeed · the same feed again within five seconds

✅ **Holds.** Tapping Feed and Food again within 5 s showed a notice card in place of Today, reading "Food" over "Already logged at 2:15 PM", the first feed's time. About 2 s later on the stepped clock, the third step's screens show the notice gone. Today is back and reads "1 feed, 0 pee, 0 poop, &lt;1m sleep", so it still counts 1 feed.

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

- a fresh US install with a Food feed logged from the Feed sheet at 2:15 PM
- a second Feed → Food tap a few seconds later, which was refused as a repeat

**Steps** (22)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,711">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 264,322<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 264,322">

7. after: click at 788,711<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 788,711">

8. after: click at 918,711<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 918,711">

9. after: click at 918,711<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 918,711">

10. after: click at 918,711<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 918,711">

11. 👁 watched, 0.6 s after click at 160,575<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 160,575">

12. 👁 watched, 1.2 s after click at 160,575<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.2 s after click at 160,575">

13. 👁 watched, 1.7 s after click at 160,575<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.7 s after click at 160,575">

14. 👁 watched, 2.2 s after click at 160,575<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.2 s after click at 160,575">

15. 👁 watched, 2.6 s after click at 160,575<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.6 s after click at 160,575">

16. 👁 watched, click at 918,711<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, click at 918,711">

17. 👁 watched, 0.7 s after click at 918,711<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 0.7 s after click at 918,711">

18. 👁 watched, 1.2 s after click at 918,711<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 1.2 s after click at 918,711">

19. 👁 watched, click at 918,711<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, click at 918,711">

20. 👁 watched, 0.6 s after click at 918,711<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 0.6 s after click at 918,711">

21. 👁 watched, 1.2 s after click at 918,711<br>
   <img src="step-21.png" width="512" alt="step 21: 👁 watched, 1.2 s after click at 918,711">

22. 👁 watched, 1.7 s after click at 918,711<br>
   <img src="step-22.png" width="512" alt="step 22: 👁 watched, 1.7 s after click at 918,711">

**The screen it ended on**, after: click at 160,575

<img src="final.png" width="512" alt="the same feed again within five seconds: the final screen">
