# YourBaby · continuing with nothing given

✅ **Holds.** After tapping Continue on Your baby with no name or date given, the introduction appeared (Welcome to Pooparazzi, page 1 of 6). After skipping it, Home shows and its top bar reads "Baby", which the screen reader list confirms.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: continuing with nothing given
Given a new install on Your baby
When the parent taps Continue without typing a name or picking a date
Then the introduction follows, and afterwards Home's top bar reads "Baby"
```

**Test data**

- a new US install with no baby name and no birth date given

**Steps** (3)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 358,712<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 358,712">

3. after: click at 160,377<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 160,377">

**The screen it ended on**, after: click at 288,23

<img src="final.png" width="512" alt="continuing with nothing given: the final screen">
