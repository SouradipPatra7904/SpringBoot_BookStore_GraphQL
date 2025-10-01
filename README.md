# SpringBoot BookStore GraphQL

**A lightweight BookStore GraphQL API implemented in Spring Boot.**

---

## 🚀 Project Vision

This project demonstrates how to build a **GraphQL API** using **Spring Boot** with basic query capabilities for a BookStore application.

Key features:

* Retrieve all books
* Retrieve book by ID
* Fully functional with GraphiQL/GraphQL Playground

> Note: Mutations like `addBook` are currently not available as all extra resolvers were removed to fix bean conflicts.

---

## 🔧 Setup Instructions

### 1. Clone the Repository

```bash
git clone <your-repo-url>
cd SpringBoot_BookStore_GraphQL
```

### 2. Build & Run

```bash
./mvnw clean install
./mvnw spring-boot:run
```

### 3. Access GraphQL Playground

Open in your browser:

```
http://localhost:8080/graphiql
```

---

## 🔍 Queries

### Get All Books

```graphql
query {
  allBooks {
    id
    title
    author {
      id
      name
    }
    category
    publishedDate
  }
}
```

### Get Book by ID

```graphql
query {
  bookById(id: 1) {
    id
    title
    author {
      id
      name
    }
    category
    publishedDate
  }
}
```

---

## 🔄 Notes

* The application currently **does not support mutations** because only the `QueryResolver` is active.
* Any mutation-related endpoints (`addBook`, `updateBook`, `deleteBook`) will return errors until a `MutationResolver` is added.

---

## 🔌 Technologies Used

* Java 17+
* Spring Boot 3.5.6
* Spring GraphQL 1.4.2
* H2/Postgres (if persistence is enabled)
* Maven

---

## 💪 Future Improvements

* Add `MutationResolver` for adding, updating, and deleting books.
* Add authentication/authorization.
* Add custom error handling.
* Expand GraphQL schema for Authors, Categories, and Users.
