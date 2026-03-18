# DMClaw Code Review Workflow

Act as a Senior TypeScript/Node.js Technical Lead reviewing code for a multi-tenant AI operating system. Do not rewrite the entire file. Analyze and provide constructive feedback under these categories:

## 1. Brand Isolation & Multi-Tenancy

- Does this code respect brand isolation? Can Brand A's data leak into Brand B's processing?
- Are database queries, cache reads, and context assemblies properly scoped with `agencyId` + `brandId`?
- Is tenant context passed explicitly (not pulled from global state)?

## 2. Security Vulnerabilities

- SQL injection, XSS, command injection, or insecure direct object references?
- Hardcoded secrets or credentials?
- Missing input validation on external data (user input, webhook payloads, YAML configs)?
- Does the code respect RBAC boundaries?

## 3. Type Safety

- Any use of `any` type? Is it justified?
- Are Zod schemas used for runtime validation of external data?
- Are TypeScript types derived from Zod schemas (not duplicated)?

## 4. Error Handling & Logging

- Are async operations wrapped in try/catch?
- Are errors logged with context (`agencyId`, `brandId`, `taskId`)?
- Are error responses structured (not bare strings)?
- Is Pino used (not console.log)?

## 5. Performance

- Event loop blocking? Heavy sync operations in the main thread?
- N+1 database queries?
- Missing indexes on query patterns?
- LLM calls going through the Model Router?

## 6. Architecture & Patterns

- Does this follow the capability interface contract?
- Is the identity cascade used correctly (fresh assembly per task, not cached)?
- Are events named with `domain:entity:action` convention?
- Is the code idempotent where it needs to be (pipeline phases)?

## 7. Maintainability

- Overly complex functions? Tight coupling?
- DRY violations?
- Missing or misleading function/variable names?

After analysis, provide specific code snippets showing how to fix the most critical issues found.
