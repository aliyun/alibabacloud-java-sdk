// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class UpdateSatelliteExtensionResponseBody extends TeaModel {
    /**
     * <p>The version of the updated extension configuration. You can compare this version with the appliedConfigRevision returned by GetSatelliteExtension to determine whether the machine has applied the configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>8</p>
     */
    @NameInMap("configRevision")
    public Long configRevision;

    /**
     * <p>The updated extension configuration, excluding the running status.</p>
     */
    @NameInMap("extension")
    public UpdateSatelliteExtensionResponseBodyExtension extension;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0E5B3C2A-1D4F-4A6B-8C9D-7E1F2A3B4C5D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UpdateSatelliteExtensionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateSatelliteExtensionResponseBody self = new UpdateSatelliteExtensionResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateSatelliteExtensionResponseBody setConfigRevision(Long configRevision) {
        this.configRevision = configRevision;
        return this;
    }
    public Long getConfigRevision() {
        return this.configRevision;
    }

    public UpdateSatelliteExtensionResponseBody setExtension(UpdateSatelliteExtensionResponseBodyExtension extension) {
        this.extension = extension;
        return this;
    }
    public UpdateSatelliteExtensionResponseBodyExtension getExtension() {
        return this.extension;
    }

    public UpdateSatelliteExtensionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class UpdateSatelliteExtensionResponseBodyExtensionMcpAuth extends TeaModel {
        /**
         * <p>The authentication information. The saved credentials are returned as-is.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;token&quot;:&quot;example-token&quot;}</p>
         */
        @NameInMap("keyInfo")
        public java.util.Map<String, String> keyInfo;

        /**
         * <p>The authentication method. Valid values: bearer and basic.</p>
         * 
         * <strong>example:</strong>
         * <p>bearer</p>
         */
        @NameInMap("type")
        public String type;

        public static UpdateSatelliteExtensionResponseBodyExtensionMcpAuth build(java.util.Map<String, ?> map) throws Exception {
            UpdateSatelliteExtensionResponseBodyExtensionMcpAuth self = new UpdateSatelliteExtensionResponseBodyExtensionMcpAuth();
            return TeaModel.build(map, self);
        }

        public UpdateSatelliteExtensionResponseBodyExtensionMcpAuth setKeyInfo(java.util.Map<String, String> keyInfo) {
            this.keyInfo = keyInfo;
            return this;
        }
        public java.util.Map<String, String> getKeyInfo() {
            return this.keyInfo;
        }

        public UpdateSatelliteExtensionResponseBodyExtensionMcpAuth setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class UpdateSatelliteExtensionResponseBodyExtensionMcp extends TeaModel {
        /**
         * <p>The authentication configuration for accessing the MCP server.</p>
         */
        @NameInMap("auth")
        public UpdateSatelliteExtensionResponseBodyExtensionMcpAuth auth;

        /**
         * <p>The additional request headers used when connecting to the MCP server. The key is the header name.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;X-Custom-Header&quot;:&quot;example-value&quot;}</p>
         */
        @NameInMap("headers")
        public java.util.Map<String, String> headers;

        /**
         * <p>The URL of the MCP server.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://mcp.example.com/mcp">https://mcp.example.com/mcp</a></p>
         */
        @NameInMap("url")
        public String url;

        public static UpdateSatelliteExtensionResponseBodyExtensionMcp build(java.util.Map<String, ?> map) throws Exception {
            UpdateSatelliteExtensionResponseBodyExtensionMcp self = new UpdateSatelliteExtensionResponseBodyExtensionMcp();
            return TeaModel.build(map, self);
        }

        public UpdateSatelliteExtensionResponseBodyExtensionMcp setAuth(UpdateSatelliteExtensionResponseBodyExtensionMcpAuth auth) {
            this.auth = auth;
            return this;
        }
        public UpdateSatelliteExtensionResponseBodyExtensionMcpAuth getAuth() {
            return this.auth;
        }

        public UpdateSatelliteExtensionResponseBodyExtensionMcp setHeaders(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

        public UpdateSatelliteExtensionResponseBodyExtensionMcp setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

    public static class UpdateSatelliteExtensionResponseBodyExtensionToolPolicies extends TeaModel {
        /**
         * <p>The target mode of the tool. Valid values: auto, hil, and disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>auto</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>The name of the tool.</p>
         * 
         * <strong>example:</strong>
         * <p>search_issues</p>
         */
        @NameInMap("toolName")
        public String toolName;

        public static UpdateSatelliteExtensionResponseBodyExtensionToolPolicies build(java.util.Map<String, ?> map) throws Exception {
            UpdateSatelliteExtensionResponseBodyExtensionToolPolicies self = new UpdateSatelliteExtensionResponseBodyExtensionToolPolicies();
            return TeaModel.build(map, self);
        }

        public UpdateSatelliteExtensionResponseBodyExtensionToolPolicies setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public UpdateSatelliteExtensionResponseBodyExtensionToolPolicies setToolName(String toolName) {
            this.toolName = toolName;
            return this;
        }
        public String getToolName() {
            return this.toolName;
        }

    }

    public static class UpdateSatelliteExtensionResponseBodyExtension extends TeaModel {
        /**
         * <p>The creation time. The time is in ISO 8601 format (UTC) and accurate to seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-13T08:00:00Z</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The mode used for tools that are not listed in toolPolicies. Valid values: auto, hil, and disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>disabled</p>
         */
        @NameInMap("defaultToolMode")
        public String defaultToolMode;

        /**
         * <p>The description of the extension. If not set, the value is an empty string.</p>
         * 
         * <strong>example:</strong>
         * <p>Internal Jira MCP service</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The display name. If not set, the value is an empty string.</p>
         * 
         * <strong>example:</strong>
         * <p>Jira</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>Indicates whether the extension is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The name of the extension.</p>
         * 
         * <strong>example:</strong>
         * <p>jira</p>
         */
        @NameInMap("extensionName")
        public String extensionName;

        /**
         * <p>The connection configuration of the MCP server, including the saved authentication credentials.</p>
         */
        @NameInMap("mcp")
        public UpdateSatelliteExtensionResponseBodyExtensionMcp mcp;

        /**
         * <p>The mode settings for an individual tool.</p>
         */
        @NameInMap("toolPolicies")
        public java.util.List<UpdateSatelliteExtensionResponseBodyExtensionToolPolicies> toolPolicies;

        /**
         * <p>The type of the extension. Currently, the value is mcp.</p>
         * 
         * <strong>example:</strong>
         * <p>mcp</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The last update time. The time is in ISO 8601 format (UTC) and accurate to seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-13T08:00:00Z</p>
         */
        @NameInMap("updateTime")
        public String updateTime;

        public static UpdateSatelliteExtensionResponseBodyExtension build(java.util.Map<String, ?> map) throws Exception {
            UpdateSatelliteExtensionResponseBodyExtension self = new UpdateSatelliteExtensionResponseBodyExtension();
            return TeaModel.build(map, self);
        }

        public UpdateSatelliteExtensionResponseBodyExtension setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public UpdateSatelliteExtensionResponseBodyExtension setDefaultToolMode(String defaultToolMode) {
            this.defaultToolMode = defaultToolMode;
            return this;
        }
        public String getDefaultToolMode() {
            return this.defaultToolMode;
        }

        public UpdateSatelliteExtensionResponseBodyExtension setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateSatelliteExtensionResponseBodyExtension setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public UpdateSatelliteExtensionResponseBodyExtension setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public UpdateSatelliteExtensionResponseBodyExtension setExtensionName(String extensionName) {
            this.extensionName = extensionName;
            return this;
        }
        public String getExtensionName() {
            return this.extensionName;
        }

        public UpdateSatelliteExtensionResponseBodyExtension setMcp(UpdateSatelliteExtensionResponseBodyExtensionMcp mcp) {
            this.mcp = mcp;
            return this;
        }
        public UpdateSatelliteExtensionResponseBodyExtensionMcp getMcp() {
            return this.mcp;
        }

        public UpdateSatelliteExtensionResponseBodyExtension setToolPolicies(java.util.List<UpdateSatelliteExtensionResponseBodyExtensionToolPolicies> toolPolicies) {
            this.toolPolicies = toolPolicies;
            return this;
        }
        public java.util.List<UpdateSatelliteExtensionResponseBodyExtensionToolPolicies> getToolPolicies() {
            return this.toolPolicies;
        }

        public UpdateSatelliteExtensionResponseBodyExtension setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public UpdateSatelliteExtensionResponseBodyExtension setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

    }

}
