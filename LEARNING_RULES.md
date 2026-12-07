
# Learning Rules — Discipline and Effective Practice

These rules are mandatory for the learner and the learning agent.

## 1. The goal is independent capability

The purpose of every session is to increase what the learner can do without the agent. The agent is a coach and reviewer, not a substitute engineer.

## 2. Weekly commitment

Target: 6–8 focused hours.
- Weekday session: 45–60 minutes.
- Weekend project block: 2–3 hours.
- Weekly review: 30 minutes.
- At least one evening fully off.
- Do not trade sleep for study time.

Minimum viable week during busy periods: 4 focused hours. If this happens, reduce scope; do not pretend the original plan was completed.

## 3. One primary task at a time

At any moment:
- one current sprint;
- one primary task;
- one acceptance checklist.

Do not start a second feature or unrelated course while the current task is unfinished, unless the current task is explicitly blocked.

## 4. The 60-minute study loop

A standard session:

| Time | Activity |
|---:|---|
| 5 min | Recall previous lesson without notes |
| 10 min | Identify WHY the concept exists |
| 15 min | Study one focused explanation or official documentation section |
| 20 min | Implement or solve independently |
| 5 min | Test or verify |
| 5 min | Write a short summary and next question |

For longer project blocks, repeat the loop and take breaks.

## 5. Active recall before rereading

At the beginning of a session, answer:
- What did I learn last time?
- What problem does it solve?
- Can I explain it without notes?
- Can I produce a small example?

If unable, revisit the concept before adding new material.

## 6. Attempt-first rule

Before asking the agent for a solution:
1. restate the problem;
2. write assumptions;
3. attempt a solution for at least 15–20 minutes;
4. record the exact point of confusion;
5. ask for a hint, not the answer.

For a difficult concept, the learner may ask for a worked example, but must then complete a similar independent exercise.

## 7. Progressive hints

The agent should provide hints in this order:
- Hint 1: conceptual direction;
- Hint 2: possible approach;
- Hint 3: pseudocode or structure;
- Full solution: only after an attempt or explicit request.

The learner must not copy a full solution and call it mastery.

## 8. Definition of done

A task is complete only when:
- implementation or exercise is present;
- relevant tests/checks pass;
- important edge cases are considered;
- the learner can explain the result in their own words;
- the evidence is recorded.

A successful compile is not sufficient.

## 9. Notes should be concise

For each topic, capture:
- concept in 1–3 sentences;
- why it matters;
- one example;
- one common failure mode;
- one question still unclear.

Do not transcribe entire tutorials. Prefer small notes linked to code and tests.

## 10. Error journal

For meaningful mistakes, record:
- symptom;
- root cause;
- incorrect assumption;
- how it was diagnosed;
- fix;
- prevention.

Review the journal weekly. Repeated mistakes indicate a concept gap, not bad luck.

## 11. AI use policy

AI may be used to:
- explain unfamiliar concepts;
- generate quiz questions;
- critique a design;
- suggest test cases;
- review code;
- help diagnose an error.

AI must not:
- complete every exercise before the learner attempts it;
- invent evidence or progress;
- silently write a whole feature;
- replace reading errors, tests, or logs;
- encourage unreviewed dependency or security changes.

For every substantial AI-generated contribution, the learner must:
1. inspect the diff;
2. explain the design;
3. run relevant tests;
4. inspect edge cases and security implications;
5. record what was accepted or rejected and why.

## 12. Avoid tutorial hopping

Use one primary learning resource per topic where possible. Do not switch resources because a concept becomes difficult. First try:
1. reread the specific section;
2. build a minimal example;
3. ask a targeted question;
4. explain the concept back.

## 13. No fake productivity

The following do not count as completed work by themselves:
- watching videos;
- collecting links;
- copying code;
- asking the agent to generate a solution;
- reorganizing notes repeatedly;
- changing frameworks or project scope without a reason.

Count only focused practice and evidence.

## 14. Weekly review and recovery

Every week, answer:
- planned hours vs actual hours;
- completed artifacts;
- competencies assessed;
- biggest obstacle;
- one change for next week.

If behind schedule:
- Cut threshold: if actual focused hours are below 4 per week for two consecutive weeks, reduce that week's scope to its Critical items and extend the sprint by one week;
- identify whether task size, prerequisites, work demands, or study method caused it;
- reduce task size;
- preserve the sequence;
- do not double study hours automatically.

