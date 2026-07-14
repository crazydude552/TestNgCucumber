package config;

public class EnvironmentConfig {
    private String url;
    private LoginFormConfig loginForm; // Maps to the nested JSON object

    // Getters and Setters
    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public LoginFormConfig getLoginForm() { return loginForm; }
    public void setLoginForm(LoginFormConfig loginForm) { this.loginForm = loginForm; }
}