# HistoryScreen · stepping back to yesterday

✅ **Holds.** After Previous day, the day read "Yesterday · Tue 22 Dec", the counts "1h 00m" sleep, and the list "Sleep · 1h 00m" over "1:00 PM – 2:00 PM", spoken "Sleep, 1 hour, 1:00 PM to 2:00 PM", with Previous day disabled. After Next day, the day reads "Today · Wed 23 Dec" again, the list "Nothing logged on this day.", and Previous day is bright and read as "Previous day · button" (not disabled), while Next day is disabled.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: stepping back to yesterday
Given a sleep yesterday from 1:00 PM to 2:00 PM, and nothing before it
When the parent taps Previous day
Then the day reads "Yesterday ·" and yesterday's short date, and the counts "1h 00m" sleep
And the list reads "Sleep · 1h 00m" over "1:00 PM – 2:00 PM", spoken "Sleep, 1 hour, 1:00 PM to 2:00 PM"
And Previous day can't be tapped
When the parent taps Next day
Then the day reads "Today ·" and today's short date again, its list "Nothing logged on this day.", and Previous day can be tapped
```

**Test data**

- typed “sleep 1d 13:00 to 1d 14:00”
- a new US install with one sleep logged yesterday, Tue 22 Dec, 1:00 PM to 2:00 PM, and nothing before it

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 1d 13:00 to 1d 14:00” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 1d 13:00 to 1d 14:00” at 630,490">

3. 👁 watched, 3.2 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.2 s after click at 359,712">

4. 👁 watched, 6.2 s after click at 359,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.2 s after click at 359,712">

5. 👁 watched, click at 204,27<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 204,27">

6. after: click at 359,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 359,712">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

8. 👁 watched, 0.6 s after click at 35,78<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 35,78">

9. 👁 watched, 1.1 s after click at 35,78<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 35,78">

10. 👁 watched, scroll down at 500,150<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, scroll down at 500,150">

11. after: click at 35,78<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 35,78">

12. 👁 watched, 1.1 s after click at 283,78<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 1.1 s after click at 283,78">

13. 👁 watched, 2.1 s after click at 283,78<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 2.1 s after click at 283,78">

**The screen it ended on**, after: click at 283,78

<img src="final.png" width="512" alt="stepping back to yesterday: the final screen">
