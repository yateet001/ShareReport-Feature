package com.visa.Embed.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

public class DatasourceConnectionDetails {

    @JsonProperty("server")
    private String server;

    @JsonProperty("database")
    private String database;

    @JsonProperty("url")
    private String url;

    @JsonProperty("path")
    private String path;

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("account")
    private String account;

    @JsonProperty("domain")
    private String domain;

    @JsonProperty("emailAddress")
    private String emailAddress;

    @JsonProperty("loginServer")
    private String loginServer;

    @JsonProperty("classInfo")
    private String classInfo;

    // Default constructor
    public DatasourceConnectionDetails() {
    }

    // Parameterized constructor
    public DatasourceConnectionDetails(String server, String database, String url, String path,
                                       String kind, String account, String domain, String emailAddress,
                                       String loginServer, String classInfo) {
        this.server = server;
        this.database = database;
        this.url = url;
        this.path = path;
        this.kind = kind;
        this.account = account;
        this.domain = domain;
        this.emailAddress = emailAddress;
        this.loginServer = loginServer;
        this.classInfo = classInfo;
    }

    // Getters and Setters
    public String getServer() { return server; }
    public void setServer(String server) { this.server = server; }

    public String getDatabase() { return database; }
    public void setDatabase(String database) { this.database = database; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }

    public String getKind() { return kind; }
    public void setKind(String kind) { this.kind = kind; }

    public String getAccount() { return account; }
    public void setAccount(String account) { this.account = account; }

    public String getDomain() { return domain; }
    public void setDomain(String domain) { this.domain = domain; }

    public String getEmailAddress() { return emailAddress; }
    public void setEmailAddress(String emailAddress) { this.emailAddress = emailAddress; }

    public String getLoginServer() { return loginServer; }
    public void setLoginServer(String loginServer) { this.loginServer = loginServer; }

    public String getClassInfo() { return classInfo; }
    public void setClassInfo(String classInfo) { this.classInfo = classInfo; }

    // equals & hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DatasourceConnectionDetails)) return false;
        DatasourceConnectionDetails that = (DatasourceConnectionDetails) o;
        return Objects.equals(server, that.server) &&
               Objects.equals(database, that.database) &&
               Objects.equals(url, that.url) &&
               Objects.equals(path, that.path) &&
               Objects.equals(kind, that.kind) &&
               Objects.equals(account, that.account) &&
               Objects.equals(domain, that.domain) &&
               Objects.equals(emailAddress, that.emailAddress) &&
               Objects.equals(loginServer, that.loginServer) &&
               Objects.equals(classInfo, that.classInfo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(server, database, url, path, kind, account, domain, emailAddress, loginServer, classInfo);
    }

    @Override
    public String toString() {
        return "DatasourceConnectionDetails{" +
                "server='" + server + '\'' +
                ", database='" + database + '\'' +
                ", url='" + url + '\'' +
                ", path='" + path + '\'' +
                ", kind='" + kind + '\'' +
                ", account='" + account + '\'' +
                ", domain='" + domain + '\'' +
                ", emailAddress='" + emailAddress + '\'' +
                ", loginServer='" + loginServer + '\'' +
                ", classInfo='" + classInfo + '\'' +
                '}';
    }
}
