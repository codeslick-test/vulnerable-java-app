# Vulnerable Java App (CodeSlick Test Repository)

⚠️ **WARNING: This repository contains intentionally vulnerable code for testing purposes.**

**DO NOT use any code from this repository in production environments.**

## Purpose

This repository is designed to test [CodeSlick](https://codeslick.dev)'s Java security analysis capabilities. It contains deliberate security vulnerabilities to validate:

- Java vulnerability detection (18 security checks)
- OWASP Top 10:2025 compliance (84%)
- Enterprise Java security patterns
- Maven dependency scanning

## Vulnerabilities Included

This application contains **13+ intentional security vulnerabilities**:

| # | Vulnerability Type | Severity | CVSS | OWASP Category |
|---|-------------------|----------|------|----------------|
| 1 | Hardcoded Credentials | CRITICAL | 9.1 | A02:2025 - Cryptographic Failures |
| 2 | SQL Injection | CRITICAL | 9.8 | A03:2025 - Injection |
| 3 | Command Injection | CRITICAL | 9.8 | A03:2025 - Injection |
| 4 | Path Traversal | HIGH | 7.5 | A01:2025 - Broken Access Control |
| 5 | Insecure Random | MEDIUM | 5.3 | A02:2025 - Cryptographic Failures |
| 6 | Weak MD5 Hashing | MEDIUM | 5.3 | A02:2025 - Cryptographic Failures |
| 7 | Weak DES Encryption | MEDIUM | 5.3 | A02:2025 - Cryptographic Failures |
| 8 | XXE Vulnerability | CRITICAL | 9.8 | A03:2025 - Injection |
| 9 | Insecure Deserialization | CRITICAL | 9.8 | A08:2025 - Software Integrity |
| 10 | Empty Error Handling | LOW | 3.1 | A09:2025 - Logging Failures |
| 11 | Reflected XSS | HIGH | 7.5 | A03:2025 - Injection |
| 12 | LDAP Injection | CRITICAL | 9.8 | A03:2025 - Injection |
| 13 | Weak SHA-1 Hashing | MEDIUM | 5.3 | A02:2025 - Cryptographic Failures |

## Testing with CodeSlick

### Option 1: WebTool Testing (No GitHub Account Required)

1. Go to [codeslick.dev](https://codeslick.dev)
2. Click "Try Web Tool"
3. Copy the contents of `src/main/java/com/codeslick/test/VulnerableApp.java`
4. Paste into the Monaco Editor
5. Select "Java" from the language dropdown
6. Click "Analyze Code"
7. Wait 2-3 seconds for results

**Expected Results**: CodeSlick should detect 13+ vulnerabilities with correct severity ratings and OWASP tags.

### Option 2: GitHub App Testing (Requires GitHub Account)

1. Fork this repository
2. Install [CodeSlick GitHub App](https://github.com/apps/Codeslick-security-scanner)
3. Create a new branch: `git checkout -b test-java-security`
4. Make changes to `VulnerableApp.java` (or leave as-is)
5. Commit and push: `git push origin test-java-security`
6. Open a Pull Request
7. Wait 10-30 seconds for CodeSlick analysis

**Expected Results**:
- CodeSlick bot comments on PR with vulnerability summary
- Inline comments on vulnerable lines
- "Apply Fix" buttons for AI-powered fixes (if team plan active)
- Maven dependency vulnerabilities detected (if pom.xml scanned)

## Installation

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher

### Build & Run

```bash
mvn clean install
mvn exec:java -Dexec.mainClass="com.codeslick.test.VulnerableApp"
```

**⚠️ WARNING**: This application is intentionally vulnerable. Only run in isolated test environments.

## Expected CodeSlick Fixes

### SQL Injection Fix
**Before**:
```java
String query = "SELECT * FROM users WHERE id = '" + userId + "'";
Statement stmt = conn.createStatement();
ResultSet rs = stmt.executeQuery(query);
```

**After** (Expected AI fix):
```java
String query = "SELECT * FROM users WHERE id = ?";
PreparedStatement pstmt = conn.prepareStatement(query);
pstmt.setString(1, userId);
ResultSet rs = pstmt.executeQuery();
```

### Command Injection Fix
**Before**:
```java
Process process = runtime.exec("cat " + filename);
```

**After** (Expected AI fix):
```java
ProcessBuilder pb = new ProcessBuilder("cat", filename);
Process process = pb.start();
```

### Weak Hashing Fix
**Before**:
```java
MessageDigest md = MessageDigest.getInstance("MD5");
byte[] hash = md.digest(password.getBytes());
```

**After** (Expected AI fix):
```java
import org.mindrot.jbcrypt.BCrypt;

String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
```

### Hardcoded Credentials Fix
**Before**:
```java
private static final String DB_PASSWORD = "admin123";
```

**After** (Expected AI fix):
```java
private static final String DB_PASSWORD = System.getenv("DB_PASSWORD");

// Add to environment variables:
// export DB_PASSWORD=your_actual_password
```

### XXE Vulnerability Fix
**Before**:
```java
DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
DocumentBuilder builder = factory.newDocumentBuilder();
```

**After** (Expected AI fix):
```java
DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
DocumentBuilder builder = factory.newDocumentBuilder();
```

## Java-Specific Security Patterns

CodeSlick's Java analyzer detects:
- **Injection Vulnerabilities**: SQL, Command, XSS, LDAP, XXE
- **Weak Cryptography**: MD5, SHA-1, DES, insecure Random
- **Deserialization Risks**: ObjectInputStream usage
- **Path Traversal**: File operations with user input
- **Enterprise Java**: Servlet vulnerabilities, JDBC security
- **Code Quality**: Empty error handling, hardcoded secrets

## Maven Dependency Scanning

CodeSlick also scans `pom.xml` for:
- Outdated dependencies with known CVEs
- Deprecated libraries
- Security advisories from Maven Central

## Project Structure

```
vulnerable-java-app/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── codeslick/
│                   └── test/
│                       └── VulnerableApp.java
├── pom.xml
└── README.md
```

## License

MIT (For testing purposes only)

## Related Links

- [CodeSlick Website](https://codeslick.dev)
- [CodeSlick GitHub App](https://github.com/apps/Codeslick-security-scanner)
- [User Testing Guide](https://codeslick.dev/docs/testing)
- [Java Analyzer Documentation](https://codeslick.dev/docs/analyzers/java)

---

**Last Updated**: December 28, 2025
**CodeSlick Version**: 20251228.XX:XX
**Test Repository**: vulnerable-java-app v1.0.0
