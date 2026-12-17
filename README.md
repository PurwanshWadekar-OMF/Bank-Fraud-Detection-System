# Digital Banking System | Microservices Architecture

A **microservices-based digital banking application** designed to handle account management, secure money transfers, payment processing, and real-time fraud detection. The system uses distributed transaction management with the **Saga Pattern** to maintain consistency across multiple services and handle failures through compensating transactions.

## 🚀 Key Features

- **Account Management:** Create bank accounts, retrieve account details, check balances, and manage account operations.
- **Fund Transfers:** Secure money transfers between accounts with transaction validation.
- **Saga Orchestration:** Coordinates distributed transactions across multiple services and executes compensating actions (such as refunds) when a transaction fails.
- **Real-Time Fraud Detection:** Evaluates transactions for suspicious activity before crediting the receiver's account.
- **OTP Verification:** Adds an additional verification step for high-value or suspicious transactions.
- **Event-Driven Communication:** Uses Apache Kafka for asynchronous communication between microservices.
- **API Gateway:** Provides a single entry point for client requests, with centralized routing and rate limiting.
- **Notification Service:** Handles transaction-related alerts and status notifications.

## 🏗️ System Architecture

The application follows a distributed microservices architecture, where each service handles a specific business responsibility.

### Core Components

| Component | Responsibility |
|---|---|
| API Gateway | Centralized request routing and rate limiting |
| Account Service | Account creation, balance inquiry, debit, credit, and refunds |
| Transaction Service | Transaction coordination and Saga orchestration |
| Payment Service | External payment gateway integration |
| Fraud Detection Service | Identifies suspicious transactions |
| Notification Service | Sends transaction and security notifications |
| Apache Kafka | Asynchronous event communication |

## 🔄 Transaction Workflow

The fund transfer workflow is coordinated through the Saga Pattern.

1. **Initiate Transfer:** The user requests a transfer from the sender's account.
2. **Validate & Debit:** The Account Service validates the balance and deducts the transfer amount.
3. **Orchestration:** The Transaction Service coordinates the transaction workflow.
4. **Fraud Check:** The Fraud Detection Service evaluates the transaction for suspicious activity.
5. **OTP Verification:** High-value or suspicious transactions require additional user verification.
6. **Credit Receiver:** If all validations succeed, the receiver's account is credited.
7. **Notification:** The Notification Service sends the transaction status.

### Failure Handling – Saga Pattern

If a transaction fails after the sender's account has been debited, the Saga orchestrator triggers a compensating transaction to refund the deducted amount.

This approach helps maintain consistency across independently managed service databases without relying on a single distributed database transaction.

## 🛠️ Technology Stack

> Update this section to match the exact technologies used in your implementation.

- **Backend:** Java, Spring Boot, Spring Cloud
- **Architecture:** Microservices, API Gateway, Saga Pattern
- **Messaging:** Apache Kafka
- **Database:** [Add database used by each service]
- **Security:** [Add authentication and authorization technologies]
- **Testing:** [Add testing frameworks]
- **DevOps:** [Add Docker / Docker Compose if implemented]
- **Payment Integration:** Stripe / Razorpay (include the provider actually integrated)

## 📁 Project Structure

```text
digital-banking-system/
│
├── api-gateway/
│
├── account-service/
│
├── transaction-service/
│
├── payment-service/
│
├── fraud-detection-service/
│
├── notification-service/
│
├── docker-compose.yml
│
└── README.md
```

*The structure above illustrates the logical service organization. Adjust it to match your actual repository.*

## ⚙️ Getting Started

### Prerequisites

Install the following tools, depending on your implementation:

- Java (version used by the project)
- Maven or Gradle
- Apache Kafka
- Required database server(s)
- Docker and Docker Compose (if configured)

### Installation

**1. Clone the repository**

```bash
git clone https://github.com/YOUR_USERNAME/YOUR_REPOSITORY.git
```

**2. Navigate to the project**

```bash
cd digital-banking-system
```

**3. Configure environment variables**

Set up database credentials, Kafka configuration, payment gateway credentials, and other required application properties.

**4. Start infrastructure dependencies**

Start Kafka, databases, and other dependencies using your configured Docker Compose setup or local installations.

**5. Run the microservices**

Start the services in the required dependency order, beginning with infrastructure and then the application services.

**6. Access the application**

Use the configured API Gateway URL to send requests to the banking system.

> Exact commands, ports, and environment variables depend on your project configuration.

## 🔐 Security Considerations

- Validate account and transaction details before processing transfers.
- Apply API Gateway rate limiting to control excessive requests.
- Perform fraud checks before completing fund transfers.
- Use OTP verification for additional transaction security.
- Keep credentials and API keys in environment variables rather than committing them to GitHub.

## 🎯 Key Concepts Demonstrated

- Microservices Architecture
- Distributed Transaction Management
- Saga Orchestration Pattern
- Event-Driven Architecture
- Apache Kafka Messaging
- Compensating Transactions
- API Gateway and Rate Limiting
- Real-Time Fraud Detection
- Inter-Service Communication
- Fault Handling and Transaction Consistency

## 👨‍💻 Author

**Purwansh Wadekar**

- GitHub: [PurwanshWadekar-OMF](https://github.com/PurwanshWadekar-OMF)

---

*This project is developed for learning and demonstrating distributed systems and modern banking application architecture. It is not intended for processing real financial transactions.*
