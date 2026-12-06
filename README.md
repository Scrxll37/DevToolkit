# DevToolkit

DevToolkit is a small, beginner-friendly Java library of reusable algorithms and everyday utilities. It requires Java 17 or newer and has no runtime dependencies.

## Installation

Build and test from a local checkout:


```shell
mvn verify
```

To use it in another Maven project, install it to your local Maven repository:

```shell
mvn install
```

Then add this dependency to the consuming project's `pom.xml`:

```xml
<dependency>
    <groupId>io.github.scrxll37</groupId>
    <artifactId>devtoolkit</artifactId>
    <version>1.0.0</version>
</dependency>
```

## Usage

```java
import io.github.scrxll37.devtoolkit.algorithms.SearchAlgorithms;
import io.github.scrxll37.devtoolkit.math.MathUtils;
import io.github.scrxll37.devtoolkit.strings.StringUtils;
import io.github.scrxll37.devtoolkit.validation.ValidationUtils;

int position = SearchAlgorithms.binarySearch(new int[] {1, 3, 5, 7}, 5);
int[] sortedCopy = SearchAlgorithms.mergeSort(new int[] {4, 1, 3, 2});

boolean palindrome = StringUtils.isPalindrome("A man, a plan, a canal: Panama!");
var frequencies = StringUtils.wordFrequency("Hello, hello!");

long greatestCommonDivisor = MathUtils.gcd(54, 24);
long factorial = MathUtils.factorial(5);

boolean validEmail = ValidationUtils.isValidEmail("person@example.com");
boolean strongPassword = ValidationUtils.isStrongPassword("Strong123!");
```

### Behavior notes

- Binary and linear search return the first matching index, or `-1` if absent. Binary search expects ascending order.
- Merge sort returns a sorted copy and leaves the input array unchanged.
- Palindrome and anagram checks ignore case and non-alphanumeric characters. Word frequency lowercases words and treats punctuation as separators.
- Factorial and Fibonacci return `long`; negative inputs are rejected and arithmetic overflow throws `ArithmeticException`.
- Email validation checks a practical address format only; it does not verify that a mailbox exists. Password strength requires at least eight Unicode code points, including uppercase, lowercase, a digit, and a non-whitespace symbol.

## Project structure

```text
src/
  main/java/io/github/scrxll37/devtoolkit/
    algorithms/   Search and sorting algorithms
    math/         Integer math helpers
    strings/      String operations
    validation/   Input format and strength checks
  test/java/io/github/scrxll37/devtoolkit/
    ...           JUnit 5 tests for the public API
```

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md) for development and pull request guidance. Please also review [SECURITY.md](SECURITY.md) for vulnerability reports.

## License

This project is distributed under the MIT License. See [LICENSE](LICENSE).
