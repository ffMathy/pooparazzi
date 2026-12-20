# HomeLamp · tapping the Lamp while asleep opens the running sleep

✅ **Holds.** After tapping the Lamp (Asleep, 20 minutes, since 5:27 AM), the "Edit sleep" sheet opened. Fell asleep reads 5:27 AM, the logged sleep's start. Woke up reads "Still asleep" with an "End now" button.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: tapping the Lamp while asleep opens the running sleep
Given a sleep that started 20 minutes ago
When the parent taps the Lamp
Then "Edit sleep" opens with Fell asleep at the sleep's start, and Woke up reading "Still asleep" with "End now"
```

**Test data**

- typed “sleep 20m”
- typed “sleep 20m to now”
- a new US install with a running sleep started 20 minutes before now (Sun 20 Dec 05:27, now 05:47)

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 20m” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 20m” at 640,519">

3. after: click at 956,527<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 956,527">

4. after: type “sleep 20m” at 640,527<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 20m” at 640,527">

5. after: click at 363,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 363,712">

6. after: type “sleep 20m to now” at 640,519<br>
   <img src="step-06.png" width="512" alt="step 6: after: type “sleep 20m to now” at 640,519">

7. after: click at 956,527<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 956,527">

8. after: type “sleep 20m to now” at 640,527<br>
   <img src="step-08.png" width="512" alt="step 8: after: type “sleep 20m to now” at 640,527">

9. after: click at 363,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 363,712">

**The screen it ended on**, after: click at 160,180

<img src="final.png" width="512" alt="tapping the Lamp while asleep opens the running sleep: the final screen">
