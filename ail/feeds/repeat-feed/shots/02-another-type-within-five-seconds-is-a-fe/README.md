# RepeatFeed · another type within five seconds is a feed of its own

✅ **Holds.** After Feed › Food and then Feed again about 1.7 s later (stepped clock, 0.85 s a step) › Just the time, Today shows no notice. It reads "2 feeds, 0 pee, 0 poop, &lt;1m sleep", and Last fed shows "just now" at 2:17 PM. The only other message is the phone's own "Couldn't save" sync icon, which the harness notes is about having no Play services. It is not the repeat-feed notice.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: another type within five seconds is a feed of its own
Given Food logged from the Feed sheet a moment ago
When the parent taps Feed again within five seconds of the first tap on Feed, and taps Just the time
Then no notice shows, and Today counts 2 feeds
```

**Test data**

- a Food feed then a Just-the-time feed, both logged at 2:17 PM, about 1.7 s apart, on a fresh US install

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 364,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 364,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,552<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,552">

6. after: click at 159,576<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,576">

7. after: click at 85,552<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 85,552">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="another type within five seconds is a feed of its own: the final screen">
