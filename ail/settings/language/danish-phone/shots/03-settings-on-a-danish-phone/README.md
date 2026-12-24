# DanishPhone · settings on a danish phone

✅ **Holds.** On a fresh Danish install with the first run skipped, Indstillinger shows the sections "Konto", "Barn", "Udseende", "Sprog", "Ur", "Notifikationer" and "Om" (seen while scrolling from top to bottom). The account reads "Backup er ikke sat op i denne version. Alt gemmes på denne telefon." The footer reads "Lavet med ❤️ af en far i Aarhus" and "Pooparazzi er open source".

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

- a fresh install on a phone set to Danish, with the Dit barn screen and the introduction skipped

**Steps** (14)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 3.1 s after click at 464,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 3.1 s after click at 464,712">

3. 👁 watched, 6.1 s after click at 464,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 6.1 s after click at 464,712">

4. 👁 watched, click at 159,431<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, click at 159,431">

5. 👁 watched, 1.1 s after click at 159,431<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 159,431">

6. 👁 watched, click at 266,23<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 266,23">

7. 👁 watched, 1.1 s after click at 266,23<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 266,23">

8. 👁 watched, click at 289,26<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 289,26">

9. 👁 watched, 1.1 s after click at 289,26<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 289,26">

10. 👁 watched, scroll down at 159,500<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, scroll down at 159,500">

11. 👁 watched, 0.6 s after scroll down at 159,500<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 0.6 s after scroll down at 159,500">

12. 👁 watched, scroll down at 159,500<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, scroll down at 159,500">

13. 👁 watched, 0.6 s after scroll down at 159,500<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 0.6 s after scroll down at 159,500">

14. 👁 watched, 1.1 s after scroll down at 159,500<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 1.1 s after scroll down at 159,500">

**The screen it ended on**, after: click at 464,712

<img src="final.png" width="512" alt="settings on a danish phone: the final screen">
