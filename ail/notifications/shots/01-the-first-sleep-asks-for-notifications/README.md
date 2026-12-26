# Notifications · the first sleep asks for notifications

✅ **Holds.** On a new install, tapping Start sleep brought up the system dialog "Allow Pooparazzi to send you notifications?". After tapping Allow, the shade shows "Asleep" over "&lt;1m · since 2:00 PM" (the sleep started at 2:00 PM), with a "Woke up" button.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the first sleep asks for notifications
Given a new install, where notifications have never been allowed
When the parent taps Start sleep
Then the system asks whether to allow the app's notifications
And when the parent allows them, the shade shows "Asleep" over how long in clock minutes ("<1m" within the start's minute) "· since" the sleep's start, with Woke up
```

**Test data**

- a fresh US install with onboarding skipped
- a running sleep started on Home at 2:00 PM

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,23">

5. after: click at 160,641<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 160,641">

6. after: click at 159,378<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,378">

7. after: click at 258,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 258,712">

**The screen it ended on**, after: click at 286,114

<img src="final.png" width="512" alt="the first sleep asks for notifications: the final screen">
