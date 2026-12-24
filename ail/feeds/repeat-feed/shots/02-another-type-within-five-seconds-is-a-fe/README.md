# RepeatFeed · another type within five seconds is a feed of its own

✅ **Holds.** After Food was logged, Feed was tapped again about 3.4 s after the first tap (stepped clock) and Just the time was chosen. No "Already logged at" notice showed on any watched screen or shows now: Today stays in its place and reads "2 feeds", and the screen reader list says "Today: 2 feeds".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: another type within five seconds is a feed of its own
Given Food logged from the Feed sheet a moment ago
When the parent taps Feed again within five seconds of the first tap on Feed, and taps Just the time
Then no notice shows, and Today counts 2 feeds
```

**Test data**

- a fresh US install with baby setup and welcome tour skipped
- a Food feed logged from the Feed sheet at 2:01 AM
- a Just the time feed logged from the Feed sheet at 2:01 AM, its sheet opened about 3.4 s after the first

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 359,712">

3. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 359,712">

4. 👁 watched, click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 160,429">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: click at 288,23<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,23">

7. after: click at 710,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 710,712">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

9. after: click at 830,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 830,712">

10. after: wait 1 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1 s">

11. 👁 watched, 0.6 s after click at 160,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after click at 160,641">

12. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 160,641">

13. 👁 watched, 1.6 s after click at 160,641<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 1.6 s after click at 160,641">

14. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 2.1 s after click at 160,641">

15. 👁 watched, 2.6 s after click at 160,641<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 2.6 s after click at 160,641">

16. 👁 watched, 3.1 s after click at 160,641<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 3.1 s after click at 160,641">

**The screen it ended on**, after: click at 160,641

<img src="final.png" width="512" alt="another type within five seconds is a feed of its own: the final screen">
