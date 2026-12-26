# EditSheet · a History row opens its entry

✅ **Holds.** Tapping the sleep row on yesterday opened "Edit sleep" with Delete, on "Yesterday · Fri 25 Dec". Fell asleep reads "Yesterday" and 1:00 PM, Woke up reads "Yesterday" and 2:00 PM, and each has −5m, −1m, +1m and +5m. Below them it reads "Duration 1h 00m", then Cancel and Save.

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
- a sleep yesterday (Fri 25 Dec) from 1:00 PM to 2:00 PM, on a newly installed app in the US region

**Steps** (16)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 1d 13:00 to 1d 14:00” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 1d 13:00 to 1d 14:00” at 630,490">

3. 👁 watched, 3.1 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.1 s after click at 359,712">

4. 👁 watched, 6.1 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 359,712">

5. 👁 watched, click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 359,712">

6. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 3.2 s after click at 359,712">

7. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 6.2 s after click at 359,712">

8. 👁 watched, click at 204,26<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 204,26">

9. after: click at 359,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 359,712">

10. 👁 watched, 0.6 s after click at 36,78<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 0.6 s after click at 36,78">

11. 👁 watched, 1.1 s after click at 36,78<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 1.1 s after click at 36,78">

12. 👁 watched, click at 160,298<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, click at 160,298">

13. 👁 watched, 0.6 s after click at 160,298<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after click at 160,298">

14. 👁 watched, 1.1 s after click at 160,298<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after click at 160,298">

15. 👁 watched, 1.6 s after click at 160,298<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 1.6 s after click at 160,298">

16. 👁 watched, 2.3 s after click at 160,298<br>
   <img src="step-16.png" width="512" alt="step 16: 👁 watched, 2.3 s after click at 160,298">

**The screen it ended on**, after: click at 36,78

<img src="final.png" width="512" alt="a History row opens its entry: the final screen">
