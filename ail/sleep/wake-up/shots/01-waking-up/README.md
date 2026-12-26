# WakeUp · waking up

✅ **Holds.** After one tap on Woke up, the receipt reads "Woke up" over "2:23 PM · Slept 21m", with Undo. The sleep was logged from 2:02 PM and the time was 2:23 PM at the tap, so 21m is correct in clock minutes. It offers −15m, −10m, −5m and +5m; +5m is dimmed and the screen reader list says "5 minutes later · button, disabled". The screen reader list, scrolled earlier, read the sleep button as "Start sleep · Awake since 2:23 PM · button", and Home behind the receipt reads "Awake", "&lt;1m · 2:23 PM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: waking up
Given a sleep that started 20 minutes ago
When the parent taps Woke up
Then the receipt reads "Woke up" over the time now and how long the baby slept in clock minutes ("Slept 20m" from 4:20 PM to 4:40 PM), with Undo
And it offers the nudges −15m, −10m, −5m and +5m, of which +5m can't be tapped
And the sleep button reads "Start sleep"
And Home reads "Awake" since the time now
```

**Test data**

- typed “sleep 20m to now”
- a running sleep started 20 minutes before the app was opened (Sat 26 Dec, 2:02 PM), logged on a new US install
- that sleep ended with Woke up at 2:23 PM

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,489">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 160,429<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,429">

5. after: click at 26,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 26,27">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. after: click at 160,641<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 160,641">

8. after: scroll down at 630,130<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll down at 630,130">

9. after: scroll up at 630,130<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll up at 630,130">

**The screen it ended on**, after: scroll down at 630,130

<img src="final.png" width="512" alt="waking up: the final screen">
