# ChessLab Android prototype

Standalone green/black study app. Build with GitHub Actions (Build APK), then download the `chesslab-debug-apk` artifact. Local engine analysis and FEN input; piece filters constrain root moves. No live Chess.com integration, online server, PGN import or automatic play in this prototype. Not tested on a device or built locally. Do not use during competitive games.

Stockfish.js 19 lite binary and loader are from the supplied archive; GPLv3. Corresponding upstream source: https://github.com/nmrugg/stockfish.js and https://github.com/official-stockfish/Stockfish . Review the exact corresponding source and GPL distribution requirements before distributing binaries. The engine is bundled in app/src/main/assets.
