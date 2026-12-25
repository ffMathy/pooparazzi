# Family · inviting someone

✅ **Holds.** After tapping "Invite someone", the share sheet (titled "Share") opened with "Join my family on Pooparazzi to share our baby log: https://demo-pooparazzi.web.app/join/-tOPi1gww-ksu9k9iHtg3g (works once, for 6 days)". The link is on the project's website and its code, -tOPi1gww-ksu9k9iHtg3g, is 22 characters long.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: inviting someone
Given the Family section of parent@example.com
When the parent taps "Invite someone"
Then the share sheet opens with "Join my family on Pooparazzi to share our baby log:", the invite's link on the project's website (https://demo-pooparazzi.web.app/join/ and a 22-character code) and "(works once, for 6 days)"
```

**Test data**

- an open invite from parent@example.com's family, code -tOPi1gww-ksu9k9iHtg3g

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 86,290

<img src="final.png" width="512" alt="inviting someone: the final screen">
