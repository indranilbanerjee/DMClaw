# DMClaw Test Generation Workflow

Generate tests for the provided TypeScript code. Adhere to the following testing standards:

## Framework & Setup

- **Test runner:** Vitest (preferred) or Jest.
- **Assertions:** Use `expect` with descriptive matchers.
- **Structure:** `describe` blocks for grouping, `it` blocks for individual cases. Follow Arrange-Act-Assert pattern.

## Coverage Requirements

- **Happy path:** The expected successful execution.
- **Error scenarios:** Invalid inputs, missing data, network failures, LLM provider errors.
- **Edge cases:** Empty arrays, null values, boundary conditions, concurrent access.
- **Brand isolation:** If the code handles multi-tenant data, test that Brand A's data never appears in Brand B's context.

## Mocking Strategy

### LLM Calls

```typescript
// Use MockModelProvider — never call real LLMs in tests
const mockProvider = new MockModelProvider({
  defaultResponse: { content: "Mock response", tokens: { input: 100, output: 50 } },
});
```

### Database

```typescript
// Mock database calls, never hit a real database in unit tests
vi.mock("@dmclaw/core/db", () => ({
  query: vi.fn().mockResolvedValue({ rows: [] }),
}));
```

### External APIs

```typescript
// Mock all external API calls (Google Workspace, ad platforms, SEO tools)
vi.mock("@dmclaw/integration-google", () => ({
  GoogleWorkspace: vi.fn().mockImplementation(() => ({
    uploadDoc: vi.fn().mockResolvedValue({ id: "doc-123" }),
  })),
}));
```

## Multi-Tenant Testing

When testing code that handles brand-scoped data:

1. Create test fixtures for two different brands (Brand A and Brand B).
2. Verify that operations on Brand A never return or modify Brand B's data.
3. Test with the reference "Acme Corp" brand context where applicable.

## Test Naming Convention

```typescript
describe('ContentForge Research Phase', () => {
  it('should return verified sources from the Data Source Vault', async () => { ... });
  it('should reject sources from blocked domains', async () => { ... });
  it('should enforce recency requirements per brand config', async () => { ... });
  it('should not leak research from Brand A into Brand B context', async () => { ... });
});
```

## Output

Generate the complete test file so it can be saved directly to `{source-file}.test.ts` alongside the source.
