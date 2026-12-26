# Family · a family of one

✅ **Holds.** In Settings, the Family section under Account lists only "parent@example.com" with "You · Started the family", then says "Only you so far. Invite someone to share the log and the babies." with an "Invite someone" button. No "Leave family" is shown: the Baby section follows directly, and the screen reader list also goes from "Invite someone" to "Baby".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a family of one
Given a phone signed in as "parent@example.com", alone in its family
When the parent opens Settings
Then a Family section under Account lists "parent@example.com" with "You · Started the family"
And it says "Only you so far. Invite someone to share the log and the babies.", with "Invite someone" and no "Leave family"
```

**Test data**

- typed “parent@example.com”
- parent@example.com signed in on the phone through the emailed sign-in link, with backup agreed to, alone in its family

**Steps** (8)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “parent@example.com” at 159,331<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “parent@example.com” at 159,331">

3. after: click at 159,386<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,386">

4. after: click at 161,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 161,712">

5. after: click at 136,390<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 136,390">

6. after: click at 159,118<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,118">

7. after: click at 159,554<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 159,554">

8. after: click at 289,27<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 289,27">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="a family of one: the final screen">
