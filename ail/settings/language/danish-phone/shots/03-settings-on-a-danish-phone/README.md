# DanishPhone · settings on a danish phone

✅ **Holds.** On a fresh Danish install with the first run skipped, Indstillinger shows the sections "Konto", "Barn", "Udseende", "Sprog", "Ur", "Notifikationer" and "Om", in that order ("Det næste" is only a sub-label within Notifikationer, in a different style from the section headings). The account reads "Backup er ikke sat op i denne version. Alt gemmes på denne telefon." Scrolled to the end, the footer read "Lavet med ❤️ af en far i Aarhus" and "Pooparazzi er open source". The page is longer than one screen, so the sections, account text and footer were seen across the scrolled steps.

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

- a new install on a phone set to Danish, with the baby step and the introduction skipped

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 464,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 464,712">

3. after: click at 159,431<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,431">

4. after: click at 266,23<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 266,23">

5. after: click at 289,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,27">

6. after: wait 1.5 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1.5 s">

7. after: scroll down at 159,500<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll down at 159,500">

8. after: scroll down at 159,500<br>
   <img src="step-08.png" width="512" alt="step 8: after: scroll down at 159,500">

9. after: scroll down at 620,120<br>
   <img src="step-09.png" width="512" alt="step 9: after: scroll down at 620,120">

10. after: scroll down at 620,120<br>
   <img src="step-10.png" width="512" alt="step 10: after: scroll down at 620,120">

**The screen it ended on**, after: scroll up at 159,400

<img src="final.png" width="512" alt="settings on a danish phone: the final screen">
