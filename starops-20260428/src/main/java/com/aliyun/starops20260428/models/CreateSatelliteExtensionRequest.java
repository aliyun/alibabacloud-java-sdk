// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class CreateSatelliteExtensionRequest extends TeaModel {
    /**
     * <p>The mode used for tools not listed in toolPolicies, including tools added later by the MCP server. Valid values: auto (automatic execution), hil (manual confirmation required before each execution), and disabled (unavailable). Default value: disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>disabled</p>
     */
    @NameInMap("defaultToolMode")
    public String defaultToolMode;

    /**
     * <p>The description of the extension. The description cannot exceed 1,024 bytes in length. Default value: an empty string.</p>
     * 
     * <strong>example:</strong>
     * <p>Internal Jira MCP service</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The display name. The name cannot exceed 512 bytes in length. Default value: an empty string.</p>
     * 
     * <strong>example:</strong>
     * <p>Jira</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>Specifies whether to enable the extension. Default value: true. If this parameter is set to false, the machine stops the extension.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("enabled")
    public Boolean enabled;

    /**
     * <p>The name of the extension. The name must be unique within the same environment agent. It must start with a lowercase letter and can contain only lowercase letters, digits, and hyphens (-). The name cannot exceed 32 characters in length. The name cannot be modified after creation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>jira</p>
     */
    @NameInMap("extensionName")
    public String extensionName;

    /**
     * <p>The connection configuration of the MCP server. This parameter is required when type is set to mcp. Only HTTP connections (Streamable HTTP or HTTP+SSE) are supported. The protocol version and transport method are automatically identified. Only the url, headers, and auth fields can be included.</p>
     */
    @NameInMap("mcp")
    public CreateSatelliteExtensionRequestMcp mcp;

    /**
     * <p>The mode settings for individual tools. A maximum of 256 items are allowed. The list can include tools that are not in the current tool catalog.</p>
     */
    @NameInMap("toolPolicies")
    public java.util.List<CreateSatelliteExtensionRequestToolPolicies> toolPolicies;

    /**
     * <p>The type of the extension. Only mcp is supported. The type cannot be modified after creation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>mcp</p>
     */
    @NameInMap("type")
    public String type;

    public static CreateSatelliteExtensionRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSatelliteExtensionRequest self = new CreateSatelliteExtensionRequest();
        return TeaModel.build(map, self);
    }

    public CreateSatelliteExtensionRequest setDefaultToolMode(String defaultToolMode) {
        this.defaultToolMode = defaultToolMode;
        return this;
    }
    public String getDefaultToolMode() {
        return this.defaultToolMode;
    }

    public CreateSatelliteExtensionRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateSatelliteExtensionRequest setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public CreateSatelliteExtensionRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public CreateSatelliteExtensionRequest setExtensionName(String extensionName) {
        this.extensionName = extensionName;
        return this;
    }
    public String getExtensionName() {
        return this.extensionName;
    }

    public CreateSatelliteExtensionRequest setMcp(CreateSatelliteExtensionRequestMcp mcp) {
        this.mcp = mcp;
        return this;
    }
    public CreateSatelliteExtensionRequestMcp getMcp() {
        return this.mcp;
    }

    public CreateSatelliteExtensionRequest setToolPolicies(java.util.List<CreateSatelliteExtensionRequestToolPolicies> toolPolicies) {
        this.toolPolicies = toolPolicies;
        return this;
    }
    public java.util.List<CreateSatelliteExtensionRequestToolPolicies> getToolPolicies() {
        return this.toolPolicies;
    }

    public CreateSatelliteExtensionRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public static class CreateSatelliteExtensionRequestMcpAuth extends TeaModel {
        /**
         * <p>The authentication information. Keys must be unique. When type is set to bearer, this parameter must include a token. The token cannot be empty, consist only of whitespace characters, or contain control characters. The token can include or omit the Bearer prefix. When type is set to basic, this parameter must include a username and a password. The username cannot be empty or contain colons (:) or control characters. The password cannot be empty or consist only of whitespace characters. Other keys are not used for authentication and are saved and returned as-is.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;token&quot;:&quot;example-token&quot;}</p>
         */
        @NameInMap("keyInfo")
        public java.util.Map<String, String> keyInfo;

        /**
         * <p>The authentication method. Valid values: bearer and basic. The value is case-insensitive. No authentication is performed when the value is an empty string. In this case, keyInfo must be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>bearer</p>
         */
        @NameInMap("type")
        public String type;

        public static CreateSatelliteExtensionRequestMcpAuth build(java.util.Map<String, ?> map) throws Exception {
            CreateSatelliteExtensionRequestMcpAuth self = new CreateSatelliteExtensionRequestMcpAuth();
            return TeaModel.build(map, self);
        }

        public CreateSatelliteExtensionRequestMcpAuth setKeyInfo(java.util.Map<String, String> keyInfo) {
            this.keyInfo = keyInfo;
            return this;
        }
        public java.util.Map<String, String> getKeyInfo() {
            return this.keyInfo;
        }

        public CreateSatelliteExtensionRequestMcpAuth setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class CreateSatelliteExtensionRequestMcp extends TeaModel {
        /**
         * <p>The authentication configuration for accessing the MCP server. No authentication is performed if this parameter is not passed or if type is an empty string. If this parameter is configured at the same time as Authorization in headers, the authentication information generated by this field takes precedence.</p>
         */
        @NameInMap("auth")
        public CreateSatelliteExtensionRequestMcpAuth auth;

        /**
         * <p>The additional request headers used when connecting to the MCP server. The key is the header name and the value is the header value. The name must conform to the HTTP token syntax, is case-insensitive, and cannot be repeated. A maximum of 16 headers are allowed, excluding Authorization. A single name cannot exceed 64 bytes, and a single value cannot exceed 4 KiB. The total size of the name and value cannot exceed 8 KiB, including Authorization. You cannot set the Host, Content-Length, Content-Type, Accept, Connection, Transfer-Encoding, Mcp-Session-Id, MCP-Protocol-Version, Mcp-Method, and Mcp-Name headers, or any headers that start with Mcp-Param-.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;X-Custom-Header&quot;:&quot;example-value&quot;}</p>
         */
        @NameInMap("headers")
        public java.util.Map<String, String> headers;

        /**
         * <p>The URL of the MCP server. This parameter is required when type is set to mcp. The URL must be an absolute URL that starts with http:// or https:// in lowercase. It cannot exceed 2,048 bytes in length and cannot contain user information (user:pass@) or fragments (#). Credentials must be placed in auth or headers.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://mcp.example.com/mcp">https://mcp.example.com/mcp</a></p>
         */
        @NameInMap("url")
        public String url;

        public static CreateSatelliteExtensionRequestMcp build(java.util.Map<String, ?> map) throws Exception {
            CreateSatelliteExtensionRequestMcp self = new CreateSatelliteExtensionRequestMcp();
            return TeaModel.build(map, self);
        }

        public CreateSatelliteExtensionRequestMcp setAuth(CreateSatelliteExtensionRequestMcpAuth auth) {
            this.auth = auth;
            return this;
        }
        public CreateSatelliteExtensionRequestMcpAuth getAuth() {
            return this.auth;
        }

        public CreateSatelliteExtensionRequestMcp setHeaders(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

        public CreateSatelliteExtensionRequestMcp setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

    public static class CreateSatelliteExtensionRequestToolPolicies extends TeaModel {
        /**
         * <p>The mode of the tool. Valid values: auto (automatic execution), hil (manual confirmation required before each execution), and disabled (unavailable).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>auto</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>The name of the tool, which is obtained from the tool catalog returned by FetchSatelliteExtensionTools. The name cannot be empty, cannot exceed 256 bytes in length, and cannot contain control characters. The name must be unique within the list.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>search_issues</p>
         */
        @NameInMap("toolName")
        public String toolName;

        public static CreateSatelliteExtensionRequestToolPolicies build(java.util.Map<String, ?> map) throws Exception {
            CreateSatelliteExtensionRequestToolPolicies self = new CreateSatelliteExtensionRequestToolPolicies();
            return TeaModel.build(map, self);
        }

        public CreateSatelliteExtensionRequestToolPolicies setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public CreateSatelliteExtensionRequestToolPolicies setToolName(String toolName) {
            this.toolName = toolName;
            return this;
        }
        public String getToolName() {
            return this.toolName;
        }

    }

}
