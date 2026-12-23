# DiaperWhileAsleep · the Diaper sheet says the sleep will end

✅ **Holds.** With a sleep running since 12:49 PM (Home behind the sheet reads "Asleep 20m"), tapping Diaper opened the Diaper sheet at 1:09 PM, and it reads "Woke up will be logged too" directly under the −15m/−10m/−5m/+5m nudges.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Diaper sheet says the sleep will end
Given a sleep that started 20 minutes ago
When the parent taps Diaper
Then the Diaper sheet reads "Woke up will be logged too" under the nudges
```

**Test data**

- typed “sleep 20m to now”
- a running sleep that started 20 minutes ago (12:49 PM, now 1:09 PM), logged through the Logs box as "sleep 20m to now" on a new US install

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m to now” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m to now” at 630,496">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: wait 3 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 3 s">

5. 👁 watched, 2.1 s after click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 2.1 s after click at 359,712">

6. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 4.1 s after click at 359,712">

7. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 6.1 s after click at 359,712">

8. 👁 watched, 8.2 s after click at 359,712<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 8.2 s after click at 359,712">

9. 👁 watched, click at 233,553<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, click at 233,553">

10. 👁 watched, 1.1 s after click at 233,553<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.1 s after click at 233,553">

11. 👁 watched, 2.1 s after click at 233,553<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 233,553">

12. 👁 watched, 3.1 s after click at 233,553<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 3.1 s after click at 233,553">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="the Diaper sheet says the sleep will end: the final screen">
