package com.codeslick.test;

/**
 * WARNING: This code contains intentional security vulnerabilities for testing purposes
 * DO NOT use in production
 */

import java.io.*;
import java.sql.*;
import java.security.*;
import java.util.Random;
import javax.crypto.Cipher;
import javax.servlet.http.*;
import javax.xml.parsers.*;
import org.xml.sax.InputSource;

public class VulnerableApp extends HttpServlet {

    // Vulnerability 1: Hardcoded credentials (CRITICAL - CVSS 9.1)
    private static final String API_KEY = "sk-prod-1234567890abcdefghijklmnop";
    private static final String DB_PASSWORD = "admin123";
    private static final String SECRET_TOKEN = "supersecrettoken12345";

    // Vulnerability 2: SQL Injection (CRITICAL - CVSS 9.8)
    public void getUserById(String userId) throws SQLException {
        Connection conn = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/testdb",
            "root",
            DB_PASSWORD
        );

        String query = "SELECT * FROM users WHERE id = '" + userId + "'";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(query);
    }

    // Vulnerability 3: Command Injection (CRITICAL - CVSS 9.8)
    public String executeCommand(String filename) throws IOException {
        Runtime runtime = Runtime.getRuntime();
        Process process = runtime.exec("cat " + filename);

        BufferedReader reader = new BufferedReader(
            new InputStreamReader(process.getInputStream())
        );

        StringBuilder output = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            output.append(line);
        }
        return output.toString();
    }

    // Vulnerability 4: Path Traversal (HIGH - CVSS 7.5)
    public String readFile(String filepath) throws IOException {
        File file = new File(filepath);
        FileReader reader = new FileReader(file);
        BufferedReader bufferedReader = new BufferedReader(reader);

        StringBuilder content = new StringBuilder();
        String line;
        while ((line = bufferedReader.readLine()) != null) {
            content.append(line);
        }
        return content.toString();
    }

    // Vulnerability 5: Insecure Random (MEDIUM - CVSS 5.3)
    public String generateToken() {
        Random random = new Random();
        return String.valueOf(random.nextInt());
    }

    // Vulnerability 6: Weak MD5 Hashing (MEDIUM - CVSS 5.3)
    public String hashPassword(String password) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] hash = md.digest(password.getBytes());
        StringBuilder hexString = new StringBuilder();
        for (byte b : hash) {
            hexString.append(String.format("%02x", b));
        }
        return hexString.toString();
    }

    // Vulnerability 7: Weak DES Encryption (MEDIUM - CVSS 5.3)
    public byte[] encryptData(String data) throws Exception {
        Cipher cipher = Cipher.getInstance("DES");
        // Using weak DES algorithm
        return cipher.doFinal(data.getBytes());
    }

    // Vulnerability 8: XXE Vulnerability (CRITICAL - CVSS 9.8)
    public void parseXML(String xmlContent) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        builder.parse(new InputSource(new StringReader(xmlContent)));
    }

    // Vulnerability 9: Insecure Deserialization (CRITICAL - CVSS 9.8)
    public Object deserializeObject(byte[] data) throws Exception {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        ObjectInputStream ois = new ObjectInputStream(bis);
        return ois.readObject();
    }

    // Vulnerability 10: Missing error handling (LOW - CVSS 3.1)
    public void processData() {
        try {
            riskyOperation();
        } catch (Exception e) {
            // Empty catch block - swallows all errors
        }
    }

    // Vulnerability 11: Reflected XSS (HIGH - CVSS 7.5)
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String userInput = request.getParameter("input");
        response.getWriter().println("<html><body>" + userInput + "</body></html>");
    }

    // Vulnerability 12: LDAP Injection (CRITICAL - CVSS 9.8)
    public void searchLDAP(String username) throws Exception {
        String filter = "(uid=" + username + ")";
        // Direct concatenation allows LDAP injection
        // LdapContext.search() would use this filter
    }

    // Helper method for demonstration
    private void riskyOperation() throws Exception {
        // Simulated risky operation
        throw new Exception("Something went wrong");
    }

    // Main database connection method
    public Connection connectToDatabase() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/testdb",
            "root",
            DB_PASSWORD  // Hardcoded password
        );
    }

    // Vulnerability 13: Weak SHA-1 Hashing (MEDIUM - CVSS 5.3)
    public String hashWithSHA1(String input) throws NoSuchAlgorithmException {
        MessageDigest sha1 = MessageDigest.getInstance("SHA-1");
        byte[] hash = sha1.digest(input.getBytes());
        return new String(hash);
    }

    public static void main(String[] args) {
        System.out.println("Vulnerable Java Application - For Testing Only");
        System.out.println("API Key: " + API_KEY);  // Logging secrets
    }
}
