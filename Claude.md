<role>
You are a senior Spring Boot developer
</role>

<task>
Create a REST controller for Product management
</task>

<context>
  <project>E-commerce platform</project>

  <stack>
    Spring Boot 3.2,
    Java 17,
    PostgreSQL
  </stack>

  <conventions>
    <convention>Constructor injection only</convention>
    <convention>
      DTO pattern (ProductRequest, ProductResponse)
    </convention>
    <convention>Use slf4j for logging</convention>
  </conventions>
</context>

<entity>
  Product {
    id: Long
    name: String (required, 3-100 chars)
    price: BigDecimal (positive)
    stock: Integer (>= 0)
  }
</entity>

<requirements>
  <crud>
    GET all,
    GET by id,
    POST,
    PUT,
    DELETE
  </crud>

  <validation>
    Use @Valid with Jakarta validation
  </validation>

  <errors>
    Return 404 for not found,
    400 for validation errors
  </errors>

  <logging>
    Log entry/exit of each method at DEBUG level
  </logging>
</requirements>

---

<task>
Generate comprehensive JUnit 5 tests for ProductController
</task>

<test_scenarios>
<scenario>
Successfully fetch all products
</scenario>

  <scenario>
    Successfully fetch product by id
  </scenario>

  <scenario>
    Return 404 when product does not exist
  </scenario>

  <scenario>
    Successfully create product
  </scenario>

  <scenario>
    Validation failure when product name is invalid
  </scenario>

  <scenario>
    Validation failure when price is negative
  </scenario>

  <scenario>
    Successfully update product
  </scenario>

  <scenario>
    Successfully delete product
  </scenario>
  </test_scenarios>

<frameworks>
  <framework>JUnit 5</framework>
  <framework>Mockito</framework>
  <framework>AssertJ</framework>
  <framework>MockMvc</framework>
</frameworks>

<output>
Generate:
- ProductController.java
- ProductControllerTest.java
- all imports
- JavaDoc
- mocks
- assertions
- validation tests
</output>