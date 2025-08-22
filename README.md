# Women Safety - Minimal Spring Boot Demo

Features included:
- User signup & login (simple session-based)
- Store three guardian phone numbers
- Dashboard with SOS button that sends current geolocation to backend
- Audio/video recording from browser and upload to backend
- H2 in-memory database for demo

How to run:
1. Install Java 17 and Maven.
2. From project root, run: `mvn spring-boot:run`
3. Open http://localhost:8080
4. Signup, login, go to dashboard. Click SOS to send location.
5. Uploaded media files are saved to `uploads/` directory.

Notes & TODO:
- This is a demo skeleton. For production you should:
  - Add password hashing and proper authentication (Spring Security).
  - Integrate an SMS gateway to notify guardians and police.
  - Use a persistent DB (MySQL/Postgres) instead of H2.
  - Integrate Google Places / OpenStreetMap to find nearest police station (requires API key).
  - Serve over HTTPS and secure media endpoints.
