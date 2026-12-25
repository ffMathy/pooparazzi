# QuickWidget · the quick widget's background moves a running sleep's start

✅ **Holds.** Tapping the 3×1 widget outside its buttons opened the app on the "Edit sleep" sheet: Fell asleep reads 11:58 AM, Today, the start of the running sleep logged 15 minutes before (Fri 25 Dec 11:58), and Woke up reads "Still asleep".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the quick widget's background moves a running sleep's start
Given a sleep that started 15 minutes ago, and a 3×1 widget at 260 × 100
When the parent taps the widget outside its buttons
Then the app opens on "Edit sleep", with Fell asleep at the sleep's start and Woke up reading "Still asleep"
```

**Test data**

- typed “sleep 15m to now”
- a running sleep that started 15 minutes ago (Fri 25 Dec 11:58 AM), logged on a fresh US install

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “sleep 15m to now” at 630,490<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “sleep 15m to now” at 630,490">

3. 👁 watched, 3.6 s after click at 359,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 3.6 s after click at 359,712">

4. 👁 watched, click at 604,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 604,712">

5. after: click at 359,712<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 359,712">

6. 👁 watched, click at 160,712<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 160,712">

7. after: click at 359,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 359,712">

8. 👁 watched, 1.1 s after click at 126,339<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 126,339">

9. 👁 watched, 2.1 s after click at 126,339<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 2.1 s after click at 126,339">

10. 👁 watched, 3.1 s after click at 126,339<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 3.1 s after click at 126,339">

**The screen it ended on**, after: click at 126,339

<img src="final.png" width="512" alt="the quick widget's background moves a running sleep's start: the final screen">
