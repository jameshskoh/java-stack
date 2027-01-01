# Questions

Capturing a question should take under a minute: only the frontmatter, title and context are required.

## Index

Add one line per question: `- [Question](file-name.md)`

To list the ones not fully answered, run this from the repo root:

```bash
grep -rlE --exclude=README.md "^status: (open|partial)" questions/
```

## Conventions

- One question per file, all directly in this folder.
- Name the file with a short slug and no number, e.g. `static-vs-dynamic-linking.md`.
- `status` is `open`, `partial` or `answered`. Keep it out of the index, so the two can't disagree.
- `raised-in` is the POC folder where the question came up.

## Template

```markdown
---
status: open
raised-in: 1-hello-spring-boot
---
# The question, as a full sentence?

**Context:** What we were doing when this came up, and why it matters.

<!-- Everything below is optional. Delete what you don't use. -->

## Answer so far

- [verified] A claim, and how it was checked.
- [unverified] A claim nobody has checked yet.

## Next steps

## References
```
