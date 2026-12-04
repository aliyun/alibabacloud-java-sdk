// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class UpdateSatelliteExtensionRequest extends TeaModel {
    /**
     * <p>The mode used for tools not listed in toolPolicies, including tools added later by the MCP server. Valid values: auto (automatic execution), hil (manual confirmation required before each execution), or disabled (unavailable). If not provided, it reverts to the default value disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>disabled</p>
     */
    @NameInMap("defaultToolMode")
    public String defaultToolMode;

    /**
     * <p>The description of the extension. It can be up to 1,024 bytes in length. If not provided, it reverts to the default value, which is an empty string.</p>
     * 
     * <strong>example:</strong>
     * <p>Internal Jira MCP service</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The display name. It can be up to 512 bytes in length. If not provided, it reverts to the default value, which is an empty string.</p>
     * 
     * <strong>example:</strong>
     * <p>Jira</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>Specifies whether to enable the extension. If not provided, it reverts to the default value true. If set to false, the machine stops the extension.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("enabled")
    public Boolean enabled;

    /**
     * <p>The name of the extension. This parameter is optional. If provided, it must be the same as the extensionName in the path.</p>
     * 
     * <strong>example:</strong>
     * <p>jira</p>
     */
    @NameInMap("extensionName")
    public String extensionName;

    /**
     * <p>The connection configuration of the MCP server. This parameter is required when the extension type is mcp. Currently, only HTTP (Streamable HTTP or HTTP+SSE) connections are supported. The protocol version and transport method are automatically identified. Only the url, headers, and auth fields can be included.</p>
     */
    @NameInMap("mcp")
    public UpdateSatelliteExtensionRequestMcp mcp;

    /**
     * <p>The mode settings for individual tools. A maximum of 256 items are allowed, which completely replace the original list. It can include tools that are not in the current tool catalog. If not provided, the list is cleared.</p>
     */
    @NameInMap("toolPolicies")
    public java.util.List<UpdateSatelliteExtensionRequestToolPolicies> toolPolicies;

    /**
     * <p>The type of the extension. This parameter is optional. If provided, it must be the same as the type specified when the extension was created.</p>
     * 
     * <strong>example:</strong>
     * <p>mcp</p>
     */
    @NameInMap("type")
    public String type;

    public static UpdateSatelliteExtensionRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateSatelliteExtensionRequest self = new UpdateSatelliteExtensionRequest();
        return TeaModel.build(map, self);
    }

    public UpdateSatelliteExtensionRequest setDefaultToolMode(String defaultToolMode) {
        this.defaultToolMode = defaultToolMode;
        return this;
    }
    public String getDefaultToolMode() {
        return this.defaultToolMode;
    }

    public UpdateSatelliteExtensionRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateSatelliteExtensionRequest setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public UpdateSatelliteExtensionRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public UpdateSatelliteExtensionRequest setExtensionName(String extensionName) {
        this.extensionName = extensionName;
        return this;
    }
    public String getExtensionName() {
        return this.extensionName;
    }

    public UpdateSatelliteExtensionRequest setMcp(UpdateSatelliteExtensionRequestMcp mcp) {
        this.mcp = mcp;
        return this;
    }
    public UpdateSatelliteExtensionRequestMcp getMcp() {
        return this.mcp;
    }

    public UpdateSatelliteExtensionRequest setToolPolicies(java.util.List<UpdateSatelliteExtensionRequestToolPolicies> toolPolicies) {
        this.toolPolicies = toolPolicies;
        return this;
    }
    public java.util.List<UpdateSatelliteExtensionRequestToolPolicies> getToolPolicies() {
        return this.toolPolicies;
    }

    public UpdateSatelliteExtensionRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public static class UpdateSatelliteExtensionRequestMcpAuth extends TeaModel {
        /**
         * <p>The authentication information. Keys cannot be repeated. If the type is bearer, it must include a token. The token cannot be empty, consist only of whitespace characters, or contain control characters, and can include or omit the Bearer prefix. If the type is basic, it must include a username and a password. The username cannot be empty and cannot contain colons (:) or control characters. The password cannot be empty or consist only of whitespace characters. Other keys do not participate in authentication and are saved and returned as-is.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;token&quot;:&quot;example-token&quot;}</p>
         */
        @NameInMap("keyInfo")
        public java.util.Map<String, String> keyInfo;

        /**
         * <p>The authentication method: bearer or basic, case-insensitive. If it is an empty string, no authentication is performed, and keyInfo must be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>bearer</p>
         */
        @NameInMap("type")
        public String type;

        public static UpdateSatelliteExtensionRequestMcpAuth build(java.util.Map<String, ?> map) throws Exception {
            UpdateSatelliteExtensionRequestMcpAuth self = new UpdateSatelliteExtensionRequestMcpAuth();
            return TeaModel.build(map, self);
        }

        public UpdateSatelliteExtensionRequestMcpAuth setKeyInfo(java.util.Map<String, String> keyInfo) {
            this.keyInfo = keyInfo;
            return this;
        }
        public java.util.Map<String, String> getKeyInfo() {
            return this.keyInfo;
        }

        public UpdateSatelliteExtensionRequestMcpAuth setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class UpdateSatelliteExtensionRequestMcp extends TeaModel {
        /**
         * <p>The authentication configuration for accessing the MCP server. If not provided or if type is an empty string, no authentication is performed. If configured simultaneously with Authorization in headers, the authentication information generated by this field takes precedence. If not provided, the original authentication configuration is cleared.</p>
         */
        @NameInMap("auth")
        public UpdateSatelliteExtensionRequestMcpAuth auth;

        /**
         * <p>The additional request headers added when connecting to the MCP server. The key is the header name and the value is the header value. The name must comply with the HTTP token syntax, is case-insensitive, and cannot be repeated. A maximum of 16 headers are allowed, excluding Authorization. A single name can be up to 64 bytes in length, and a single value can be up to 4 KiB. The total size of the name and value cannot exceed 8 KiB, including Authorization. You cannot set the Host, Content-Length, Content-Type, Accept, Connection, Transfer-Encoding, Mcp-Session-Id, MCP-Protocol-Version, Mcp-Method, Mcp-Name headers, or headers that start with Mcp-Param-. If not provided, the original request headers are cleared.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;X-Custom-Header&quot;:&quot;example-value&quot;}</p>
         */
        @NameInMap("headers")
        public java.util.Map<String, String> headers;

        /**
         * <p>The URL of the MCP server. This parameter is required when the extension type is mcp. It must be an absolute URL that starts with http:// or https:// in lowercase. It can be up to 2,048 bytes in length and cannot contain user information (user:pass@) or fragments (#). Credentials must be placed in auth or headers.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://mcp.example.com/mcp">https://mcp.example.com/mcp</a></p>
         */
        @NameInMap("url")
        public String url;

        public static UpdateSatelliteExtensionRequestMcp build(java.util.Map<String, ?> map) throws Exception {
            UpdateSatelliteExtensionRequestMcp self = new UpdateSatelliteExtensionRequestMcp();
            return TeaModel.build(map, self);
        }

        public UpdateSatelliteExtensionRequestMcp setAuth(UpdateSatelliteExtensionRequestMcpAuth auth) {
            this.auth = auth;
            return this;
        }
        public UpdateSatelliteExtensionRequestMcpAuth getAuth() {
            return this.auth;
        }

        public UpdateSatelliteExtensionRequestMcp setHeaders(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

        public UpdateSatelliteExtensionRequestMcp setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

    public static class UpdateSatelliteExtensionRequestToolPolicies extends TeaModel {
        /**
         * <p>The mode of the tool. Valid values: auto (automatic execution), hil (manual confirmation required before each execution), or disabled (unavailable).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>auto</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>The name of the tool, which is obtained from the tool catalog returned by FetchSatelliteExtensionTools. It cannot be empty, can be up to 256 bytes in length, cannot contain control characters, and cannot be repeated in the list.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>search_issues</p>
         */
        @NameInMap("toolName")
        public String toolName;

        public static UpdateSatelliteExtensionRequestToolPolicies build(java.util.Map<String, ?> map) throws Exception {
            UpdateSatelliteExtensionRequestToolPolicies self = new UpdateSatelliteExtensionRequestToolPolicies();
            return TeaModel.build(map, self);
        }

        public UpdateSatelliteExtensionRequestToolPolicies setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public UpdateSatelliteExtensionRequestToolPolicies setToolName(String toolName) {
            this.toolName = toolName;
            return this;
        }
        public String getToolName() {
            return this.toolName;
        }

    }

}
