package com.placeholder.extensions.postgresql;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PostgresConnection {

    /* -------- Mode -------- */
    @Builder.Default
    private Mode mode = Mode.PARAMS;

    /* -------- URL mode -------- */
    private String jdbcUrl;

    /* -------- PARAMS mode -------- */
    private String host;

    @Builder.Default
    private Integer port = 5432;

    private String database;

    @NotBlank
    private String username;

    @NotBlank
    private String password;

    /* -------- Optional -------- */
    private Boolean ssl;
    private String sslMode;
    private String applicationName;
    private Integer connectTimeout;
    private Integer socketTimeout;
    private Integer loginTimeout;
    private Boolean tcpKeepAlive;
    private String currentSchema;
    private String options;

    /* -------- Extensible -------- */
    @Builder.Default
    private Map<String, String> extra = new HashMap<>();


    public String toJdbcUrl() {
        return (mode == Mode.URL)
                ? require(jdbcUrl, "jdbcUrl required in URL mode")
                : buildParamUrl();
    }

    public Map<String, String> toParams() {
        Map<String, Object> raw = new HashMap<>();

        raw.put("ssl", ssl);
        raw.put("sslmode", sslMode);
        raw.put("ApplicationName", applicationName);
        raw.put("connectTimeout", connectTimeout);
        raw.put("socketTimeout", socketTimeout);
        raw.put("loginTimeout", loginTimeout);
        raw.put("tcpKeepAlive", tcpKeepAlive);
        raw.put("currentSchema", currentSchema);
        raw.put("options", options);

        return raw.entrySet().stream()
                .filter(e -> e.getValue() != null)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e -> String.valueOf(e.getValue())
                ));
    }


    private String buildParamUrl() {
        require(host, "host required");
        require(database, "database required");

        String base = String.format("jdbc:postgresql://%s:%d/%s", host, port, database);

        Map<String, String> params = toParams();

        if (params.isEmpty()) return base;

        String query = params.entrySet()
                .stream()
                .map(e -> e.getKey() + "=" + e.getValue())
                .collect(Collectors.joining("&"));

        return base + "?" + query;
    }

    private static <T> T require(T value, String message) {
        if (value == null || (value instanceof String s && s.isBlank())) {
            throw new IllegalStateException(message);
        }
        return value;
    }

    private static Map.Entry<String, Object> entry(String k, Object v) {
        return Map.entry(k, v);
    }

    public enum Mode {
        URL,
        PARAMS
    }
}
