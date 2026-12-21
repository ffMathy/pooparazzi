# HistoryScreen · stepping back to yesterday

✅ **Holds.** Previous day showed "Yesterday · Sun 20 Dec" with "1h 00m" sleep. Its list read "Sleep · 1h 00m" over "1:00 PM – 2:00 PM", spoken "Sleep, 1 hour, 1:00 PM to 2:00 PM", and Previous day was disabled there. After Next day the day reads "Today · Mon 21 Dec" and the list reads "Nothing logged on this day." TalkBack reads "Previous day · button" (not disabled), so it can be tapped.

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
- a fresh US install with one sleep logged on Sun 20 Dec, 13:00 to 14:00, and nothing else

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 1d 13:00 to 1d 14:00” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 1d 13:00 to 1d 14:00” at 640,519">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “sleep 1d 13:00 to 1d 14:00” at 640,526<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 1d 13:00 to 1d 14:00” at 640,526">

5. after: click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,712">

6. after: click at 204,26<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 204,26">

7. after: click at 36,78<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 36,78">

8. after: scroll down at 640,150<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll down at 640,150">

**The screen it ended on**, after: click at 283,78

<img src="final.png" width="512" alt="stepping back to yesterday: the final screen">
