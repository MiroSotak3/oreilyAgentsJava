# Proposal: Multi-Agent Coordination Patterns Application

## Goal
Build a Java/Spring application that demonstrates the main multi-agent coordination patterns from Chapter 1 using practical, runnable examples.

## Step-by-step plan
1. **Create base project setup**
   - Keep Spring Boot app structure.
   - Add `langchain4j-agentic` dependency and required LLM/tool configuration.
   - Create shared package structure: `workflow`, `supervisor`, `goap`, `p2p`, `common`.

2. **Define shared domain models**
   - Add reusable classes like `CvReview`, `Person`, `Sign`, request/response DTOs.
   - Add utility loaders for sample inputs (CVs, job descriptions, notes).

3. **Implement Workflow Pattern: Sequencing**
   - Create `CvGenerator`, `CvTailor`, and top-level `SequenceCvGenerator`.
   - Chain agents with `sequenceBuilder`.
   - Expose one service method: input life story + job description, output tailored CV.

4. **Implement Workflow Pattern: Reflection Loop**
   - Create `CvReviewer` and `ScoredCvTailor`.
   - Build loop with score-based exit condition and max iterations.
   - Combine with CV generation in one top-level workflow.

5. **Implement Workflow Pattern: Parallelization**
   - Create 3 reviewers (`HR`, `Manager`, `TeamMember`).
   - Run in parallel and aggregate into one combined review (average score + merged feedback).

6. **Implement Workflow Pattern: Conditional Routing**
   - Add `InterviewOrganizer` and `EmailAssistant`.
   - Route based on combined review score threshold (e.g., `>= 0.8` invite, otherwise reject).

7. **Implement Supervisor Pattern**
   - Build banking demo tools (`BankTool`, optional `ExchangeTool`).
   - Create sub-agents (`Withdraw`, `Credit`, `Exchange`) and one `SupervisorAgent`.
   - Support request-driven dynamic planning and execution trace.

8. **Implement GOAP-style planning**
   - Add custom `GoalOrientedPlanner` using agent input/output dependency graph.
   - Build horoscope/news/writeup demo with planner-driven shortest path execution.

9. **Implement custom Peer-to-Peer pattern**
   - Add `P2PPlanner` with activation by state changes.
   - Build research demo agents (`Literature`, `Hypothesis`, `Critic`, `Validation`, `Scorer`).
   - Stop when score threshold reached or max invocations exceeded.

10. **Expose demo entry points**
    - Provide REST endpoints (or command runners) for each pattern:
      - `/demo/workflow`
      - `/demo/supervisor`
      - `/demo/goap`
      - `/demo/p2p`

11. **Add test coverage**
    - Add tests for each pattern flow and exit conditions.
    - Verify agent chaining, routing decisions, and planner termination logic.

12. **Finalize docs and examples**
    - Add short usage section in README with sample requests.
    - Include expected outputs and troubleshooting notes.

## Definition of done
- All four workflow patterns work (sequence, reflection, parallel, routing).
- Supervisor demo works with dynamic sub-agent selection.
- GOAP and P2P custom planners run successfully.
- Build and tests pass with `mvn clean install`.
