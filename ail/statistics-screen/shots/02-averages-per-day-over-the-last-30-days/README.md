# StatisticsScreen · averages per day over the last 30 days

✅ **Holds.** With the four days logged, Statistics showed the range "Last 30 days", spoken with its first and last day and "3 of 30 days logged". Feeds read "2.0", Pee "1.0", Poop "0.3" and Sleep "1h 30m", with spoken lines in the form "Feeds. Last 30 days: 2.0 a day."; Sleep is spoken "Sleep. Last 30 days: 1 hour 30 minutes a day." The footnote on screen begins "Averages count whole days up to yesterday." The range, Feeds and Pee were seen on the earlier screens, before scrolling down; Poop, Sleep and the footnote are on the screen now.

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
- 22 Dec (four days ago): feed 8:00 AM, pee + poop diaper 9:00 AM, Bottle 11:00 AM, sleep 12:00 PM to 1:30 PM
- 23 Dec (three days ago): feed 8:00 AM, pee diaper 9:00 AM, Bottle 11:00 AM, sleep 12:00 PM to 1:30 PM
- 24 Dec (two days ago): feed 8:00 AM, pee + poop diaper 9:00 AM, Bottle 11:00 AM, sleep 12:00 PM to 1:30 PM
- 25 Dec (yesterday): feed 8:00 AM, pee diaper 9:00 AM, Bottle 11:00 AM, sleep 12:00 PM to 1:30 PM

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 630,496<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed 4d 08:00; bottle 4d 11:00; pee+poo…” at 630,496">

3. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.6 s after click at 359,712">

4. 👁 watched, click at 247,27<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 247,27">

5. 👁 watched, 1.1 s after click at 247,27<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 247,27">

6. 👁 watched, scroll down at 160,500<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, scroll down at 160,500">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

**The screen it ended on**, after: scroll down at 640,120

<img src="final.png" width="512" alt="averages per day over the last 30 days: the final screen">
