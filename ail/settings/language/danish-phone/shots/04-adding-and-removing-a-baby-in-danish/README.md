# DanishPhone · adding and removing a baby in danish

✅ **Holds.** After adding Ida, the section read "Børn" and the screen reader list had the buttons "Fjern Baby 1" and "Fjern Ida". Tapping "Fjern Ida" opened a dialog titled "Fjern Ida?" with "Barnets log bliver slettet fra telefonen og dit ur. Det kan ikke fortrydes." and the buttons "Annuller" and "Fjern".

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
- a second baby named Ida, added beside the one unnamed baby in Indstillinger on the Danish phone

**Steps** (6)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: scroll up at 160,300<br>
   <img src="step-02.png" width="512" alt="step 2: after: scroll up at 160,300">

3. after: click at 78,319<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 78,319">

4. after: type “Ida” at 158,89<br>
   <img src="step-04.png" width="512" alt="step 4: after: type “Ida” at 158,89">

5. after: click at 274,272<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 274,272">

6. after: scroll down at 600,130<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll down at 600,130">

**The screen it ended on**, after: click at 283,334

<img src="final.png" width="512" alt="adding and removing a baby in danish: the final screen">
