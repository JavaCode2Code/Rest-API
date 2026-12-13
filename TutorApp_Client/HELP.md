# Course REST client

`CourseApiClient` is a Spring-managed client for the courses API. It supports
listing courses, fetching one by ID, creating, updating, and deleting courses.
Requests and responses use JSON and map to `Course` (`id`, `name`, `taughtBy`,
`price`, and `rating`).

The default API URL is `http://localhost:8080/api/courses`. Override it with
`courses.api.base-url`, for example:

```properties
courses.api.base-url=http://localhost:8080/api/courses
```

Inject `CourseApiClient` wherever the client is needed. The available methods
are `getAllCourses()`, `getCourseById(id)`, `createCourse(course)`,
`updateCourse(id, course)`, and `deleteCourse(id)`.
