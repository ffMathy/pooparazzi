# HistoryScreen · today's entries, newest first

✅ **Holds.** History lists "Pee" (3:20 AM) above "Feed" (3:20 AM), and TalkBack reads them as "Pee, 3:20 AM" and "Feed, 3:20 AM". The counts read "1" "feed" and "1" "pee", with 0 poop and &lt;1m sleep.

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

- a fresh US install with a feed logged now (Just the time) and then a pee diaper logged now on Home

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 363,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 363,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 288,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 288,22">

5. after: click at 85,553<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 85,553">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. after: click at 233,553<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 233,553">

8. after: click at 86,565<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 86,565">

9. after: click at 233,647<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 233,647">

**The screen it ended on**, after: click at 204,26

<img src="final.png" width="512" alt="today's entries, newest first: the final screen">
