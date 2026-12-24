# Introduction · back on the first page can't be tapped

✅ **Holds.** On the introduction's first page ("Welcome to Pooparazzi", "Page 1 of 6"), the screen reader lists "Skip · button" and "Next · button", both enabled, and "Back · button, disabled". Back is in the tree but invisible, and tapping its place under Next left the first page showing. I judged Skip and Next tappable from their enabled state and did not tap them.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: back on the first page can't be tapped
Given the introduction on its first page
Then Skip and Next can be tapped, and Back is there but can't be tapped
```

**Test data**

- a fresh US install, with Your baby skipped to reach the introduction's first page

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

**The screen it ended on**, after: click at 160,658

<img src="final.png" width="512" alt="back on the first page can't be tapped: the final screen">
