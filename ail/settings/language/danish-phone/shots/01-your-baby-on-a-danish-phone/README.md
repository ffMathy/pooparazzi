# DanishPhone · your baby on a danish phone

✅ **Holds.** On a new install on a Danish phone, the first screen read "Dit barn" over "Begge dele er valgfrie. Du kan springe dem over nu og tilføje dem senere under Indstillinger › Barn.", and offered "Navn", "Tilføj fødselsdato", "Fortsæt" and "Spring over for nu". After tapping "Tilføj fødselsdato", picking today and tapping OK, the pill reads "Født 25. dec. 2026", today's date in the Danish format.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: your baby on a danish phone
Given a new install on a phone set to Danish
When the app opens
Then the screen reads "Dit barn" over "Begge dele er valgfrie. Du kan springe dem over nu og tilføje dem senere under Indstillinger › Barn."
And it offers "Navn", "Tilføj fødselsdato", "Fortsæt" and "Spring over for nu"
When the parent taps "Tilføj fødselsdato", picks today and taps OK
Then the pill reads "Født" and today's date, as "Født 27. nov. 2026"
```

**Test data**

- a new install on a phone set to Danish (Denmark)
- a birth date of today, 25 Dec 2026, picked in the date picker

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. 👁 watched, 2.1 s after click at 464,712<br>
   <img src="step-02.png" width="512" alt="step 2: 👁 watched, 2.1 s after click at 464,712">

3. 👁 watched, 4.1 s after click at 464,712<br>
   <img src="step-03.png" width="512" alt="step 3: 👁 watched, 4.1 s after click at 464,712">

4. 👁 watched, 6.1 s after click at 464,712<br>
   <img src="step-04.png" width="512" alt="step 4: 👁 watched, 6.1 s after click at 464,712">

5. 👁 watched, 8.1 s after click at 464,712<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 8.1 s after click at 464,712">

6. 👁 watched, click at 91,222<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 91,222">

7. after: click at 464,712<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 464,712">

8. after: click at 198,320<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 198,320">

**The screen it ended on**, after: click at 278,438

<img src="final.png" width="512" alt="your baby on a danish phone: the final screen">
