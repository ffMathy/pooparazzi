# HistoryScreen · today's entries, newest first

✅ **Holds.** History's list shows "Pee" over "Feed", each with "6:55 AM" under it. TalkBack reads "Pee, 6:55 AM · button" then "Feed, 6:55 AM · button". The counts show "1" over "feed" and "1" over "pee".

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

- on a fresh US install: a feed logged now with Just the time, then a pee diaper logged now on Home

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 26,26<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 26,26">

3. after: click at 85,553<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 85,553">

4. after: click at 363,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 363,712">

5. after: click at 159,429<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,429">

6. after: click at 288,22<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 288,22">

7. after: click at 85,553<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 85,553">

8. after: click at 159,641<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,641">

9. after: click at 233,553<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 233,553">

10. after: click at 87,566<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 87,566">

11. after: click at 233,647<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 233,647">

**The screen it ended on**, after: click at 204,26

<img src="final.png" width="512" alt="today's entries, newest first: the final screen">
