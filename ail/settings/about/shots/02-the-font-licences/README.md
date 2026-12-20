# About · the font licences

✅ **Holds.** Tapping "Font licences" opened a screen titled "Font licences". It showed "Google Sans Flex" with its licence text starting "Copyright 2015 The Google Sans Flex Authors", and further down "Atkinson Hyperlegible Next" with its own licence. After tapping Back, Settings shows again with its About group (Pooparazzi Version 0.1.0, Introduction, Privacy policy, Download my data, Import data, Font licences).

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the font licences
Given Settings
When the parent taps "Font licences"
Then a screen titled "Font licences" shows "Google Sans Flex" with its licence, starting "Copyright 2015 The Google Sans Flex Authors", and further down "Atkinson Hyperlegible Next" with its own
When the parent taps Back
Then Settings shows again
```

**Test data**

- nothing typed or made beyond what the steps below show

**Steps** (7)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 160,530<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 160,530">

3. after: wait 1 s<br>
   <img src="step-03.png" width="512" alt="step 3: after: wait 1 s">

4. after: scroll down at 160,450<br>
   <img src="step-04.png" width="512" alt="step 4: after: scroll down at 160,450">

5. after: scroll down at 160,450<br>
   <img src="step-05.png" width="512" alt="step 5: after: scroll down at 160,450">

6. after: scroll up at 160,400<br>
   <img src="step-06.png" width="512" alt="step 6: after: scroll up at 160,400">

7. after: scroll up at 160,300<br>
   <img src="step-07.png" width="512" alt="step 7: after: scroll up at 160,300">

**The screen it ended on**, after: click at 26,26

<img src="final.png" width="512" alt="the font licences: the final screen">
