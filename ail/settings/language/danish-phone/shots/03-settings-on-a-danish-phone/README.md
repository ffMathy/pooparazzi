# DanishPhone · settings on a danish phone

✅ **Holds.** it held when it was last performed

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

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="settings on a danish phone: the final screen">
