# NotificationSettings · notifications not allowed yet

✅ **Holds.** After a new US install with its first run skipped, Settings shows the Notifications row reading "Notifications are off" over "Turn them on to see a running sleep outside the app". Under "What comes next", the rows "Next feed", "Next poop" and "Next sleep and wake-up" each read "Off". Under them is the hint "What Home expects next, as a silent notification while the app is closed. Tap one to turn it on or off in Android's notification settings."

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: notifications not allowed yet
Given a new install that has not been allowed to notify, its first run skipped
When the parent opens Settings
Then Notifications reads "Notifications are off" over "Turn them on to see a running sleep outside the app"
And under "What comes next" the rows "Next feed", "Next poop" and "Next sleep and wake-up" each read "Off"
And under them "What Home expects next, as a silent notification while the app is closed. Tap one to turn it on or off in Android's notification settings."
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. 👁 watched, 0.6 s after click at 289,27<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 0.6 s after click at 289,27">

6. 👁 watched, 1.1 s after click at 289,27<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 289,27">

7. 👁 watched, 1.6 s after click at 289,27<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.6 s after click at 289,27">

8. 👁 watched, scroll down at 160,500<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, scroll down at 160,500">

**The screen it ended on**, after: click at 289,27

<img src="final.png" width="512" alt="notifications not allowed yet: the final screen">
