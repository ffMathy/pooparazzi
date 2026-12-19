# ForgotToLog · a late Start sleep is offered its expected start

❌ **Does not hold.** After clicking New: US to load the sleep logs, the app's only window (untitled, 1024×768) turned fully black. It stayed black after a 2-second wait and after a click in its middle. The app shows nothing, so Start sleep can't be tapped and no receipt offering "Expected" can be seen. The spec says the Sleep started receipt offers Expected about 15 minutes after the last wake-up.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a late Start sleep is offered its expected start
Given sleeps of 15 minutes with 15 minutes awake between them at about this time of day, three on each of the two days before today and two on the day before those, and a sleep today that ended 25 minutes ago
When the parent taps Start sleep
Then the receipt offers "Expected" with the time 15 minutes after that wake-up, to the nearest 5 minutes
And a tap on it moves the sleep's start there: the time line reads it followed by "was" and the time now, and the Lamp reads "Asleep" since then
```

**Test data**

- typed “sleep 3d 22:30 to 3d 22:45; sleep 3d 23…”
- sleeps of 15 minutes with 15 minutes awake between them around this time of day: two 3 days ago, three on each of the two days before today, and one today that ended 25 minutes ago, entered in the log field before New: US

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 3d 22:30 to 3d 22:45; sleep 3d 23…” at 640,519<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 3d 22:30 to 3d 22:45; sleep 3d 23…” at 640,519">

3. after: click at 364,712<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 364,712">

4. after: type “sleep 3d 22:30 to 3d 22:45; sleep 3d 23…” at 640,519<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “sleep 3d 22:30 to 3d 22:45; sleep 3d 23…” at 640,519">

5. after: click at 364,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 364,712">

6. after: click at 956,527<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 956,527">

7. after: type “sleep 3d 22:30 to 3d 22:45; sleep 3d 23…” at 640,519<br>
   <img src="step-07.png" width="512" alt="step 7: after: type “sleep 3d 22:30 to 3d 22:45; sleep 3d 23…” at 640,519">

8. after: click at 364,712<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 364,712">

**The screen it ended on**, after: click at 512,384

<img src="final.png" width="512" alt="a late Start sleep is offered its expected start: the final screen">
