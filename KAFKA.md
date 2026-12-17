# Employee Kafka service

The service publishes employee JSON records to `employee-topic` and consumes
them with the `employee-service` consumer group. The topic is created at
startup with one partition and one replica.

Build and start Kafka, MongoDB, and EmployeeService together:

```shell
docker compose up --build --force-recreate -d
```

Compose waits for Kafka and MongoDB to become healthy before starting
EmployeeService. The app container connects to Kafka using `kafka:29092` and
MongoDB using `mongodb:27017`; host-based tools can connect to Kafka using
`localhost:9092` and MongoDB using `localhost:27017`. Kafka-consumed employees
are saved in the MongoDB `employee_service.employees` collection, keyed by
`empId`; receiving an employee with an existing ID updates that document.
MongoDB data persists in the `mongodb_data` Docker volume. View application logs with
`docker compose logs -f employee-service`. Stop both services with
`docker compose down`.

To run EmployeeService outside Docker, start Kafka and MongoDB with
`docker compose up -d kafka mongodb`, then run the app with its default local
addresses. Override the MongoDB connection with the `MONGODB_URI` environment
variable if needed.

Publish an employee through the application's context path:

```http
POST http://localhost:8086/EmployeeService/kafka/employees
Content-Type: application/json

{
  "empId": 101,
  "empName": "Jane Doe",
  "departmentID": 3,
  "salary": 75000
}
```

The endpoint responds after Kafka acknowledges the message. The consumer saves
the employee to MongoDB. To publish with curl:

```shell
curl -X POST http://localhost:8086/EmployeeService/kafka/employees \
  -H "Content-Type: application/json" \
  -d "{\"empId\":101,\"empName\":\"Jane Doe\",\"departmentID\":3,\"salary\":75000}"
```