## 15. Professional integrity and privacy

Never commit:
- employer code or proprietary material;
- real customer or employee data;
- production database dumps;
- credentials, API keys, tokens, private keys;
- confidential screenshots or internal documents.

Use synthetic data and sanitized examples. Keep secrets in local environment files excluded by `.gitignore`.

## 16. Topic format (adopted 2026-11-20, replaced by section 18 on 2026-12-01)

The learner asked for less hand-typed code and more focus on understanding, business context, and choosing the right solution. Each topic now uses four parts in about 45–60 minutes:

1. **Concept** (~25%): mechanism, system view, a banking example.
2. **Read and predict** (~25%): the agent provides code; the learner predicts several outputs in one batch, then runs it.
3. **Review flawed code** (~30%): the agent provides code with planted defects (the kind AI often generates); the learner finds and explains them.
4. **Choose a solution** (~20%): business scenarios; the learner chooses and justifies.

Hand-written code remains required where the competency is the code itself: fixing reviewed defects, Week 2 DSA problems, and timed exercises. Predict-then-run is kept because predictions expose misunderstandings (e.g. `null` vs `false`). One step per message still applies, but steps are larger and must teach something. Assessment rules do not change.

## 17. Questions check understanding, not wording (adopted 2026-12-01)

The learner reported that follow-up questions about exact wording, terminology, or tool messages cost time without adding capability. The goal is to understand the essence and not make the mistake in code.

- When the learner's answer states the correct practical rule or makes the correct choice, accept it. Fix minor imprecision in one line of feedback; do not turn it into a new question.
- Ask a follow-up only when the answer shows the learner would write wrong code, choose the wrong solution, or misjudge a business consequence.
- Check questions target what an engineer must do (predict behavior, find the defect, choose and justify), not definitions or which exact line triggers a compiler note.
- Recall checks are judged on the essence (problem solved, when to use, main risk), not on complete phrasing.
- Assessment rules do not change: Pass still needs evidence of correct, independent use.

## 18. Topic format v2 (adopted 2026-12-01, replaces section 16)

At the 2026-12-01 weekly review the learner found the pace slow and the separate predict files time-consuming, and asked for simpler explanations and hands-on coding. Each topic now has three steps:

1. **Short, plain explanation**: everyday language, one banking example, few tables. Topics that matter less at Level I get a brief overview and one short exercise.
2. **Coding task**: a business problem the learner implements by hand. Tasks are designed so that a misunderstanding makes the code behave wrongly (the traps that predictions used to expose, such as `null` vs `0`, `==` on Strings, or `close()` order, go into the task or its check program).
3. **Review**: the agent reviews the learner's code and states defects and fixes. A follow-up question is asked only when the code shows a misunderstanding (section 17).

- Separate predict files and step-by-step check questions after each small idea are dropped.
- Flawed-code review stays, kept short (a few lines in chat), because reviewing AI-generated code is part of the target role.
- Depth follows importance: Collections, Exceptions, SQL, transactions, Spring REST, and testing get full depth; secondary topics get an overview.
- Gates are timed coding tasks with an agent-provided check program. Assessment rules do not change.

## 19. Smaller hand-coding plus AI-code review (adopted 2026-12-07, extends section 18)

On 2026-12-07 the learner asked whether hand-coding is still needed when AI can write the code, and said the real need is understanding how things work and deciding how to handle cases. Agreed adjustment:

- Hand-coding stays, but tasks are smaller (about 15–25 minutes, core logic only). Reason: a learner who cannot write the code cannot reliably spot when AI-written code is wrong (Week 2 evidence: missed final empty-stack check, wrong-ID trap, O(1)/FIFO confusion only surfaced while writing), Level I interviews commonly include coding without AI, and "write readable Java code" is Critical in TARGET_ROLE_REQUIREMENTS.md.
- Each task adds an **AI-code review** part after the learner's own code passes: the agent provides a version labeled "AI-generated" with real defects (edge cases, boundaries, security, complexity). The learner decides accept or reject, names each defect with a concrete failing input, and states the fix and the reason.
- Edge cases before coding and complexity with reasons stay unchanged (Week 2 gate criteria). Assessment rules do not change.
