# YourBaby · naming the baby and giving a birth date

✅ **Holds.** On Your baby, after typing "Noa" and picking today (Dec 21, 2026) with OK, the pill read "Born Dec 21, 2026". After Continue and skipping the introduction, Home's top bar read "Noa". Settings › Baby now shows the Name field as "Noa" and the pill as "Born Dec 21, 2026", the same date.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: naming the baby and giving a birth date
Given a new install on Your baby
When the parent types "Noa", taps "Add birth date", picks today and taps OK
Then the pill reads "Born" and today's date, as "Born Nov 27, 2026"
When the parent taps Continue and skips the introduction
Then Home's top bar reads "Noa"
And Settings shows the name "Noa" and the same "Born" date
```

**Test data**

- typed “Noa”
- a new install's first baby, named "Noa" and born today (Dec 21, 2026), entered on Your baby

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “Noa” at 159,150<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “Noa” at 159,150">

3. after: click at 83,202<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 83,202">

4. after: click at 81,320<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 81,320">

5. after: click at 277,438<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 277,438">

6. after: click at 159,375<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,375">

7. after: wait 1.5 s<br>
   <img src="step-07.png" width="512" alt="step 7: after: wait 1.5 s">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="naming the baby and giving a birth date: the final screen">
