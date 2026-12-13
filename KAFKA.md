# Employee Kafka service

The service publishes employee JSON records to `employee-topic` and consumes
them with the `employee-service` consumer group. The topic is created at
startup with one partition and one replica.

Build and start Kafka and EmployeeService together:

```shell
docker compose up --build -d
```

Compose waits for Kafka's health check before starting EmployeeService. The app
container connects to Kafka using `kafka:29092`; host-based tools can connect
using `localhost:9092`. View application logs with
`docker compose logs -f employee-service`. Stop both services with
`docker compose down`.

To run EmployeeService outside Docker, start only Kafka with
`docker compose up -d kafka`, then run the app with its default broker address
of `localhost:9092`.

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

The endpoint responds after Kafka acknowledges the message. The consumer logs
the employee it receives. To publish with curl:

```shell
curl -X POST http://localhost:8086/EmployeeService/kafka/employees \
  -H "Content-Type: application/json" \
  -d "{\"empId\":101,\"empName\":\"Jane Doe\",\"departmentID\":3,\"salary\":75000}"
```
