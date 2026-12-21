# RepeatFeed · the same feed again within five seconds

❌ **Does not hold.** After the second Food tap from the Feed sheet (opened about 2 s and tapped about 3.4 s after the first Food log at 6:05 AM, on the stepped clock), no notice reading "Food" over "Already logged at 6:05 AM" ever showed on any watched screen. Today reads "2 feeds" ("Today: 2 feeds, 0 pee, 0 poop…"), where the scenario says Today still counts 1 feed.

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

- a fresh US install, onboarding skipped, with Food logged from the Feed sheet at 6:05 AM and then Food logged again from the Feed sheet seconds later

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: click at 787,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 787,712">

7. after: click at 918,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 918,712">

8. after: click at 918,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 918,712">

9. 👁 watched, 0.6 s after click at 98,575<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 98,575">

10. 👁 watched, 1.1 s after click at 98,575<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 98,575">

11. 👁 watched, 1.6 s after click at 98,575<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 98,575">

12. 👁 watched, 2.1 s after click at 98,575<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 98,575">

13. 👁 watched, 2.6 s after click at 98,575<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.6 s after click at 98,575">

14. 👁 watched, 3.1 s after click at 98,575<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 98,575">

**The screen it ended on**, after: click at 98,575

<img src="final.png" width="512" alt="the same feed again within five seconds: the final screen">
