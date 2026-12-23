# Sleep · a second tap within two seconds changes nothing

❌ **Does not hold.** The app never drew anything: the whole 1024 × 768 screen stayed black after a 5 s wait, a click in the centre and Escape followed by 10 s of watching, with only one untitled full-screen window open. No sleep button could be found, so no sleep could be started and "Woke up" could not be tapped. The scenario says the sleep button still reads "Woke up" and a notice reads "Asleep" over "Already asleep since" the start; the app shows neither.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a second tap within two seconds changes nothing
Given a sleep started a second ago, its receipt closed with Done
When the parent taps Woke up
Then the sleep keeps running and the sleep button still reads "Woke up"
And the notice reads "Asleep" over "Already asleep since" the sleep's start
And two seconds later the notice is gone
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 1.1 s after click at 512,384<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 1.1 s after click at 512,384">

3. 👁 watched, 2.2 s after click at 512,384<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 2.2 s after click at 512,384">

4. 👁 watched, 3.1 s after click at 512,384<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 3.1 s after click at 512,384">

5. 👁 watched, press Escape<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, press Escape">

6. 👁 watched, 2.6 s after press Escape<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 2.6 s after press Escape">

7. 👁 watched, 5.1 s after press Escape<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 5.1 s after press Escape">

8. 👁 watched, 7.6 s after press Escape<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 7.6 s after press Escape">

9. 👁 watched, 10.1 s after press Escape<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 10.1 s after press Escape">

**The screen it ended on**, after: click at 512,384

<img src="final.png" width="512" alt="a second tap within two seconds changes nothing: the final screen">
