# StatisticsScreen · averages per day over the last 30 days

✅ **Holds.** The range reads "Last 30 days" and is spoken "Last 30 days, 24 November to 23 December, 3 of 30 days logged". Feeds reads "2.0", Pee "1.0", Poop "0.3" and Sleep "1h 30m", spoken "Feeds. Last 30 days: 2.0 a day.", "Pee. Last 30 days: 1.0 a day.", "Poop. Last 30 days: 0.3 a day.", with Sleep's spoken line seen when the TalkBack list was scrolled. The footnote, seen in full when scrolled down, begins "Averages count whole days up to yesterday."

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

- typed “feed 4d 08:00; feed 3d 08:00; feed 2d 0…”
- a new US install, with the phone's time at Thu 24 Dec 11:28
- a feed at 08:00 and a bottle at 11:00 on each of 20, 21, 22 and 23 December
- a pee diaper at 09:00 on each of those days, with poop too on 20 and 22 December
- a sleep from 12:00 to 13:30 on each of those days

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; feed 3d 08:00; feed 2d 0…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; feed 3d 08:00; feed 2d 0…” at 630,496">

3. after: click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 359,712">

4. 👁 watched, 1.1 s after click at 247,27<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 247,27">

5. 👁 watched, scroll down at 160,500<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, scroll down at 160,500">

6. after: click at 247,27<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 247,27">

7. after: scroll down at 650,130<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll down at 650,130">

**The screen it ended on**, after: scroll up at 160,400

<img src="final.png" width="512" alt="averages per day over the last 30 days: the final screen">
