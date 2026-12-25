# HistoryScreen · History of a new install

✅ **Holds.** After tapping History on a fresh install's Home, "History" shows with Back and a Statistics button, on "Today · Fri 25 Dec". Previous day and Next day are dimmed and read as "button, disabled". The counts read 0 feeds, 0 pee, 0 poop and "&lt;1m" sleep, spoken "Today: 0 feeds, 0 pee, 0 poop, less than a minute sleep". The list reads "Nothing logged on this day.", with "Add entry" at the bottom end.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: History of a new install
Given a new install
When the parent taps History on Home
Then "History" opens with Back and a Statistics button, on "Today ·" and today's short date
And Previous day and Next day can't be tapped
And the counts read 0 feeds, 0 pee, 0 poop and "<1m" sleep, spoken "Today: 0 feeds, 0 pee, 0 poop, less than a minute sleep"
And the list reads "Nothing logged on this day.", with "Add entry"
```

**Test data**

- a new install (US phone) with onboarding skipped and nothing logged

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. after: click at 204,26<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 204,26">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="History of a new install: the final screen">
