## Lab 6 Reflection

1. **The Vanishing Act:**
Spring Data JPA automatically generates repository implementations based on method names. 
No manual code needed.

2. **The Power of Annotations:** 
Without @Service, Spring wouldn't detect the class as a bean - dependency injection would fail.

3. **Constructor Injection vs. New:**
Constructor injection allows Spring to manage dependencies; 'new' creates tight coupling.

4. **Profiles vs. Lab 5 Menu:** 
Profiles are declarative and environment-specific, making deployment simpler.

5. **Nested Dependency Injection:** 
Spring automatically injects DiscountService into BookstoreService.