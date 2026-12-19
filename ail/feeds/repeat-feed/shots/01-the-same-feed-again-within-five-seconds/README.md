# RepeatFeed · the same feed again within five seconds

❌ **Does not hold.** After Feed &gt; Food a second time, within five seconds of the first Food, no notice appeared on any of the 7 watched screens or the current one. The Today row still shows and reads "2 feeds"; TalkBack reads "Today: 2 feeds, 0 pee, 0 poop". The spec says a notice reading "Food" over "Already logged at 8:11 PM" should show in place of Today, and Today should still count 1 feed.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the same feed again within five seconds
Given Food logged from the Feed sheet a moment ago
When the parent logs Food again from the Feed sheet, within five seconds of the first
Then the notice reads "Food" over "Already logged at" the first feed's time
And Today still counts 1 feed
And two seconds later the notice is gone
```

**Test data**

- a fresh US install (New: US, stepped clock) with one Food feed logged from the Feed sheet at 8:11 PM, then Food logged again from the Feed sheet straight after

**Steps** (20)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 264,338<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 264,338">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 159,575<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,575">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 264,322<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 264,322">

7. after: click at 788,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 788,712">

8. after: click at 364,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 364,712">

9. after: click at 159,429<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,429">

10. after: click at 288,22<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 288,22">

11. after: click at 85,553<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 85,553">

12. after: click at 159,575<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 159,575">

13. after: click at 85,553<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 85,553">

14. 👁 watched, 0.7 s after click at 159,575<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 0.7 s after click at 159,575">

15. 👁 watched, 1.2 s after click at 159,575<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.2 s after click at 159,575">

16. 👁 watched, 1.7 s after click at 159,575<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 1.7 s after click at 159,575">

17. 👁 watched, 2.2 s after click at 159,575<br>
   <img src="step-17.png" width="512" alt="step 17: 👁 watched, 2.2 s after click at 159,575">

18. 👁 watched, 2.7 s after click at 159,575<br>
   <img src="step-18.png" width="512" alt="step 18: 👁 watched, 2.7 s after click at 159,575">

19. 👁 watched, 3.2 s after click at 159,575<br>
   <img src="step-19.png" width="512" alt="step 19: 👁 watched, 3.2 s after click at 159,575">

20. 👁 watched, 3.7 s after click at 159,575<br>
   <img src="step-20.png" width="512" alt="step 20: 👁 watched, 3.7 s after click at 159,575">

**The screen it ended on**, after: click at 159,575

<img src="final.png" width="512" alt="the same feed again within five seconds: the final screen">
