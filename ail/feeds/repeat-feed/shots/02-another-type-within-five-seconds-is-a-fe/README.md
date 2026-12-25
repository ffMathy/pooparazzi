# RepeatFeed · another type within five seconds is a feed of its own

✅ **Holds.** After Food was logged and Feed was tapped again about 3.4-4.3 s of phone time later, tapping Just the time closed the sheet with no notice: Today stayed in its place on every watched screen and reads "2 feeds" (screen reader: "Today: 2 feeds, 0 pee, 0 poop"). Last fed shows "just now", 11:00 PM, with no type.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: another type within five seconds is a feed of its own
Given Food logged from the Feed sheet a moment ago
When the parent taps Feed again within five seconds of the first tap on Feed, and taps Just the time
Then no notice shows, and Today counts 2 feeds
```

**Test data**

- a fresh US app with onboarding and the welcome tour skipped, 0 feeds
- a Food feed logged from the Feed sheet at 11:00 PM
- a Just the time feed logged from the Feed sheet at 11:00 PM, its sheet opened within 5 s of the first

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 711,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 711,712">

6. after: click at 830,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 830,712">

7. after: click at 830,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 830,712">

8. after: click at 830,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 830,712">

9. 👁 watched, 0.6 s after click at 160,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 0.6 s after click at 160,641">

10. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 160,641">

11. 👁 watched, 1.6 s after click at 160,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.6 s after click at 160,641">

12. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.1 s after click at 160,641">

13. 👁 watched, 2.6 s after click at 160,641<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.6 s after click at 160,641">

14. 👁 watched, 3.1 s after click at 160,641<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.1 s after click at 160,641">

**The screen it ended on**, after: click at 160,641

<img src="final.png" width="512" alt="another type within five seconds is a feed of its own: the final screen">
