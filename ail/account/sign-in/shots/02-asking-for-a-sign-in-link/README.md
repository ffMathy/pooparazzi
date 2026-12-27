# SignIn · asking for a sign-in link

✅ **Holds.** After typing parent@example.com and tapping "Email me a sign-in link", Mail showed exactly 1 email with a sign-in link to parent@example.com, and the screen read "Check your email" and "We sent a sign-in link to parent@example.com. Tap the link in it on this phone.", with "Send again" and "Use another email". After "Send again", Mail showed 2 emails and the screen still read "Check your email". After "Use another email", the Email field and the "Email me a sign-in link" button are back, as the screen now shows.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: asking for a sign-in link
Given the Account screen signed out
When the parent types "parent@example.com" and taps "Email me a sign-in link"
Then an email with a sign-in link goes to parent@example.com
And the screen reads "Check your email" and "We sent a sign-in link to parent@example.com. Tap the link in it on this phone.", with "Send again" and "Use another email"
When the parent taps "Send again"
Then a second email goes out, and the screen still reads "Check your email"
When the parent taps "Use another email"
Then the Email field and "Email me a sign-in link" are back
```

**Test data**

- typed “parent@example.com”
- two sign-in link emails sent to parent@example.com (one from "Email me a sign-in link", one from "Send again")

**Steps** (12)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: type “parent@example.com” at 159,331<br>
   <img src="step-02.png" width="512" alt="step 2: after: type “parent@example.com” at 159,331">

3. after: click at 159,386<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 159,386">

4. after: click at 160,712<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 160,712">

5. after: click at 136,390<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 136,390">

6. after: click at 160,712<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 160,712">

7. after: click at 72,390<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 72,390">

8. after: click at 159,389<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,389">

9. after: click at 160,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 160,712">

10. after: click at 136,390<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 136,390">

11. after: click at 160,712<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 160,712">

12. after: click at 72,390<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 72,390">

**The screen it ended on**, after: click at 83,441

<img src="final.png" width="512" alt="asking for a sign-in link: the final screen">
