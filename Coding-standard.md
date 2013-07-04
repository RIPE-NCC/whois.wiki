In general, we follow the standard Java Coding Standard: [Code Conventions for the Java Programming Language](http://www.oracle.com/technetwork/java/codeconv-138413.html), with the following exceptions.

### Code Format
* Wrap long lines where it makes sense (at a method call), with a maximum length of 120 characters or so.
* Don't include unnecessary comments, code should be self-documenting.
* Use readable variable names, which are descriptive of the purpose.
* Use braces in all conditional logic, even one-liners. (use K&R indent style).
* Don't embed tab characters, expand tabs to 4 spaces.
* Remove unused imports.

### 3rd Party Libraries
* Use Guava to create Maps, Lists and Sets (Maps.newHashMap(), Lists.newArrayList(), Sets.newHashSet()).
* Use Apache Commons for:
 * Validate - to validate parameter values (isNull, isTrue, etc.)
 * StringUtils - to validate String parameter value.

### File Naming Conventions
* Unit Test classes are named <Component>Test.java, located under src/test/java.
* Java Integration test classes are named <Functionality>TestIntegration.java, also under src/test/java.
* Groovy Integration tests are named <Functionality>Spec.groovy, under src/test/groovy.

### Testing
* Use Hamcrest assertions (ie assertThat(..., is(..)) instead of assertEquals(..,..))