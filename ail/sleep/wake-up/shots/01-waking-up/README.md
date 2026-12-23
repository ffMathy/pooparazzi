# WakeUp · waking up

✅ **Holds.** After tapping Woke up once, the receipt read "Woke up" over "12:31 PM · Slept 20m" (sleep started 12:11 PM), with Undo and the nudges −15m, −10m, −5m and +5m; +5m was dimmed and the screen reader list gave it as "button, disabled". With the receipt closed by Done, the sleep button reads "Start sleep" and Home reads "Awake", "&lt;1m · 12:31 PM" ("Awake less than a minute, since 12:31 PM").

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
- a running sleep started 20 minutes ago (Wed 23 Dec 12:11 PM), logged on a new US install, then ended with Woke up at 12:31 PM

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,496">

3. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 359,712">

4. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.2 s after click at 359,712">

5. 👁 watched, click at 159,641<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 159,641">

6. 👁 watched, 1.1 s after click at 159,641<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 159,641">

7. 👁 watched, 2.1 s after click at 159,641<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 2.1 s after click at 159,641">

8. 👁 watched, scroll down at 640,120<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, scroll down at 640,120">

9. after: click at 359,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 359,712">

10. 👁 watched, 1.1 s after click at 233,647<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 233,647">

11. 👁 watched, 2.1 s after click at 233,647<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 233,647">

**The screen it ended on**, after: click at 233,647

<img src="final.png" width="512" alt="waking up: the final screen">
