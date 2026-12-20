# Introduction · the six pages

✅ **Holds.** Starting from the introduction's first page (opened from Settings › About), five taps on Next went through "Welcome to Pooparazzi", "Sleep", "Feeds and diapers", "Fix anything" and "What comes next" to "Always at hand". Each page showed its paragraph, and the dots read "Page 1 of 6" through "Page 6 of 6". The last page reads "Page 6 of 6", shows "Get started" where Next was, and has no Skip (the screen reader lists only the heading, the paragraph, the page, Get started and Back).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the six pages
Given the introduction on its first page
When the parent taps Next five times
Then the pages read, in order, "Welcome to Pooparazzi", "Sleep", "Feeds and diapers", "Fix anything", "What comes next" and "Always at hand", each with its paragraph
And the dots read "Page 1 of 6" to "Page 6 of 6"
And the last page offers "Get started" in place of Next, and no Skip
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 289,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 289,27">

3. after: scroll down at 160,500<br>
   <img src="step-03.png" width="512" alt="step 3: after: scroll down at 160,500">

4. after: click at 160,565<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,565">

5. after: click at 159,605<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,605">

6. after: click at 159,605<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,605">

7. after: click at 159,605<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,605">

8. after: wait 1 s<br>
   <img src="step-08.png" width="512" alt="step 8: after: wait 1 s">

**The screen it ended on**, after: click at 159,605

<img src="final.png" width="512" alt="the six pages: the final screen">
