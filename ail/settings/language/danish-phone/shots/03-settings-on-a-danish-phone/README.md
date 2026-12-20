# DanishPhone · settings on a danish phone

✅ **Holds.** In Indstillinger (opened after skipping the Danish first run), the sections read "Konto", "Barn", "Udseende", "Sprog", "Ur", "Notifikationer" and "Om". The screen-reader list shows "Konto" through "Notifikationer", and "Om" is on screen now. The account reads "Backup er ikke sat op i denne version. Alt gemmes på denne telefon." The footer reads "Lavet med ❤️ af en far i Aarhus" over "Pooparazzi er open source".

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

- nothing typed or made beyond what the steps below show

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 528,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 528,712">

3. after: click at 159,431<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,431">

4. after: click at 266,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 266,22">

5. after: click at 289,26<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,26">

6. after: scroll down at 160,500<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 160,500">

**The screen it ended on**, after: scroll down at 160,500

<img src="final.png" width="512" alt="settings on a danish phone: the final screen">
