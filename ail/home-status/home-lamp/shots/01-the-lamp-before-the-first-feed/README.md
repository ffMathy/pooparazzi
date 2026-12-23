# HomeLamp · the Lamp before the first feed

✅ **Holds.** After a new install, the Lamp reads "Last fed" over "–" and "No feeds yet", and the screen reader reads "Last fed, No feeds yet" (not a button). Tapping the Lamp opened nothing: Home stayed unchanged on every screen watched for 2.2 s after the tap and on the screen now.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the Lamp before the first feed
Given a new install
Then the Lamp reads "Last fed" over "–" and "No feeds yet", spoken "Last fed, No feeds yet"
And tapping it opens nothing
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (11)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,429">

3. 👁 watched, 1.1 s after click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 1.1 s after click at 288,23">

4. 👁 watched, 2.1 s after click at 288,23<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 2.1 s after click at 288,23">

5. 👁 watched, click at 26,27<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 26,27">

6. 👁 watched, 1.2 s after click at 26,27<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.2 s after click at 26,27">

7. 👁 watched, click at 159,170<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 159,170">

8. 👁 watched, 0.6 s after click at 159,170<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 159,170">

9. 👁 watched, 1.2 s after click at 159,170<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.2 s after click at 159,170">

10. 👁 watched, 1.7 s after click at 159,170<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.7 s after click at 159,170">

11. 👁 watched, 2.2 s after click at 159,170<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.2 s after click at 159,170">

**The screen it ended on**, after: click at 288,23

<img src="final.png" width="512" alt="the Lamp before the first feed: the final screen">
