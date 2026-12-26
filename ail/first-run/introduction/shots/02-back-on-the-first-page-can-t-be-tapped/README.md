# Introduction · back on the first page can't be tapped

✅ **Holds.** On the first page, "Welcome to Pooparazzi", the screen reader list showed Skip and Next as buttons and Back as "button, disabled". Tapping Back's place under Next left the introduction on page 1. Tapping Next went to page 2, "Sleep", and tapping Skip back on page 1 closed the introduction, returning to Settings, where it had been opened from.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: back on the first page can't be tapped
Given the introduction on its first page
Then Skip and Next can be tapped, and Back is there but can't be tapped
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,650<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,650">

3. after: click at 159,650<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,650">

4. after: click at 159,650<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,650">

5. after: click at 159,650<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,650">

6. after: click at 159,650<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,650">

7. after: click at 159,605<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,605">

8. after: click at 159,650<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,650">

9. after: click at 288,23<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 288,23">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="back on the first page can't be tapped: the final screen">
