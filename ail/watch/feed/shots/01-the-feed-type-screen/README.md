# WatchFeed · the feed type screen

✅ **Holds.** Tapping Main's Feed row at 10:19 PM opened Feed type, titled "Feed · 10:19 PM", over Breast, Bottle, Food and Just the time (all four seen in that order after scrolling). Just after it opened, all four were read as "button, disabled", and a tap on Food within the half second (clock slowed to 0.3 s a step) was ignored: Feed type stayed open and nothing was logged. Afterwards all four read as plain "button", enabled.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the feed type screen
Given the watch's Main
When the parent taps the Feed row
Then Feed type reads "Feed · " and the time of the tap, over Breast, Bottle, Food and Just the time
And for half a second none of them can be tapped
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 840,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 840,712">

3. after: click at 227,270<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,270">

4. 👁 watched, 0.6 s after click at 227,484<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 0.6 s after click at 227,484">

5. 👁 watched, 1.1 s after click at 227,484<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 227,484">

6. 👁 watched, 1.6 s after click at 227,484<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.6 s after click at 227,484">

7. 👁 watched, scroll down at 227,376<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, scroll down at 227,376">

8. 👁 watched, 0.6 s after scroll down at 227,376<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after scroll down at 227,376">

9. 👁 watched, 1.1 s after scroll down at 227,376<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after scroll down at 227,376">

10. 👁 watched, 1.6 s after scroll down at 227,376<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after scroll down at 227,376">

11. 👁 watched, 2.1 s after scroll down at 227,376<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after scroll down at 227,376">

**The screen it ended on**, after: click at 227,484

<img src="final.png" width="512" alt="the feed type screen: the final screen">
