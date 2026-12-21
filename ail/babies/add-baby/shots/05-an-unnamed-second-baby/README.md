# AddBaby · an unnamed second baby

✅ **Holds.** After tapping Add with an empty Name, the Settings TalkBack list spoke the remove buttons as "Remove Baby 1" and "Remove Baby 2". Back on Home, TalkBack now reads the top bar as "Baby 1. Switch baby · button", and Baby 1 is still the current baby.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: an unnamed second baby
Given Settings with one unnamed baby
When the parent adds a baby without a name
Then the remove buttons are spoken "Remove Baby 1" and "Remove Baby 2"
And Home's top bar is spoken "Baby 1. Switch baby"
```

**Test data**

- a second baby added with no name (Baby 2), next to the existing unnamed Baby 1

**Steps** (4)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 73,318<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 73,318">

3. after: click at 275,289<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 275,289">

4. after: click at 26,26<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 26,26">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="an unnamed second baby: the final screen">
