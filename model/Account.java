package airline.model;

import airline.enums.AccountStatus;

public class Account {
    private String id;
    private String password;
    private AccountStatus status;

    public Account(String id, String password) {
        this.id       = id;
        this.password = password;
        this.status   = AccountStatus.ACTIVE;
    }

    // Getters
    public String getId()              { return id; }
    public AccountStatus getStatus()   { return status; }

    // Setters
    public void setStatus(AccountStatus status) { this.status = status; }

    /**
     * Resets the account password.
     * In a real system this would validate the old password and apply security rules.
     *
     * @param newPassword the new password to set
     * @return true if the password was reset successfully
     */
    public boolean resetPassword(String newPassword) {
        if (newPassword == null || newPassword.isEmpty()) {
            System.out.println("Password reset failed: new password cannot be empty.");
            return false;
        }
        this.password = newPassword;
        System.out.println("Password reset successfully for account: " + id);
        return true;
    }

    @Override
    public String toString() {
        return "Account{id='" + id + "', status=" + status + "}";
    }
}
