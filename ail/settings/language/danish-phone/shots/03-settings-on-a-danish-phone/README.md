# DanishPhone · settings on a danish phone

✅ **Holds.** On a fresh Danish install with the first run skipped, Indstillinger shows the sections Konto, Barn, Udseende, Sprog, Ur, Notifikationer and Om, in that order ("På urskiven" and "Det næste" are only sub-headings inside Ur and Notifikationer). The account read "Backup er ikke sat op i denne version. Alt gemmes på denne telefon.", and the footer on screen now reads "Lavet med ❤️ af en far i Aarhus" and "Pooparazzi er open source".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: settings on a danish phone
Given a phone set to Danish, its first run skipped
When the parent opens "Indstillinger"
Then its sections read "Konto", "Barn", "Udseende", "Sprog", "Ur", "Notifikationer" and "Om"
And the account reads "Backup er ikke sat op i denne version. Alt gemmes på denne telefon."
And the footer reads "Lavet med ❤️ af en far i Aarhus" and "Pooparazzi er open source"
```

**Test data**

- a fresh install on a phone set to Danish, with the baby page and the introduction both skipped

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.6 s after click at 464,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.6 s after click at 464,712">

3. 👁 watched, click at 159,431<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, click at 159,431">

4. 👁 watched, 1.1 s after click at 159,431<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 1.1 s after click at 159,431">

5. 👁 watched, click at 266,23<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, click at 266,23">

6. 👁 watched, 1.1 s after click at 266,23<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, 1.1 s after click at 266,23">

7. 👁 watched, click at 289,26<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, click at 289,26">

8. 👁 watched, 1.1 s after click at 289,26<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 1.1 s after click at 289,26">

9. 👁 watched, scroll down at 159,500<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, scroll down at 159,500">

10. after: click at 464,712<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 464,712">

11. after: scroll down at 159,500<br>
   <img src="step-11.png" width="512" alt="step 11: after: scroll down at 159,500">

12. after: scroll down at 620,120<br>
   <img src="step-12.png" width="512" alt="step 12: after: scroll down at 620,120">

**The screen it ended on**, after: scroll down at 620,120

<img src="final.png" width="512" alt="settings on a danish phone: the final screen">
