# StatisticsScreen · changing the range

✅ **Holds.** The range menu offered Last 7 days, Last 30 days, Last 90 days, All days and "Choose dates…". Picking Last 7 days made the range read "Last 7 days", spoken with 14 to 20 December and "3 of 7 days logged". With All days chosen, TalkBack now reads "All days, 18 December to 20 December · button" with no days-logged count. Logging began 17 Dec, a day left out as partial, so 18 Dec is the first counted day and 20 Dec is yesterday.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: changing the range
Given the same four days
When the parent taps the range, then Last 7 days
Then the menu offered Last 7 days, Last 30 days, Last 90 days, All days and "Choose dates…"
And the range reads "Last 7 days", spoken with its first and last day and "3 of 7 days logged"
And All days is spoken with the first counted day and yesterday, and no days-logged count
```

**Test data**

- typed “feed 4d 08:00; bottle 4d 11:00; pee+poo…”
- on each of the four days 17–20 Dec: a feed at 08:00, a bottle at 11:00, a pee diaper at 09:00 (pee+poop on 17 and 19 Dec) and a sleep from 12:00 to 13:30, with today Mon 21 Dec

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 640,526<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 640,526">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: click at 246,26<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 246,26">

5. after: click at 86,78<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 86,78">

6. after: click at 105,124<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 105,124">

7. after: click at 86,78<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 86,78">

**The screen it ended on**, after: click at 93,242

<img src="final.png" width="512" alt="changing the range: the final screen">
