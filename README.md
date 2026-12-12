# Library Catalog – Person 1 Backend

This is the Person 1 backend starter implementation for the Library Catalog, Membership and Lending System.

## Included responsibilities
- MySQL configuration and schema for `books` and `book_copies`
- Book entity and CRUD REST API
- BookCopy entity and inventory REST API
- JPA relationship: one Book has many BookCopy records
- Validation, unique identifiers and API error responses

Person 2 is expected to implement Member, Loan and Reservation entities/APIs and coordinate the shared database with Person 1.

## Requirements
- JDK 17+
- Maven 3.6+
- MySQL 8+
- VS Code with Extension Pack for Java (or IntelliJ IDEA)

## 1. Create the database
Option A: Open MySQL Workbench and run `database/schema.sql`.

Option B: The JDBC URL uses `createDatabaseIfNotExist=true`, so the database can be created automatically when the configured MySQL user has permission. Hibernate creates/updates tables.

## 2. Configure the MySQL password
Open `src/main/resources/application.properties` and replace `CHANGE_ME` with your local MySQL password. Do not commit real passwords to GitHub.

## 3. Run in VS Code
1. Extract the ZIP.
2. Open the extracted `LibraryCatalog_Person1_Backend` folder in VS Code.
3. Install the Extension Pack for Java if prompted.
4. Open the terminal in VS Code.
5. Run: `mvn spring-boot:run`
6. The backend starts at `http://localhost:8080`.

## 4. API endpoints

### Books
- `GET /api/books`
- `GET /api/books/{id}`
- `POST /api/books`
- `PUT /api/books/{id}`
- `DELETE /api/books/{id}`

### Book copies
- `GET /api/book-copies`
- `GET /api/book-copies/{id}`
- `GET /api/book-copies/book/{bookId}`
- `GET /api/book-copies/status/{status}`
- `POST /api/book-copies`
- `PUT /api/book-copies/{id}`
- `DELETE /api/book-copies/{id}`

### Example POST /api/books JSON
```json
{
  "isbn": "9780132350884",
  "title": "Clean Code",
  "authorName": "Robert C. Martin",
  "publisher": "Prentice Hall",
  "category": "Programming",
  "publicationYear": 2008
}
```

### Example POST /api/book-copies JSON
The `bookId` must refer to an existing book.
```json
{
  "book": { "bookId": 1 },
  "accessionNumber": "ACC-0001",
  "shelfLocation": "A-01",
  "copyStatus": "AVAILABLE",
  "conditionNotes": "Good condition"
}
```

Allowed `copyStatus` values: `AVAILABLE`, `ISSUED`, `MAINTENANCE`.

## 5. Test with Postman
1. POST a book.
2. GET `/api/books` and confirm it appears.
3. POST a copy using the returned `bookId`.
4. GET `/api/book-copies`.
5. PUT the copy to update shelf/status.
6. DELETE a copy only if it is not `ISSUED`.
7. Try duplicate ISBN/accession number and confirm the API rejects it.

## Important integration notes
- Angular runs on `http://localhost:4200`; CORS is enabled for that origin on these controllers.
- Person 2's Loan entity should reference `BookCopy` by `copy_id`; Reservation should reference `Book` by `book_id`.
- Do not delete a Book that has BookCopy records. The database foreign key restricts this.
- For the final integrated project, agree on enum values and endpoint names with Person 2 and the frontend developer.
- This is the Person 1 module implementation; it does not include Member, Loan or Reservation APIs.
