# AI Subscription Management System

A desktop application built with **Java Swing** for managing AI model subscription plans, demonstrating object-oriented design (`AIModel` abstract base class, polymorphic `PersonalPlan` and `ProPlan` tiers), token context-window validation, and binary file persistence via Java serialization.

## Features

- **Tiered Subscription Hierarchy (`AIModel`)**
  - **Personal Plan (`PersonalPlan`)**: Tracks monthly prompt quotas, deducts prompts on valid token submissions, and supports purchasing add-on prompt packs.
  - **Pro Plan (`ProPlan`)**: Supports unlimited prompt submissions within the model's context window and manages collaborative team member slots (add/remove members dynamically).
- **Context Window Guardrails**: Validates requested prompt/response token lengths against each model's configured `contextWindow` before execution.
- **Desktop GUI (`SubscriptionGUI`)**: Interactive Swing interface to register plans, inspect plan types, submit prompts, manage team seats, and review formatted plan summaries.
- **File Persistence**: Save and reload active subscription rosters to disk using Java `Serializable` object streams.

## Project Structure

```text
Subscription-management/
├── AIModel.java          # Abstract base class (modelName, price, parameterCount, contextWindow)
├── PersonalPlan.java     # Individual tier with prompt quota tracking and top-ups
├── ProPlan.java          # Team tier with collaboration slot management and unlimited prompts
├── SubscriptionGUI.java  # Java Swing desktop interface and serialization handlers
└── LICENSE               # Apache License 2.0
```

## Getting Started

### Prerequisites

- **JDK 17+** (or JDK 11+)

### Compile and Run

```bash
git clone https://github.com/lucyfer-cmd/Subscription-management.git
cd Subscription-management
javac *.java
java SubscriptionGUI
```

## License

Licensed under the [Apache License 2.0](LICENSE).
