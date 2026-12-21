# AddBaby · an unnamed second baby

✅ **Holds.** After adding a second baby with no name, the Settings TalkBack list showed "Remove Baby 1" and "Remove Baby 2" buttons (step 3). Home's TalkBack list now reads "Baby 1. Switch baby · button" as its first item.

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

- a second baby, added with no name, beside the one unnamed baby

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 73,318<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 73,318">

3. after: click at 275,289<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 275,289">

**The screen it ended on**, after: click at 175,711

<img src="final.png" width="512" alt="an unnamed second baby: the final screen">
