# HistoryScreen · today's entries, newest first

✅ **Holds.** History's list shows "Pee" over "6:00 AM", above "Feed" over "5:59 AM". TalkBack reads them as "Pee, 6:00 AM · button" then "Feed, 5:59 AM · button". The counts read "1" "feed" and "1" "pee".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: today's entries, newest first
Given a feed logged now with Just the time, then a pee diaper logged now on Home
When the parent opens History
Then the list reads "Pee" over "Feed", each with its time, spoken "Pee," and "Feed," then the time
And the counts read "1" "feed" and "1" "pee"
```

**Test data**

- a feed logged on Home with Just the time (5:59 AM)
- then a pee diaper logged on Home (6:00 AM); a sleep started by mistake was undone

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 26,26<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 26,26">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. after: click at 233,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 233,553">

6. after: click at 87,565<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 87,565">

7. after: click at 233,647<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 233,647">

8. after: click at 265,539<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 265,539">

**The screen it ended on**, after: click at 204,26

<img src="final.png" width="512" alt="today's entries, newest first: the final screen">
