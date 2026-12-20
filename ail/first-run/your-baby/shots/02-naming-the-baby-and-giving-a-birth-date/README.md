# YourBaby · naming the baby and giving a birth date

✅ **Holds.** After typing "Noa" and picking today (Dec 20) with OK, the pill read "Born Dec 20, 2026". After Continue and skipping the introduction, Home's top bar read "Noa". Settings › Baby now shows Name "Noa" and the pill "Born Dec 20, 2026".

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
- a new install (New: US) where the baby was named Noa and born today, Dec 20, 2026

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “Noa” at 159,150<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “Noa” at 159,150">

3. after: type “Noa” at 159,150<br>
   <img src="step-03.png" width="512" alt="step 3: after: type “Noa” at 159,150">

4. after: click at 363,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 363,712">

5. after: type “Noa” at 159,150<br>
   <img src="step-05.png" width="512" alt="step 5: after: type “Noa” at 159,150">

6. after: click at 83,202<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 83,202">

7. after: click at 41,320<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 41,320">

8. after: click at 278,438<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 278,438">

9. after: click at 159,375<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 159,375">

10. after: wait 1.5 s<br>
   <img src="step-10.png" width="512" alt="step 10: after: wait 1.5 s">

**The screen it ended on**, after: click at 289,26

<img src="final.png" width="512" alt="naming the baby and giving a birth date: the final screen">
