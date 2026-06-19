Tic-Tac-Toe (Console)
======================

A simple console-based Tic-Tac-Toe game written in Java.

Running
-------
- Build and run with your IDE (IntelliJ/Idea) or javac + java.
- Main class: Main

Design & Architecture
---------------------
This project uses a small set of design patterns and a layered structure (controller, service, model).

Patterns used
- Strategy
  - Purpose: Encapsulate algorithms for game-winning checks and bot move selection.
  - Where: service.winnerDrawCheckStrategy.WinningCheckStrategy (interface) and service.botPlayingStrategy.BotPlayingStrategy (interface). Implementations: RandomBotPlayingStrategy, WinnerCheckStrategy.

- Factory (Simple Factory)
  - Purpose: Provide strategy instances without exposing construction details.
  - Where: service.winnerDrawCheckStrategy.WinnerCheckStrategyFactory, service.botPlayingStrategy.BotPlayingStrategyFactory.

- Singleton
  - Purpose: Single instance for winner-checking stateful logic to avoid repeated allocations.
  - Where: service.winnerDrawCheckStrategy.WinnerCheckStrategy (getInstance).

- Builder
  - Purpose: Build complex Game objects safely with validation.
  - Where: model.Game.builder() and inner Builder class.

- Layered Architecture (Controller-Service-Model)
  - Purpose: Separation of concerns: controller handles flow (controller.GameController), service contains business logic (service.GameService), model contains domain objects (model.*).

Project structure references
- controller: controller.GameController
- service: service.GameService, service.botPlayingStrategy.*, service.winnerDrawCheckStrategy.*
- model: model.Game, model.Board, model.Player, model.Move, etc.

Notes
- Exceptions are used for control flow (custom exception types in exception.*).
- The README lists the main patterns and where to find them in the codebase.

License
-------
Add a license as needed.
