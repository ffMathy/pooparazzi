# HistoryScreen · stepping back to yesterday

✅ **Holds.** Previous day showed yesterday: "Yesterday · Sat 19 Dec", "1h 00m" sleep, the row "Sleep · 1h 00m" over "1:00 PM – 2:00 PM", and Previous day disabled. I didn't record what was read aloud for that row, so this rests on my turn-5 judgement, not on a screen I can see now. After Next day, the screen now reads "Today · Sun 20 Dec" and "Nothing logged on this day.". The screen-reader list shows "Previous day · button" with no 'disabled', so it can be tapped, while "Next day · button, disabled".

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
- a new US install with one sleep logged yesterday (Sat 19 Dec) from 13:00 to 14:00, nothing before it

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 1d 13:00 to 1d 14:00” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 1d 13:00 to 1d 14:00” at 640,526">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: click at 204,27<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 204,27">

5. after: click at 36,78<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 36,78">

**The screen it ended on**, after: click at 283,78

<img src="final.png" width="512" alt="stepping back to yesterday: the final screen">
