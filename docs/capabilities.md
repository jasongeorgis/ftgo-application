# FTGO capabilities

What callers can do with the FTGO application, one capability per row. Each row names who uses it
(audience), where (surface), what they do (action), what they observe as a result (outcome), and the
path that invokes it. The action and the outcome are always separate: the action is only what the
caller does; the outcome is only what the caller sees afterwards.

All REST services also publish a Swagger UI (`open-swagger-uis.sh`, `show-swagger-ui-urls.sh`) for
the same operations.

## REST API (through the API gateway or each service directly)

| ID | Audience | Surface | Action | Outcome | Platform or path |
|---|---|---|---|---|---|
| consumer-create | API caller | Consumer Service REST API | Submit a consumer name | Receives the new consumer's ID | `POST /consumers` |
| consumer-get | API caller | Consumer Service REST API | Request a consumer by ID | Receives the consumer's name, or 404 if there is no such consumer | `GET /consumers/{consumerId}` |
| order-create | API caller | Order Service REST API | Submit a consumer ID, a restaurant ID and line items (menu item ID and quantity) | Receives the new order's ID | `POST /orders` |
| order-get | API caller | Order Service REST API | Request an order by ID | Receives the order's ID, state and order total, or 404 | `GET /orders/{orderId}` (Order Service) |
| order-cancel | API caller | Order Service REST API | Ask to cancel an order | Receives the order's ID, state and total after the request, or 404 | `POST /orders/{orderId}/cancel` |
| order-revise | API caller | Order Service REST API | Submit revised line-item quantities for an order | Receives the order's ID, state and total after the request, or 404 | `POST /orders/{orderId}/revise` |
| order-details | API caller | API Gateway | Request an order's details by ID | Receives the order combined with its kitchen ticket, delivery and bill information where available | `GET /orders/{orderId}` (API gateway) |
| order-history-list | API caller | Order History Service REST API | Request the orders of a consumer | Receives each order's ID, status, restaurant ID and restaurant name, plus a paging key | `GET /orders?consumerId=…` |
| order-history-get | API caller | Order History Service REST API | Request one order from the history by ID | Receives the order's ID, status, restaurant ID and restaurant name, or 404 | `GET /orders/{orderId}` (Order History Service) |
| restaurant-create | API caller | Restaurant Service REST API | Submit a restaurant with its menu | Receives the new restaurant's ID | `POST /restaurants` |
| restaurant-get | API caller | Restaurant Service REST API | Request a restaurant by ID | Receives the restaurant's ID and name, or 404 | `GET /restaurants/{restaurantId}` |
| kitchen-restaurant-get | API caller | Kitchen Service REST API | Request a restaurant known to the kitchen by ID | Receives the restaurant's ID, or 404 | `GET /restaurants/{restaurantId}` (Kitchen Service) |
| account-get | API caller | Accounting Service REST API | Request an account by ID | Receives the account's ID | `GET /accounts/{accountId}` |

## GraphQL API (`ftgo-api-gateway-graphql`)

| ID | Audience | Surface | Action | Outcome | Platform or path |
|---|---|---|---|---|---|
| graphql-orders | API caller | GraphQL API gateway | Query the orders of a consumer | Receives each order with its consumer, restaurant and delivery information | `query { orders(consumerId) }` |
| graphql-order | API caller | GraphQL API gateway | Query one order by ID | Receives the order with its consumer, restaurant and delivery information | `query { order(orderId) }` |
| graphql-consumer | API caller | GraphQL API gateway | Query a consumer by ID | Receives the consumer's ID, first and last name and orders | `query { consumer(consumerId) }` |
| graphql-create-consumer | API caller | GraphQL API gateway | Submit a consumer's first and last name | Receives the created consumer | `mutation { createConsumer(c) }` |

## AWS Lambda (`ftgo-restaurant-service-aws-lambda`)

| ID | Audience | Surface | Action | Outcome | Platform or path |
|---|---|---|---|---|---|
| lambda-restaurant-create | API caller | Restaurant Service on AWS Lambda | Submit a restaurant with its menu | Receives the new restaurant's ID | AWS API Gateway `POST restaurants` |
| lambda-restaurant-get | API caller | Restaurant Service on AWS Lambda | Request a restaurant by ID | Receives the restaurant | AWS API Gateway `GET restaurants/{restaurantId}` |

## Support (not product capabilities)

- Build, test and run scripts (`build-and-run.sh`, `build-and-test-all.sh`, `start-services.sh`, `run-end-to-end-tests.sh`).
- Docker Compose files and Kubernetes manifests under `deployment/` for running the services and their infrastructure.
- Database setup for MySQL, MariaDB and DynamoDB Local.
