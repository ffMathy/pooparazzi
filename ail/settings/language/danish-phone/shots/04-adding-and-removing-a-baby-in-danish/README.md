# DanishPhone · adding and removing a baby in danish

✅ **Holds.** After tapping "Tilføj" the section read "Børn". The TalkBack list spoke the buttons "Fjern Baby 1 · button" and "Fjern Ida · button". After tapping "Fjern Ida" a dialog appeared, read as "window: Dialogboks", titled "Fjern Ida?". It says "Barnets log bliver slettet fra telefonen og dit ur. Det kan ikke fortrydes." and has the buttons "Annuller" and "Fjern".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: adding and removing a baby in danish
Given Indstillinger on a phone set to Danish, with one unnamed baby
When the parent taps "Tilføj et barn", types "Ida" and taps "Tilføj"
Then the section reads "Børn", with buttons spoken "Fjern Baby 1" and "Fjern Ida"
When the parent taps "Fjern Ida"
Then a dialog asks "Fjern Ida?" with "Barnets log bliver slettet fra telefonen og dit ur. Det kan ikke fortrydes.", "Annuller" and "Fjern"
```

**Test data**

- typed “Ida”
- a fresh Danish install with its first run and introduction skipped, leaving one unnamed baby (Baby 1)
- a second baby added in Indstillinger, named "Ida"

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 528,711<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 528,711">

3. after: click at 159,431<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,431">

4. after: click at 266,22<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 266,22">

5. after: click at 289,27<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 289,27">

6. after: click at 77,319<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 77,319">

7. after: type “Ida” at 159,89<br>
   <img src="step-07.png" width="512" alt="step 7: after: type “Ida” at 159,89">

8. after: click at 273,271<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 273,271">

**The screen it ended on**, after: click at 283,334

<img src="final.png" width="512" alt="adding and removing a baby in danish: the final screen">
