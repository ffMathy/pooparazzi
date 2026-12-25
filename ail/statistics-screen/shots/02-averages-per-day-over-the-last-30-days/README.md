# StatisticsScreen · averages per day over the last 30 days

✅ **Holds.** With the four days logged, Statistics opened on "Last 30 days", spoken "Last 30 days, 25 November to 24 December, 3 of 30 days logged". Feeds read 2.0, Pee 1.0, Poop 0.3 and Sleep 1h 30m, spoken "Feeds. Last 30 days: 2.0 a day.", "Pee. Last 30 days: 1.0 a day.", "Poop. Last 30 days: 0.3 a day." and "Sleep. Last 30 days: 1 hour 30 minutes a day." The footnote on screen begins "Averages count whole days up to yesterday."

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
- On each of 21 to 24 December (now Fri 25 Dec 03:15): a feed at 8:00 AM, a Bottle at 11:00 AM and a sleep from 12:00 PM to 1:30 PM
- Pee + poop diapers at 9:00 AM four and two days ago (21 and 23 December)
- Pee diapers at 9:00 AM three days ago and one day ago (22 and 24 December)

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 630,489<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 630,489">

3. 👁 watched, 3.7 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.7 s after click at 359,712">

4. 👁 watched, click at 247,27<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 247,27">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. after: scroll down at 640,130<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 640,130">

7. after: scroll up at 640,130<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll up at 640,130">

8. after: scroll up at 640,130<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll up at 640,130">

**The screen it ended on**, after: scroll down at 160,450

<img src="final.png" width="512" alt="averages per day over the last 30 days: the final screen">
