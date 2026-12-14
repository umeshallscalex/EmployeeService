# Employee API

## List employees

`GET /getEmpDetails` returns the complete employee list.

## List employees with pagination

`GET /getEmpDetails/page` returns a Spring Data page of employees. Page numbers are zero-based.

| Query parameter | Default | Description |
| --- | --- | --- |
| `page` | `0` | Zero-based page number; must be zero or greater. |
| `size` | `10` | Number of employees per page; must be between 1 and 100. |
| `sortBy` | `empId` | Sort field: `empId`, `empName`, `departmentID`, or `salary`. |
| `direction` | `ASC` | Sort direction: `ASC` or `DESC`. |

Example: `GET /getEmpDetails/page?page=0&size=20&sortBy=empName&direction=ASC`

The response contains the page's `content` and pagination metadata, including `totalElements`, `totalPages`, `number`, and `size`. Invalid paging, sorting, or direction parameters return `400 Bad Request`.
