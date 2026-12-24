# WakeUp · waking up

✅ **Holds.** After tapping Woke up at 1:43 AM on a sleep started at 1:23 AM, the receipt read "Woke up" over "1:43 AM · Slept 20m", with Undo. It offered the nudges −15m, −10m, −5m and +5m, with +5m dimmed and reported as disabled by the screen reader. With the receipt closed by Done, the sleep button reads "Start sleep" and Home reads "Awake", "&lt;1m · 1:43 AM", which is the time of waking.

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
- a running sleep that started 20 minutes ago (1:23 AM, with the phone's time at 1:43 AM), on a new US install
- that sleep ended with Woke up at 1:43 AM

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 640,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 640,490">

3. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, click at 160,641<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 160,641">

6. 👁 watched, 1.1 s after click at 160,641<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 160,641">

7. 👁 watched, 2.1 s after click at 160,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 160,641">

8. 👁 watched, scroll down at 640,130<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, scroll down at 640,130">

9. after: click at 359,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 359,712">

10. 👁 watched, 1.1 s after click at 234,647<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 234,647">

11. 👁 watched, 2.1 s after click at 234,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 234,647">

**The screen it ended on**, after: click at 234,647

<img src="final.png" width="512" alt="waking up: the final screen">
