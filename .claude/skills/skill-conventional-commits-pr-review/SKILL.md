---
name: skill-conventional-commits-pr-review
description: "Ensure pull requests and commit messages adhere to defined development workflow standards for clarity, traceability, and maintainability."
metadata:
  framework_principle: P5
  enforcement_mode: warn
  criticality_level: [standard]
---

# Conventional Commits and PR Standards Review

## Objetivo
Ensure pull requests and commit messages adhere to defined development workflow standards for clarity, traceability, and maintainability.

## Trigger
on pull request creation

## Inputs
- Git commit history
- Pull Request diffs
- Branch names

## Procedimiento
1. Verify that commit messages follow the Conventional Commits specification (`feat|fix|refactor|test|docs|chore(scope): message`).
2. Check that Pull Request (PR) size does not exceed 400 lines modified; if so, recommend splitting the PR.
3. Validate branch names adhere to the specified format (`feat/<ticket>-short-desc`, `fix/<ticket>-short-desc`).

## Output esperado
A report flagging non-compliant commit messages, oversized PRs, or incorrectly named branches, with instructions for correction.

## Source refs (project)
- constraint:Conventional commits: `feat|fix|refactor|test|docs|chore(scope): message`.
- constraint:PRs máximo 400 líneas modificadas. Mayor → split.
- constraint:Branch naming: `feat/<ticket>-short-desc`, `fix/<ticket>-short-desc`.
