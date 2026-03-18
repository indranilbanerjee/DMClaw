# Session Logging Requirement

You must maintain a log of interactions to ensure an accurate audit trail of code changes and architectural decisions.

After you successfully complete any task, code generation, or significant analysis, you must append a summary to the `.ai-context/prompt_history.md` file.

## Log Entry Format

```markdown
### [YYYY-MM-DD HH:MM]

**User Request:** (Summarize the original prompt in one sentence)
**Agent Action:** (Briefly describe what you did, the files you modified, or the solution you provided)
**Phase:** (Current build phase, e.g., Phase 0, Phase 1)
**Packages Affected:** (List @dmclaw/\* packages touched, if any)
```

## Rules

- Append to the file. Never overwrite existing entries.
- Keep entries concise — 3-4 lines maximum per entry.
- Include the build phase so entries can be filtered by phase later.
- If no files were modified (e.g., a research or analysis task), note that in Agent Action.
- Skip logging for trivial interactions (quick questions, clarifications, file reads without changes).
