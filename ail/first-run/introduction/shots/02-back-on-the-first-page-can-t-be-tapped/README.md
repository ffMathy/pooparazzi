# Introduction · back on the first page can't be tapped

✅ **Holds.** On the introduction's first page ("Welcome to Pooparazzi", Page 1 of 6) Skip and Next are shown and listed as enabled buttons, and Back is listed as "Back · button, disabled". Tapping Back's place under Next left the page on 1 of 6, while tapping Next turned to page 2. Skip was not tapped; it is judged from being listed as an enabled button.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: back on the first page can't be tapped
Given the introduction on its first page
Then Skip and Next can be tapped, and Back is there but can't be tapped
```

**Test data**

- a fresh US install with Your baby skipped, so the introduction opened on its first page

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 359,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 359,712">

3. after: click at 160,429<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,429">

4. after: click at 160,605<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,605">

**The screen it ended on**, after: click at 160,651

<img src="final.png" width="512" alt="back on the first page can't be tapped: the final screen">
