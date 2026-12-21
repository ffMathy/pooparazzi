# DanishPhone · the introduction on a danish phone

✅ **Holds.** After five taps on "Næste" from "Velkommen til Pooparazzi", the pages went through "Søvn", "Måltider og bleskift", "Ret hvad som helst" and "Hvad kommer nu" to the last page, "Altid ved hånden". The screen reader reads its dots as "Side 6 af 6". That page offers "Kom i gang" (and "Tilbage"); "Spring over" is no longer shown or spoken.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the introduction on a danish phone
Given the introduction on a phone set to Danish
When the parent taps "Næste" five times
Then the pages read "Velkommen til Pooparazzi", "Søvn", "Måltider og bleskift", "Ret hvad som helst", "Hvad kommer nu" and "Altid ved hånden", the dots "Side 1 af 6" to "Side 6 af 6"
And the last page offers "Kom i gang", and "Spring over" is gone
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 528,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 528,712">

3. after: click at 159,431<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,431">

4. after: click at 159,605<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 159,605">

5. after: click at 159,605<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,605">

6. after: click at 159,605<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,605">

7. after: click at 159,605<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,605">

**The screen it ended on**, after: click at 159,605

<img src="final.png" width="512" alt="the introduction on a danish phone: the final screen">
