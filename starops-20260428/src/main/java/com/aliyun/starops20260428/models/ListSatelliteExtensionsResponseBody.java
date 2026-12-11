// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class ListSatelliteExtensionsResponseBody extends TeaModel {
    /**
     * <p>The latest applied configuration version reported by the machine. The value is 0 if no report is received.</p>
     * 
     * <strong>example:</strong>
     * <p>6</p>
     */
    @NameInMap("appliedConfigRevision")
    public Long appliedConfigRevision;

    /**
     * <p>The current extension configuration version of the environment agent. The version increases when any extension is created, updated, deleted, or rechecked.</p>
     * 
     * <strong>example:</strong>
     * <p>7</p>
     */
    @NameInMap("configRevision")
    public Long configRevision;

    /**
     * <p>All extensions under the environment agent, sorted by extensionName. Each environment agent supports up to 16 extensions.</p>
     */
    @NameInMap("extensions")
    public java.util.List<ListSatelliteExtensionsResponseBodyExtensions> extensions;

    /**
     * <p>The ID of the currently bound machine. The value is an empty string if no machine is bound.</p>
     * 
     * <strong>example:</strong>
     * <p>c-0123456789abcdef</p>
     */
    @NameInMap("machineId")
    public String machineId;

    /**
     * <p>Indicates whether the currently bound machine is online. Valid values:</p>
     * <ul>
     * <li>ONLINE: The machine is online.</li>
     * <li>OFFLINE: The machine is offline.</li>
     * <li>UNKNOWN: The status is unknown. This value is returned when no machine is bound or the online status is temporarily unavailable. The machine may be offline even if the syncStatus is SYNCED. Refer to this field for confirmation.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ONLINE</p>
     */
    @NameInMap("machinePresence")
    public String machinePresence;

    /**
     * <p>The time when the machine last reported the extension status. The time is in ISO 8601 format (UTC) and accurate to seconds. The value is an empty string if no report is received.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-10-13T08:05:00Z</p>
     */
    @NameInMap("reportedAt")
    public String reportedAt;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0E5B3C2A-1D4F-4A6B-8C9D-7E1F2A3B4C5D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The configuration synchronization status. Valid values:</p>
     * <ul>
     * <li>SYNCED: The machine has applied the current configuration.</li>
     * <li>PENDING: The configuration is waiting to be applied by the machine.</li>
     * <li>OFFLINE: The machine is offline.</li>
     * <li>NO_MACHINE: No machine is bound.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PENDING</p>
     */
    @NameInMap("syncStatus")
    public String syncStatus;

    public static ListSatelliteExtensionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListSatelliteExtensionsResponseBody self = new ListSatelliteExtensionsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListSatelliteExtensionsResponseBody setAppliedConfigRevision(Long appliedConfigRevision) {
        this.appliedConfigRevision = appliedConfigRevision;
        return this;
    }
    public Long getAppliedConfigRevision() {
        return this.appliedConfigRevision;
    }

    public ListSatelliteExtensionsResponseBody setConfigRevision(Long configRevision) {
        this.configRevision = configRevision;
        return this;
    }
    public Long getConfigRevision() {
        return this.configRevision;
    }

    public ListSatelliteExtensionsResponseBody setExtensions(java.util.List<ListSatelliteExtensionsResponseBodyExtensions> extensions) {
        this.extensions = extensions;
        return this;
    }
    public java.util.List<ListSatelliteExtensionsResponseBodyExtensions> getExtensions() {
        return this.extensions;
    }

    public ListSatelliteExtensionsResponseBody setMachineId(String machineId) {
        this.machineId = machineId;
        return this;
    }
    public String getMachineId() {
        return this.machineId;
    }

    public ListSatelliteExtensionsResponseBody setMachinePresence(String machinePresence) {
        this.machinePresence = machinePresence;
        return this;
    }
    public String getMachinePresence() {
        return this.machinePresence;
    }

    public ListSatelliteExtensionsResponseBody setReportedAt(String reportedAt) {
        this.reportedAt = reportedAt;
        return this;
    }
    public String getReportedAt() {
        return this.reportedAt;
    }

    public ListSatelliteExtensionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListSatelliteExtensionsResponseBody setSyncStatus(String syncStatus) {
        this.syncStatus = syncStatus;
        return this;
    }
    public String getSyncStatus() {
        return this.syncStatus;
    }

    public static class ListSatelliteExtensionsResponseBodyExtensionsMcpAuth extends TeaModel {
        /**
         * <p>The authentication information. The saved credentials are returned as-is.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;token&quot;:&quot;example-token&quot;}</p>
         */
        @NameInMap("keyInfo")
        public java.util.Map<String, String> keyInfo;

        /**
         * <p>The authentication method. Valid values:</p>
         * <ul>
         * <li>bearer: Bearer authentication.</li>
         * <li>basic: Basic authentication.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>bearer</p>
         */
        @NameInMap("type")
        public String type;

        public static ListSatelliteExtensionsResponseBodyExtensionsMcpAuth build(java.util.Map<String, ?> map) throws Exception {
            ListSatelliteExtensionsResponseBodyExtensionsMcpAuth self = new ListSatelliteExtensionsResponseBodyExtensionsMcpAuth();
            return TeaModel.build(map, self);
        }

        public ListSatelliteExtensionsResponseBodyExtensionsMcpAuth setKeyInfo(java.util.Map<String, String> keyInfo) {
            this.keyInfo = keyInfo;
            return this;
        }
        public java.util.Map<String, String> getKeyInfo() {
            return this.keyInfo;
        }

        public ListSatelliteExtensionsResponseBodyExtensionsMcpAuth setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListSatelliteExtensionsResponseBodyExtensionsMcp extends TeaModel {
        /**
         * <p>The authentication configuration for accessing the MCP server.</p>
         */
        @NameInMap("auth")
        public ListSatelliteExtensionsResponseBodyExtensionsMcpAuth auth;

        /**
         * <p>The additional request headers added when connecting to the MCP server. The key is the request header name.</p>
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

        public static ListSatelliteExtensionsResponseBodyExtensionsMcp build(java.util.Map<String, ?> map) throws Exception {
            ListSatelliteExtensionsResponseBodyExtensionsMcp self = new ListSatelliteExtensionsResponseBodyExtensionsMcp();
            return TeaModel.build(map, self);
        }

        public ListSatelliteExtensionsResponseBodyExtensionsMcp setAuth(ListSatelliteExtensionsResponseBodyExtensionsMcpAuth auth) {
            this.auth = auth;
            return this;
        }
        public ListSatelliteExtensionsResponseBodyExtensionsMcpAuth getAuth() {
            return this.auth;
        }

        public ListSatelliteExtensionsResponseBodyExtensionsMcp setHeaders(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

        public ListSatelliteExtensionsResponseBodyExtensionsMcp setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

    public static class ListSatelliteExtensionsResponseBodyExtensionsStateMcpServerInfo extends TeaModel {
        /**
         * <p>The name of the MCP server.</p>
         * 
         * <strong>example:</strong>
         * <p>jira-mcp</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The version of the MCP server.</p>
         * 
         * <strong>example:</strong>
         * <p>1.2.0</p>
         */
        @NameInMap("version")
        public String version;

        public static ListSatelliteExtensionsResponseBodyExtensionsStateMcpServerInfo build(java.util.Map<String, ?> map) throws Exception {
            ListSatelliteExtensionsResponseBodyExtensionsStateMcpServerInfo self = new ListSatelliteExtensionsResponseBodyExtensionsStateMcpServerInfo();
            return TeaModel.build(map, self);
        }

        public ListSatelliteExtensionsResponseBodyExtensionsStateMcpServerInfo setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListSatelliteExtensionsResponseBodyExtensionsStateMcpServerInfo setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class ListSatelliteExtensionsResponseBodyExtensionsStateMcp extends TeaModel {
        /**
         * <p>The actual MCP protocol version used.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-06-18</p>
         */
        @NameInMap("protocolVersion")
        public String protocolVersion;

        /**
         * <p>The service information self-reported by the MCP server.</p>
         */
        @NameInMap("serverInfo")
        public ListSatelliteExtensionsResponseBodyExtensionsStateMcpServerInfo serverInfo;

        /**
         * <p>The actual transport method used. Valid values:</p>
         * <ul>
         * <li>streamable-http: Streamable HTTP.</li>
         * <li>sse: Server-Sent Events.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>streamable-http</p>
         */
        @NameInMap("transport")
        public String transport;

        public static ListSatelliteExtensionsResponseBodyExtensionsStateMcp build(java.util.Map<String, ?> map) throws Exception {
            ListSatelliteExtensionsResponseBodyExtensionsStateMcp self = new ListSatelliteExtensionsResponseBodyExtensionsStateMcp();
            return TeaModel.build(map, self);
        }

        public ListSatelliteExtensionsResponseBodyExtensionsStateMcp setProtocolVersion(String protocolVersion) {
            this.protocolVersion = protocolVersion;
            return this;
        }
        public String getProtocolVersion() {
            return this.protocolVersion;
        }

        public ListSatelliteExtensionsResponseBodyExtensionsStateMcp setServerInfo(ListSatelliteExtensionsResponseBodyExtensionsStateMcpServerInfo serverInfo) {
            this.serverInfo = serverInfo;
            return this;
        }
        public ListSatelliteExtensionsResponseBodyExtensionsStateMcpServerInfo getServerInfo() {
            return this.serverInfo;
        }

        public ListSatelliteExtensionsResponseBodyExtensionsStateMcp setTransport(String transport) {
            this.transport = transport;
            return this;
        }
        public String getTransport() {
            return this.transport;
        }

    }

    public static class ListSatelliteExtensionsResponseBodyExtensionsStateSkippedTools extends TeaModel {
        /**
         * <p>The name of the tool.</p>
         * 
         * <strong>example:</strong>
         * <p>long_export</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The reason why the tool is not provided. Valid values:</p>
         * <ul>
         * <li>TASK_REQUIRED: A task is required.</li>
         * <li>INVALID_X_MCP_HEADER: The X-MCP header is invalid.</li>
         * <li>DUPLICATE_NAME: The name is duplicated.</li>
         * <li>INVALID_NAME: The name is invalid.</li>
         * <li>TOO_LARGE: The tool is too large.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>TASK_REQUIRED</p>
         */
        @NameInMap("reason")
        public String reason;

        public static ListSatelliteExtensionsResponseBodyExtensionsStateSkippedTools build(java.util.Map<String, ?> map) throws Exception {
            ListSatelliteExtensionsResponseBodyExtensionsStateSkippedTools self = new ListSatelliteExtensionsResponseBodyExtensionsStateSkippedTools();
            return TeaModel.build(map, self);
        }

        public ListSatelliteExtensionsResponseBodyExtensionsStateSkippedTools setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListSatelliteExtensionsResponseBodyExtensionsStateSkippedTools setReason(String reason) {
            this.reason = reason;
            return this;
        }
        public String getReason() {
            return this.reason;
        }

    }

    public static class ListSatelliteExtensionsResponseBodyExtensionsStateTools extends TeaModel {
        /**
         * <p>The effective mode of the tool. Valid values:</p>
         * <ul>
         * <li>auto: Automatic mode.</li>
         * <li>hil: Human-in-the-loop mode.</li>
         * <li>disabled: Disabled mode.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>hil</p>
         */
        @NameInMap("effectiveMode")
        public String effectiveMode;

        /**
         * <p>The name of the tool.</p>
         * 
         * <strong>example:</strong>
         * <p>search_issues</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The tool definition, which is the JSON text of the MCP Tool object. Numbers should be preserved as-is during parsing.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;name&quot;:&quot;search_issues&quot;,&quot;description&quot;:&quot;Search issues.&quot;,&quot;inputSchema&quot;:{&quot;type&quot;:&quot;object&quot;}}</p>
         */
        @NameInMap("toolJson")
        public String toolJson;

        public static ListSatelliteExtensionsResponseBodyExtensionsStateTools build(java.util.Map<String, ?> map) throws Exception {
            ListSatelliteExtensionsResponseBodyExtensionsStateTools self = new ListSatelliteExtensionsResponseBodyExtensionsStateTools();
            return TeaModel.build(map, self);
        }

        public ListSatelliteExtensionsResponseBodyExtensionsStateTools setEffectiveMode(String effectiveMode) {
            this.effectiveMode = effectiveMode;
            return this;
        }
        public String getEffectiveMode() {
            return this.effectiveMode;
        }

        public ListSatelliteExtensionsResponseBodyExtensionsStateTools setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListSatelliteExtensionsResponseBodyExtensionsStateTools setToolJson(String toolJson) {
            this.toolJson = toolJson;
            return this;
        }
        public String getToolJson() {
            return this.toolJson;
        }

    }

    public static class ListSatelliteExtensionsResponseBodyExtensionsState extends TeaModel {
        /**
         * <p>The time when the tool catalog was last successfully read. The time is in ISO 8601 format (UTC) and accurate to seconds. The value is an empty string if the catalog has never been successfully read.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-13T08:04:58Z</p>
         */
        @NameInMap("catalogAt")
        public String catalogAt;

        /**
         * <p>The error code. The value is an empty string if no error occurs.</p>
         * 
         * <strong>example:</strong>
         * <p>STARTUP_TIMEOUT</p>
         */
        @NameInMap("errorCode")
        public String errorCode;

        /**
         * <p>The error message. The message is in English, up to 2 KiB in size, and credentials are replaced with ***. Callers should not parse the content. The value is an empty string if no error occurs.</p>
         * 
         * <strong>example:</strong>
         * <p>failed to connect to the MCP server: connection refused</p>
         */
        @NameInMap("errorMessage")
        public String errorMessage;

        /**
         * <p>The connection information of the MCP server. This information is for display purposes only.</p>
         */
        @NameInMap("mcp")
        public ListSatelliteExtensionsResponseBodyExtensionsStateMcp mcp;

        /**
         * <p>The skipped tools.</p>
         */
        @NameInMap("skippedTools")
        public java.util.List<ListSatelliteExtensionsResponseBodyExtensionsStateSkippedTools> skippedTools;

        /**
         * <p>The current stage. Valid values:</p>
         * <ul>
         * <li>CONFIG: The configuration stage.</li>
         * <li>START: The start stage.</li>
         * <li>INITIALIZE: The initialization stage.</li>
         * <li>LIST_TOOLS: The tool listing stage.
         * When the status is STARTING, this field indicates the current stage. When the status is ERROR, this field indicates the failed stage. For other statuses, the value is an empty string.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>LIST_TOOLS</p>
         */
        @NameInMap("stage")
        public String stage;

        /**
         * <p>The running status. Valid values:</p>
         * <ul>
         * <li>STARTING: The extension is connecting.</li>
         * <li>READY: The extension is ready.</li>
         * <li>ERROR: An error occurred.</li>
         * <li>DISABLED: The extension is disabled.</li>
         * <li>UNSUPPORTED_TYPE: The machine does not support the extension type.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The tool catalog that was last successfully read. The catalog may be outdated if the status is not READY. Refer to catalogAt for the actual time.</p>
         */
        @NameInMap("tools")
        public java.util.List<ListSatelliteExtensionsResponseBodyExtensionsStateTools> tools;

        public static ListSatelliteExtensionsResponseBodyExtensionsState build(java.util.Map<String, ?> map) throws Exception {
            ListSatelliteExtensionsResponseBodyExtensionsState self = new ListSatelliteExtensionsResponseBodyExtensionsState();
            return TeaModel.build(map, self);
        }

        public ListSatelliteExtensionsResponseBodyExtensionsState setCatalogAt(String catalogAt) {
            this.catalogAt = catalogAt;
            return this;
        }
        public String getCatalogAt() {
            return this.catalogAt;
        }

        public ListSatelliteExtensionsResponseBodyExtensionsState setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public ListSatelliteExtensionsResponseBodyExtensionsState setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public ListSatelliteExtensionsResponseBodyExtensionsState setMcp(ListSatelliteExtensionsResponseBodyExtensionsStateMcp mcp) {
            this.mcp = mcp;
            return this;
        }
        public ListSatelliteExtensionsResponseBodyExtensionsStateMcp getMcp() {
            return this.mcp;
        }

        public ListSatelliteExtensionsResponseBodyExtensionsState setSkippedTools(java.util.List<ListSatelliteExtensionsResponseBodyExtensionsStateSkippedTools> skippedTools) {
            this.skippedTools = skippedTools;
            return this;
        }
        public java.util.List<ListSatelliteExtensionsResponseBodyExtensionsStateSkippedTools> getSkippedTools() {
            return this.skippedTools;
        }

        public ListSatelliteExtensionsResponseBodyExtensionsState setStage(String stage) {
            this.stage = stage;
            return this;
        }
        public String getStage() {
            return this.stage;
        }

        public ListSatelliteExtensionsResponseBodyExtensionsState setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListSatelliteExtensionsResponseBodyExtensionsState setTools(java.util.List<ListSatelliteExtensionsResponseBodyExtensionsStateTools> tools) {
            this.tools = tools;
            return this;
        }
        public java.util.List<ListSatelliteExtensionsResponseBodyExtensionsStateTools> getTools() {
            return this.tools;
        }

    }

    public static class ListSatelliteExtensionsResponseBodyExtensionsToolPolicies extends TeaModel {
        /**
         * <p>The target mode for the tool. Valid values:</p>
         * <ul>
         * <li>auto: Automatic mode.</li>
         * <li>hil: Human-in-the-loop mode.</li>
         * <li>disabled: Disabled mode.</li>
         * </ul>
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

        public static ListSatelliteExtensionsResponseBodyExtensionsToolPolicies build(java.util.Map<String, ?> map) throws Exception {
            ListSatelliteExtensionsResponseBodyExtensionsToolPolicies self = new ListSatelliteExtensionsResponseBodyExtensionsToolPolicies();
            return TeaModel.build(map, self);
        }

        public ListSatelliteExtensionsResponseBodyExtensionsToolPolicies setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public ListSatelliteExtensionsResponseBodyExtensionsToolPolicies setToolName(String toolName) {
            this.toolName = toolName;
            return this;
        }
        public String getToolName() {
            return this.toolName;
        }

    }

    public static class ListSatelliteExtensionsResponseBodyExtensions extends TeaModel {
        /**
         * <p>The creation time. The time is in ISO 8601 format (UTC) and accurate to seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-13T08:00:00Z</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The mode used for tools not listed in toolPolicies. Valid values:</p>
         * <ul>
         * <li>auto: Automatic mode.</li>
         * <li>hil: Human-in-the-loop mode.</li>
         * <li>disabled: Disabled mode.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>disabled</p>
         */
        @NameInMap("defaultToolMode")
        public String defaultToolMode;

        /**
         * <p>The description of the extension. The value is an empty string if not set.</p>
         * 
         * <strong>example:</strong>
         * <p>Internal Jira MCP service</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The display name. The value is an empty string if not set.</p>
         * 
         * <strong>example:</strong>
         * <p>Jira</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>Specifies whether the extension is enabled.</p>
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
        public ListSatelliteExtensionsResponseBodyExtensionsMcp mcp;

        /**
         * <p>The running status of the extension. The status is asynchronously reported by the machine and may lag behind the current configuration. To determine whether the current configuration is applied, refer to appliedConfigRevision. The value is an empty object if the machine has not reported the extension.</p>
         */
        @NameInMap("state")
        public ListSatelliteExtensionsResponseBodyExtensionsState state;

        /**
         * <p>The mode settings for individual tools.</p>
         */
        @NameInMap("toolPolicies")
        public java.util.List<ListSatelliteExtensionsResponseBodyExtensionsToolPolicies> toolPolicies;

        /**
         * <p>The type of the extension. The current valid value is mcp.</p>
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

        public static ListSatelliteExtensionsResponseBodyExtensions build(java.util.Map<String, ?> map) throws Exception {
            ListSatelliteExtensionsResponseBodyExtensions self = new ListSatelliteExtensionsResponseBodyExtensions();
            return TeaModel.build(map, self);
        }

        public ListSatelliteExtensionsResponseBodyExtensions setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListSatelliteExtensionsResponseBodyExtensions setDefaultToolMode(String defaultToolMode) {
            this.defaultToolMode = defaultToolMode;
            return this;
        }
        public String getDefaultToolMode() {
            return this.defaultToolMode;
        }

        public ListSatelliteExtensionsResponseBodyExtensions setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListSatelliteExtensionsResponseBodyExtensions setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public ListSatelliteExtensionsResponseBodyExtensions setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public ListSatelliteExtensionsResponseBodyExtensions setExtensionName(String extensionName) {
            this.extensionName = extensionName;
            return this;
        }
        public String getExtensionName() {
            return this.extensionName;
        }

        public ListSatelliteExtensionsResponseBodyExtensions setMcp(ListSatelliteExtensionsResponseBodyExtensionsMcp mcp) {
            this.mcp = mcp;
            return this;
        }
        public ListSatelliteExtensionsResponseBodyExtensionsMcp getMcp() {
            return this.mcp;
        }

        public ListSatelliteExtensionsResponseBodyExtensions setState(ListSatelliteExtensionsResponseBodyExtensionsState state) {
            this.state = state;
            return this;
        }
        public ListSatelliteExtensionsResponseBodyExtensionsState getState() {
            return this.state;
        }

        public ListSatelliteExtensionsResponseBodyExtensions setToolPolicies(java.util.List<ListSatelliteExtensionsResponseBodyExtensionsToolPolicies> toolPolicies) {
            this.toolPolicies = toolPolicies;
            return this;
        }
        public java.util.List<ListSatelliteExtensionsResponseBodyExtensionsToolPolicies> getToolPolicies() {
            return this.toolPolicies;
        }

        public ListSatelliteExtensionsResponseBodyExtensions setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public ListSatelliteExtensionsResponseBodyExtensions setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

    }

}
