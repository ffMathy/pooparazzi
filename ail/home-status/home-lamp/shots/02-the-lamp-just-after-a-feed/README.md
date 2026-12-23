# HomeLamp · the Lamp just after a feed

✅ **Holds.** Right after logging a feed with Just the time at 7:33 PM, the Lamp reads "Last fed" over "just now" and "7:33 PM", and the screen reader list says "Last feed, just now, at 7:33 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Lamp just after a feed
Given a feed logged now with Just the time
Then the Lamp reads "Last fed" over the clock minutes since the feed ("just now" within its minute) and the feed's time
And it is spoken "Last feed, just now, at" the feed's time
```

**Test data**

- a feed logged with Just the time at 7:32 PM (the minute turned before the Lamp was seen)
- a feed logged now with Just the time at 7:33 PM, with the phone's clock stepped

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 85,553<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 85,553">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 159,641">

5. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 159,641">

6. 👁 watched, click at 710,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 710,712">

7. after: click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,641">

8. after: click at 830,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 830,712">

9. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 159,641">

10. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 159,641">

11. 👁 watched, 3.1 s after click at 159,641<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 3.1 s after click at 159,641">

**The screen it ended on**, after: click at 159,641

<img src="final.png" width="512" alt="the Lamp just after a feed: the final screen">
