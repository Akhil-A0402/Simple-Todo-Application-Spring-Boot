# Simple Todo Application

To-do application based on SpringBoot and Thymeleaf.

![Application Screenshot](Screenshot-01.png)


## Operations possible:
1. Add tasks.
2. Toggle Task Status
3. Delete Tasks

## API Endpoints

| Endpoint         | Method | Request Params              | Description                                |
|------------------|--------|-----------------------------|--------------------------------------------|
| `/`              | GET    | –                           | Display the tasks added by the user.       |
| `/create`        | POST   | `title` (form field)        | Create a new task with the given title.    |
| `/{id}/delete`   | GET    | `id` (path variable)        | Delete the task with the specified ID.     |
| `/{id}/toggle`   | GET    | `id` (path variable)        | Toggle the completion status of the task.  |

## ER Diagram

### Entity: `task`

| Column Name   | Data Type     | Constraints          | Description                        |
|---------------|---------------|----------------------|------------------------------------|
| `id`          | BIGINT        | Primary Key, NOT NULL| Unique ID for each task            |
| `completed`   | BIT(1)        | NOT NULL             | Completion status (0 = false, 1 = true) |
| `title`       | VARCHAR(255)  | NULLABLE             | Title of the task                  |
| `description` | VARCHAR(255)  | NULLABLE             | Detailed description (optional)    |

