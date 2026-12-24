# DanishPhone · the introduction on a danish phone

✅ **Holds.** Five taps on "Næste" went through "Velkommen til Pooparazzi", "Søvn", "Måltider og bleskift", "Ret hvad som helst", "Hvad kommer nu" and "Altid ved hånden", with the dots read as "Side 1 af 6" to "Side 6 af 6". The last page offers "Kom i gang" (and "Tilbage"), and "Spring over" is gone.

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

- a new install on a phone set to Danish, with "Dit barn" skipped to reach the introduction

**Steps** (10)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,431<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,431">

3. after: click at 159,605<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,605">

4. after: wait 1.5 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 1.5 s">

5. 👁 watched, 1.1 s after click at 159,605<br>
   <img src="step-05.png" width="512" alt="step 5: 👁 watched, 1.1 s after click at 159,605">

6. 👁 watched, click at 159,605<br>
   <img src="step-06.png" width="512" alt="step 6: 👁 watched, click at 159,605">

7. 👁 watched, 1.1 s after click at 159,605<br>
   <img src="step-07.png" width="512" alt="step 7: 👁 watched, 1.1 s after click at 159,605">

8. 👁 watched, click at 159,605<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, click at 159,605">

9. 👁 watched, 1.1 s after click at 159,605<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 159,605">

10. 👁 watched, 2.1 s after click at 159,605<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 2.1 s after click at 159,605">

**The screen it ended on**, after: click at 159,605

<img src="final.png" width="512" alt="the introduction on a danish phone: the final screen">
