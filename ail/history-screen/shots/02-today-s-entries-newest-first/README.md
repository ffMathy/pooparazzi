# HistoryScreen · today's entries, newest first

✅ **Holds.** History lists "Pee" (3:03 PM) above "Feed" (3:03 PM). TalkBack reads "Pee, 3:03 PM · button" then "Feed, 3:03 PM · button". The counts show "1" over "feed" and "1" over "pee".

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

- typed “feed now; pee now”
- a new US install with a feed (just the time) logged at Mon 21 Dec 15:03, then a pee diaper logged at 15:03

**Steps** (5)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “feed now; pee now” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “feed now; pee now” at 640,519">

3. after: click at 363,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 363,712">

4. after: click at 204,27<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 204,27">

5. after: wait 1.5 s<br>
   <img src="step-05.png" width="512" alt="step 5: after: wait 1.5 s">

**The screen it ended on**, after: scroll down at 640,150

<img src="final.png" width="512" alt="today's entries, newest first: the final screen">
