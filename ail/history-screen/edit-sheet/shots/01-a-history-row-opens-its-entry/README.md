# EditSheet · a History row opens its entry

✅ **Holds.** Tapping the sleep row on yesterday opened "Edit sleep" with Delete, on "Yesterday · Thu 24 Dec" (the phone's now is Fri 25 Dec). Fell asleep reads "Yesterday" and 1:00 PM, Woke up reads "Yesterday" and 2:00 PM, each with −5m, −1m, +1m and +5m. Below them it reads "Duration 1h 00m", then Cancel and Save.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a History row opens its entry
Given a sleep yesterday from 1:00 PM to 2:00 PM
When the parent taps its row on yesterday
Then "Edit sleep" opens with Delete, on "Yesterday ·" and yesterday's short date
And Fell asleep reads "Yesterday" and 1:00 PM, Woke up "Yesterday" and 2:00 PM, each with −5m, −1m, +1m and +5m
And it reads "Duration 1h 00m", then Cancel and Save
```

**Test data**

- typed “sleep 1d 13:00 to 1d 14:00”
- a sleep yesterday (Thu 24 Dec) from 1:00 PM to 2:00 PM, logged on a newly installed US phone

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 1d 13:00 to 1d 14:00” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 1d 13:00 to 1d 14:00” at 630,490">

3. 👁 watched, 4.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 4.1 s after click at 359,712">

4. 👁 watched, click at 204,27<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 204,27">

5. 👁 watched, 1.1 s after click at 204,27<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 204,27">

6. 👁 watched, click at 36,79<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 36,79">

7. 👁 watched, 1.1 s after click at 36,79<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 36,79">

8. 👁 watched, click at 160,298<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 160,298">

9. 👁 watched, 1.1 s after click at 160,298<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 160,298">

10. 👁 watched, 2.1 s after click at 160,298<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 160,298">

**The screen it ended on**, after: click at 359,712

<img src="final.png" width="512" alt="a History row opens its entry: the final screen">
