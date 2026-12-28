# SwitchBaby · each baby has its own sleep

✅ **Holds.** After starting a sleep for Ida and switching to Noa, Noa's Home sleep button read "Start sleep". After switching back, the top bar is spoken "Ida. Switch baby", the ring shows "Asleep" since 8:59 PM, and the sleep button reads "Woke up", so Ida's sleep is still running.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: each baby has its own sleep
Given two babies, "Noa" and "Ida", with Ida the current baby
When the parent starts a sleep for Ida and switches to Noa
Then Home's sleep button reads "Start sleep" for Noa
When the parent switches back to Ida
Then the sleep button reads "Woke up": Ida's sleep is still running
```

**Test data**

- two babies, Noa and Ida, already in the app, with Ida chosen as the current baby
- a running sleep for Ida, started at 8:59 PM

**Steps** (9)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 40,27<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 40,27">

3. after: click at 159,648<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,648">

4. after: click at 159,641<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,641">

5. after: click at 159,378<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,378">

6. after: click at 234,647<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 234,647">

7. after: click at 37,27<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 37,27">

8. after: click at 159,600<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,600">

9. after: click at 40,27<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 40,27">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="each baby has its own sleep: the final screen">
