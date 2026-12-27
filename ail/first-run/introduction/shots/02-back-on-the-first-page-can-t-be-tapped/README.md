# Introduction · back on the first page can't be tapped

✅ **Holds.** On the first page ("Welcome to Pooparazzi", "Page 1 of 6") the screen reader lists "Skip · button", "Next · button" and "Back · button, disabled". Tapping Back's place under Next did nothing and the page stayed at Page 1 of 6; tapping Next went to "Sleep", and tapping Skip closed the introduction to Home. Back is there but invisible, its place kept under Next, as the spec decides.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: back on the first page can't be tapped
Given the introduction on its first page
Then Skip and Next can be tapped, and Back is there but can't be tapped
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (11)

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

10. after: click at 289,27<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 289,27">

11. after: scroll down at 159,500<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll down at 159,500">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="back on the first page can't be tapped: the final screen">
