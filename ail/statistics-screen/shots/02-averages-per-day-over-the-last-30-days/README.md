# StatisticsScreen · averages per day over the last 30 days

✅ **Holds.** Statistics opened from Home. The range chip reads "Last 30 days" with 20 Nov – 19 Dec and "3 of 30 days logged" under it; the screen reader reads it "Last 30 days, 20 November to 19 December, 3 of 30 days logged". Feeds reads 2.0, Pee 1.0, Poop 0.3 and Sleep 1h 30m. They are read "Feeds. Last 30 days: 2.0 a day.", "Pee. Last 30 days: 1.0 a day.", "Poop. Last 30 days: 0.3 a day." and "Sleep. Last 30 days: 1 hour 30 minutes a day.". The footnote begins "Averages count whole days up to yesterday.": it shows at the bottom of the screen and is read in full.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: averages per day over the last 30 days
Given on each of the last four days a feed at 8:00 AM, a Bottle at 11:00 AM, a pee diaper at 9:00 AM (with Poop too four and two days ago) and a sleep from 12:00 PM to 1:30 PM
When the parent opens Statistics
Then the range reads "Last 30 days", spoken with its first and last day and "3 of 30 days logged"
And Feeds reads "2.0", Pee "1.0", Poop "0.3" and Sleep "1h 30m", spoken "Feeds. Last 30 days: 2.0 a day." and so on
And the footnote begins "Averages count whole days up to yesterday."
```

**Test data**

- typed “feed 4d 08:00; bottle 4d 11:00; pee+poo…”
- 4 days of logs, Wed 16 to Sat 19 Dec: each day a feed at 08:00, a bottle at 11:00, a pee at 09:00 (pee+poop on 16 and 18 Dec) and a sleep from 12:00 to 13:30; today was Sun 20 Dec

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 640,519">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: click at 246,27<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 246,27">

**The screen it ended on**, after: wait 1 s

<img src="final.png" width="512" alt="averages per day over the last 30 days: the final screen">
