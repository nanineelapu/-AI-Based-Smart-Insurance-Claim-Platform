# ClaimSync Platform - Demo Runbook

Follow these steps to start the entire ClaimSync microservices architecture and the React frontend.

## 1. Start Infrastructure Dependencies
Open a terminal and run the Docker Compose file to start PostgreSQL, Zookeeper, and Kafka:
```bash
docker-compose up -d
```
Wait a few seconds for the database and Kafka broker to fully initialize.

## 2. Start Backend Microservices
Open a separate terminal for each service, and run them in this **exact order**. Wait for each to show `Started ...Application` before moving to the next.

**Important Note**: Set your Gemini API key as an environment variable before running `ai-service`:
```bash
$env:GEMINI_API_KEY="your-gemini-api-key-here"
```

1. **Service Registry (Eureka)**
   ```bash
   cd backend/service-registry
   mvn spring-boot:run
   ```
2. **API Gateway**
   ```bash
   cd backend/api-gateway
   mvn spring-boot:run
   ```
3. **User Service**
   ```bash
   cd backend/user-service
   mvn spring-boot:run
   ```
4. **Policy Service**
   ```bash
   cd backend/policy-service
   mvn spring-boot:run
   ```
5. **Claim Service**
   ```bash
   cd backend/claim-service
   mvn spring-boot:run
   ```
6. **AI Service**
   ```bash
   cd backend/ai-service
   mvn spring-boot:run
   ```

## 3. Start the Frontend
Open a new terminal, navigate to the frontend directory, and start the Vite dev server:
```bash
cd frontend
npm run dev
```

## 4. Demo Flow
1. Open your browser and go to the frontend URL (usually `http://localhost:5173/login`).
2. You will be greeted by the **Login Screen**. (You can use any credentials to login for now if backend database is empty, though you may need to register a user via Postman on the API Gateway first: `POST http://localhost:8765/api/auth/register`).
3. Once logged in, you will be redirected to the **Dashboard**, featuring stats, active policies, and recent activity.
4. Click **"File a Claim"** to navigate to the multi-step claim filing wizard.
5. Fill in the incident details, attach mock files, and review.
6. Click **Submit**. The frontend calls the Gateway -> Claim Service.
7. The Claim Service saves the claim and asynchronously calls the **AI Service (Gemini)** to classify the severity, category, and estimate payout.
8. A success screen appears with bouncing animations! 🚀


