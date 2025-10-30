import java.sql.*;
import java.util.Scanner;

public record AccountManager(Connection connection, Scanner scanner) {

    public void credit_money(long account_number) throws SQLException {
        scanner.nextLine();
        System.out.print("Enter Amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter Security Pin: ");
        String security_pin = scanner.nextLine();

        try {
            connection.setAutoCommit(false);

            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM Accounts WHERE account_number = ? AND security_pin = ?");
            preparedStatement.setLong(1, account_number);
            preparedStatement.setString(2, security_pin);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                String credit_query = "UPDATE Accounts SET balance = balance + ? WHERE account_number = ?";
                PreparedStatement ps = connection.prepareStatement(credit_query);
                ps.setDouble(1, amount);
                ps.setLong(2, account_number);
                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Rs." + amount + " credited successfully!");
                    connection.commit();
                } else {
                    connection.rollback();
                    System.out.println("Transaction failed!");
                }
            } else {
                System.out.println("Invalid Security Pin!");
            }

        } catch (SQLException e) {
            connection.rollback();
            e.printStackTrace();
        } finally {
            connection.setAutoCommit(true);
        }
    }

    public void debit_money(long account_number) throws SQLException {
        scanner.nextLine();
        System.out.print("Enter Amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter Security Pin: ");
        String security_pin = scanner.nextLine();

        try {
            connection.setAutoCommit(false);

            PreparedStatement ps = connection.prepareStatement("SELECT * FROM Accounts WHERE account_number = ? AND security_pin = ?");
            ps.setLong(1, account_number);
            ps.setString(2, security_pin);
            ResultSet resultSet = ps.executeQuery();

            if (resultSet.next()) {
                double balance = resultSet.getDouble("balance");
                if (amount <= balance) {
                    PreparedStatement update = connection.prepareStatement("UPDATE Accounts SET balance = balance - ? WHERE account_number = ?");
                    update.setDouble(1, amount);
                    update.setLong(2, account_number);
                    if (update.executeUpdate() > 0) {
                        System.out.println("Rs." + amount + " debited successfully!");
                        connection.commit();
                    } else {
                        System.out.println("Transaction failed!");
                        connection.rollback();
                    }
                } else {
                    System.out.println("Insufficient balance!");
                }
            } else {
                System.out.println("Invalid Security Pin!");
            }

        } catch (SQLException e) {
            connection.rollback();
            e.printStackTrace();
        } finally {
            connection.setAutoCommit(true);
        }
    }

    public void transfer_money(long sender_account_number) throws SQLException {
        scanner.nextLine();
        System.out.print("Enter Receiver Account Number: ");
        long receiver_account_number = scanner.nextLong();
        System.out.print("Enter Amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Enter Security Pin: ");
        String security_pin = scanner.nextLine();

        try {
            connection.setAutoCommit(false);

            PreparedStatement ps = connection.prepareStatement("SELECT * FROM Accounts WHERE account_number = ? AND security_pin = ?");
            ps.setLong(1, sender_account_number);
            ps.setString(2, security_pin);
            ResultSet resultSet = ps.executeQuery();

            if (resultSet.next()) {
                double balance = resultSet.getDouble("balance");
                if (amount <= balance) {
                    PreparedStatement debit = connection.prepareStatement("UPDATE Accounts SET balance = balance - ? WHERE account_number = ?");
                    PreparedStatement credit = connection.prepareStatement("UPDATE Accounts SET balance = balance + ? WHERE account_number = ?");
                    debit.setDouble(1, amount);
                    debit.setLong(2, sender_account_number);
                    credit.setDouble(1, amount);
                    credit.setLong(2, receiver_account_number);

                    if (debit.executeUpdate() > 0 && credit.executeUpdate() > 0) {
                        connection.commit();
                        System.out.println("Rs." + amount + " transferred successfully!");
                    } else {
                        connection.rollback();
                        System.out.println("Transaction failed!");
                    }
                } else {
                    System.out.println("Insufficient balance!");
                }
            } else {
                System.out.println("Invalid Security Pin!");
            }

        } catch (SQLException e) {
            connection.rollback();
            e.printStackTrace();
        } finally {
            connection.setAutoCommit(true);
        }
    }

    public void getBalance(long account_number) {
        scanner.nextLine();
        System.out.print("Enter Security Pin: ");
        String security_pin = scanner.nextLine();

        String query = "SELECT balance FROM Accounts WHERE account_number = ? AND security_pin = ?";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setLong(1, account_number);
            ps.setString(2, security_pin);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("Balance: Rs." + rs.getDouble("balance"));
            } else {
                System.out.println("Invalid Security Pin!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
