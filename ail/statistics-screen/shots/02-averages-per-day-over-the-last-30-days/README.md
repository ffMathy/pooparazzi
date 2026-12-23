# StatisticsScreen · averages per day over the last 30 days

✅ **Holds.** The range reads "Last 30 days", spoken "Last 30 days, 23 November to 22 December, 3 of 30 days logged". Feeds reads 2.0, Pee 1.0, Poop 0.3 and Sleep 1h 30m, spoken "Feeds. Last 30 days: 2.0 a day.", "Pee. Last 30 days: 1.0 a day.", "Poop. Last 30 days: 0.3 a day." and likewise for Sleep. The footnote begins "Averages count whole days up to yesterday." The range, Feeds and Pee as shown, and the spoken Sleep row, were seen on earlier screens before scrolling.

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

- typed “feed 4d 08:00; pee+poop 4d 09:00; bottl…”
- A new US install, with the phone's date at Wed 23 Dec
- On each of 19, 20, 21 and 22 Dec: a feed at 8:00 AM, a bottle at 11:00 AM and a sleep from 12:00 PM to 1:30 PM
- Diapers at 9:00 AM: pee and poop on 19 and 21 Dec, pee only on 20 and 22 Dec

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; pee+poop 4d 09:00; bottl…” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; pee+poop 4d 09:00; bottl…” at 630,490">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. after: click at 247,27<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 247,27">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

6. after: scroll down at 640,140<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 640,140">

**The screen it ended on**, after: scroll down at 160,450

<img src="final.png" width="512" alt="averages per day over the last 30 days: the final screen">
