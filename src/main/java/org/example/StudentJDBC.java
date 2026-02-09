package org.example;
import java.sql.*;

public class StudentJDBC {

    // Database details
    static final String URL = "jdbc:mysql://localhost:3306/student_db";
    static final String USER = "root";
    static final String PASS = "1234";

    public static void main(String[] args) {

        try {
            // 1️⃣ Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2️⃣ Create Connection
            Connection con = DriverManager.getConnection(URL, USER, PASS);

            // ================= INSERT USER =================
            String userSql = "INSERT INTO user (username, email) VALUES (?, ?)";
            PreparedStatement psUser = con.prepareStatement(userSql);
            psUser.setString(1, "Amit");
            psUser.setString(2, "amit@gmail.com");
            psUser.executeUpdate();

            // ================= INSERT QUESTION =================
            String questionSql =
                    "INSERT INTO question (question_text, user_id) VALUES (?, ?)";
            PreparedStatement psQuestion = con.prepareStatement(questionSql);
            psQuestion.setString(1, "What is JDBC?");
            psQuestion.setInt(2, 1);   // user_id
            psQuestion.executeUpdate();

            // ================= INSERT ANSWER =================
            String answerSql =
                    "INSERT INTO answer (answer_text, question_id, user_id) VALUES (?, ?, ?)";
            PreparedStatement psAnswer = con.prepareStatement(answerSql);
            psAnswer.setString(1, "JDBC is used to connect Java with database");
            psAnswer.setInt(2, 1);     // question_id
            psAnswer.setInt(3, 1);     // user_id
            psAnswer.executeUpdate();

            // ================= FETCH DATA =================
            String fetchSql = """
                SELECT u.username,
                       q.question_text,
                       a.answer_text
                FROM user u
                JOIN question q ON u.user_id = q.user_id
                JOIN answer a ON q.question_id = a.question_id
            """;

            PreparedStatement psFetch = con.prepareStatement(fetchSql);
            ResultSet rs = psFetch.executeQuery();

            System.out.println("\n----- STUDENT Q&A DATA -----");
            while (rs.next()) {
                System.out.println("User     : " + rs.getString("username"));
                System.out.println("Question : " + rs.getString("question_text"));
                System.out.println("Answer   : " + rs.getString("answer_text"));
                System.out.println("---------------------------");
            }

            // 3️⃣ Close Connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
