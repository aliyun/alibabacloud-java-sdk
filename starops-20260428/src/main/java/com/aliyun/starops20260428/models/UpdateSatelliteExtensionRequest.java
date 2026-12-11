// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class UpdateSatelliteExtensionRequest extends TeaModel {
    /**
     * <p>The mode used for tools that are not listed in toolPolicies, including tools added to the MCP server later. Valid values: auto (automatic execution), hil (manual confirmation required before each execution), and disabled (unavailable). If this parameter is not provided, it is restored to the default value disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>disabled</p>
     */
    @NameInMap("defaultToolMode")
    public String defaultToolMode;

    /**
     * <p>The description of the extension. The description can be up to 1,024 bytes in length. If this parameter is not provided, it is restored to the default value, which is an empty string.</p>
     * 
     * <strong>example:</strong>
     * <p>Internal Jira MCP service</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The display name. The name can be up to 512 bytes in length. If this parameter is not provided, it is restored to the default value, which is an empty string.</p>
     * 
     * <strong>example:</strong>
     * <p>Jira</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>Specifies whether to enable the extension. If this parameter is not provided, it is restored to the default value true. If this parameter is set to false, the machine stops the extension.</p>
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
     * <p>The connection configuration of the MCP server. This parameter is required when the extension type is mcp. Currently, only HTTP (Streamable HTTP or HTTP+SSE) connections are supported. The protocol version and transport method are automatically identified. This parameter can only contain the url, headers, and auth fields.</p>
     */
    @NameInMap("mcp")
    public UpdateSatelliteExtensionRequestMcp mcp;

    /**
     * <p>The mode settings for individual tools. A maximum of 256 items are allowed. This parameter replaces the original list as a whole. The list can include tools that are not in the current tool catalog. If this parameter is not provided, the original list is cleared.</p>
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
         * <p>The authentication information. The keys cannot be repeated. If type is bearer, this parameter must contain token. The token cannot be empty or contain only whitespace characters, and cannot contain control characters. The token can include or exclude the Bearer prefix. If type is basic, this parameter must contain username and password. The username cannot be empty and cannot contain colons (:) or control characters. The password cannot be empty or contain only whitespace characters. Other keys do not participate in authentication and are saved and returned as-is.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;token&quot;:&quot;example-token&quot;}</p>
         */
        @NameInMap("keyInfo")
        public java.util.Map<String, String> keyInfo;

        /**
         * <p>The authentication method. Valid values: bearer and basic. The value is case-insensitive. If the value is an empty string, no authentication is performed, and keyInfo must be empty.</p>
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
         * <p>The authentication configuration for accessing the MCP server. If this parameter is not provided or the type is an empty string, no authentication is performed. If this parameter and the Authorization header are configured at the same time, the authentication information generated by this parameter prevails. If this parameter is not provided, the original authentication configuration is cleared.</p>
         */
        @NameInMap("auth")
        public UpdateSatelliteExtensionRequestMcpAuth auth;

        /**
         * <p>The additional request headers used when connecting to the MCP server. The key is the header name and the value is the header value. The name must conform to the HTTP token syntax, is case-insensitive, and cannot be repeated. A maximum of 16 headers are allowed, excluding Authorization. A single name can be up to 64 bytes in length, and a single value can be up to 4 KiB in length. The total size of the name and value cannot exceed 8 KiB, including Authorization. You cannot set the Host, Content-Length, Content-Type, Accept, Connection, Transfer-Encoding, Mcp-Session-Id, MCP-Protocol-Version, Mcp-Method, and Mcp-Name headers, or headers that start with Mcp-Param-. If this parameter is not provided, the original request headers are cleared.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;X-Custom-Header&quot;:&quot;example-value&quot;}</p>
         */
        @NameInMap("headers")
        public java.util.Map<String, String> headers;

        /**
         * <p>The URL of the MCP server. This parameter is required when the extension type is mcp. The URL must be an absolute URL that starts with http:// or https:// in lowercase. The URL can be up to 2,048 bytes in length and cannot contain user information (user:pass@) or fragments (#). Credentials must be placed in auth or headers.</p>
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
         * <p>The mode of the tool. Valid values: auto (automatic execution), hil (manual confirmation required before each execution), and disabled (unavailable).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>auto</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>The name of the tool. The name is obtained from the tool catalog returned by FetchSatelliteExtensionTools. The name cannot be empty, can be up to 256 bytes in length, cannot contain control characters, and cannot be repeated in the list.</p>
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
