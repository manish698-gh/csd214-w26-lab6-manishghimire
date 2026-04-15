## Lab 7 Reflection Questions

### 1. The Hidden ID
What would happen if you forgot to include `<input type="hidden" th:field="*{id}" />` when editing an existing magazine?

**Answer:** Without the hidden ID field, Spring would create a NEW magazine instead of updating the existing one, resulting in duplicate records.

### 2. The PRG Pattern
Why does our save method return "redirect:/magazines" instead of just returning the "magazine-list" HTML template directly?

**Answer:** The Post/Redirect/Get pattern prevents duplicate form submissions when users refresh the page. It redirects to a GET request after a POST.

### 3. Data Binding
What is the purpose of the @ModelAttribute annotation?

**Answer:** @ModelAttribute automatically maps HTML form fields to Java object properties, saving manual request parameter extraction.

### 4. Fragments
What is the primary benefit of the th:replace fragment approach?

**Answer:** Fragments provide a single source of truth for common UI elements. Change one file, update all pages.

### 5. Spring Profiles (Part F)
Why is it a security risk to hardcode MySQL credentials in application.properties?

**Answer:** Credentials would be committed to version control, visible to anyone with repo access, and mixing environments becomes risky.