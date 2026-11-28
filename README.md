# Stockholm Football Asteroids

A standalone Stockholm football themed Asteroids game. It keeps the original project's Vue 3/TypeScript/Vite canvas game, Quarkus REST API, PostgreSQL/Flyway leaderboard and synthesized arcade audio. Club crests are local assets drawn into the canvas: Djurgården is the player, Hammarby are the rocks, and AIK is the single saucer enemy.


The desktop edition uses keyboard controls. Its separate touch-enabled mobile edition is in `../stockholm-football-asteroids-mobile` and is published at https://stockholm-football-asteroids-mobile.netlify.app.

## Run on macOS

Requirements: Docker Desktop, Java 21+, Node.js 20+ and npm.

Start Docker Desktop and wait until it is running. In Terminal 1, from this folder:

```sh
docker compose up -d postgres
cd backend
../mvnw quarkus:dev
```

In Terminal 2:

```sh
cd frontend
npm install --cache .npm-cache
npm run dev
```

Open **http://localhost:5174**. The API is at **http://localhost:8082**. It exposes `GET /api/scores`, `GET /api/scores/best` and `POST /api/scores`.

Controls: Left/Right rotate the Djurgården shield, Up thrusts, Space shoots, H uses risky hyperspace, P pauses and Enter starts/restarts. Audio unlocks after the first click or key press; use SOUND ON/OFF to mute it.

The game remains playable without the API/database. The local high score is stored separately from the original project's score key. PostgreSQL data persists in the Compose volume; stop it with `docker compose down`, and remove local data with `docker compose down -v`.

## Netlify shared leaderboard

The global leaderboard on Netlify uses a Netlify Function and Netlify Blobs. A static-only upload of `frontend/dist` does not include this API, so deploy the source project with Netlify CLI instead. From `frontend`:

```sh
npm install --cache .npm-cache
npx --yes --cache .npm-cache netlify-cli login
npx --yes --cache .npm-cache netlify-cli link
npx --yes --cache .npm-cache netlify-cli deploy --prod
```

When `link` asks, choose the existing `tubular-kangaroo-4f72a2` site. The deploy command runs the Vite build and publishes both the static game and the `/api/scores` function. New scores are submitted from the Game Over screen with a name and appear in the shared top 10. `HI` in the HUD remains that browser's personal best.

## Tests and production builds

```sh
cd frontend && npm test && npm run build
cd ../backend && ../mvnw test && ../mvnw package
```

Backend tests use H2 and do not need PostgreSQL. The built frontend is in `frontend/dist`; the Quarkus application is in `backend/target/quarkus-app`.

## Club emblems

Original high resolution emblem assets are in `frontend/public/emblems/`; source URLs and trademark notes are documented in [SOURCES.md](frontend/public/emblems/SOURCES.md). The game uses the current club crests without redrawing or recoloring them. Consult each club for permission before redistribution or commercial use.
