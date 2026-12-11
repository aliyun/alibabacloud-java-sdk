// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class GetSatelliteExtensionResponseBody extends TeaModel {
    /**
     * <p>The applied configuration version last reported by the machine. The value is 0 if no report is received.</p>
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
     * <p>The configuration and runtime status of the extension.</p>
     */
    @NameInMap("extension")
    public GetSatelliteExtensionResponseBodyExtension extension;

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
     * <li>UNKNOWN: The status is unknown.
     * The value is UNKNOWN if no machine is bound or the online status is temporarily unavailable. A machine may be offline even when the syncStatus is SYNCED, so you should also check this field.</li>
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

    public static GetSatelliteExtensionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSatelliteExtensionResponseBody self = new GetSatelliteExtensionResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSatelliteExtensionResponseBody setAppliedConfigRevision(Long appliedConfigRevision) {
        this.appliedConfigRevision = appliedConfigRevision;
        return this;
    }
    public Long getAppliedConfigRevision() {
        return this.appliedConfigRevision;
    }

    public GetSatelliteExtensionResponseBody setConfigRevision(Long configRevision) {
        this.configRevision = configRevision;
        return this;
    }
    public Long getConfigRevision() {
        return this.configRevision;
    }

    public GetSatelliteExtensionResponseBody setExtension(GetSatelliteExtensionResponseBodyExtension extension) {
        this.extension = extension;
        return this;
    }
    public GetSatelliteExtensionResponseBodyExtension getExtension() {
        return this.extension;
    }

    public GetSatelliteExtensionResponseBody setMachineId(String machineId) {
        this.machineId = machineId;
        return this;
    }
    public String getMachineId() {
        return this.machineId;
    }

    public GetSatelliteExtensionResponseBody setMachinePresence(String machinePresence) {
        this.machinePresence = machinePresence;
        return this;
    }
    public String getMachinePresence() {
        return this.machinePresence;
    }

    public GetSatelliteExtensionResponseBody setReportedAt(String reportedAt) {
        this.reportedAt = reportedAt;
        return this;
    }
    public String getReportedAt() {
        return this.reportedAt;
    }

    public GetSatelliteExtensionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetSatelliteExtensionResponseBody setSyncStatus(String syncStatus) {
        this.syncStatus = syncStatus;
        return this;
    }
    public String getSyncStatus() {
        return this.syncStatus;
    }

    public static class GetSatelliteExtensionResponseBodyExtensionMcpAuth extends TeaModel {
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

        public static GetSatelliteExtensionResponseBodyExtensionMcpAuth build(java.util.Map<String, ?> map) throws Exception {
            GetSatelliteExtensionResponseBodyExtensionMcpAuth self = new GetSatelliteExtensionResponseBodyExtensionMcpAuth();
            return TeaModel.build(map, self);
        }

        public GetSatelliteExtensionResponseBodyExtensionMcpAuth setKeyInfo(java.util.Map<String, String> keyInfo) {
            this.keyInfo = keyInfo;
            return this;
        }
        public java.util.Map<String, String> getKeyInfo() {
            return this.keyInfo;
        }

        public GetSatelliteExtensionResponseBodyExtensionMcpAuth setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetSatelliteExtensionResponseBodyExtensionMcp extends TeaModel {
        /**
         * <p>The authentication configuration for accessing the MCP server.</p>
         */
        @NameInMap("auth")
        public GetSatelliteExtensionResponseBodyExtensionMcpAuth auth;

        /**
         * <p>The additional request headers used when connecting to the MCP server. The key is the request header name.</p>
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

        public static GetSatelliteExtensionResponseBodyExtensionMcp build(java.util.Map<String, ?> map) throws Exception {
            GetSatelliteExtensionResponseBodyExtensionMcp self = new GetSatelliteExtensionResponseBodyExtensionMcp();
            return TeaModel.build(map, self);
        }

        public GetSatelliteExtensionResponseBodyExtensionMcp setAuth(GetSatelliteExtensionResponseBodyExtensionMcpAuth auth) {
            this.auth = auth;
            return this;
        }
        public GetSatelliteExtensionResponseBodyExtensionMcpAuth getAuth() {
            return this.auth;
        }

        public GetSatelliteExtensionResponseBodyExtensionMcp setHeaders(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

        public GetSatelliteExtensionResponseBodyExtensionMcp setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

    public static class GetSatelliteExtensionResponseBodyExtensionStateMcpServerInfo extends TeaModel {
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

        public static GetSatelliteExtensionResponseBodyExtensionStateMcpServerInfo build(java.util.Map<String, ?> map) throws Exception {
            GetSatelliteExtensionResponseBodyExtensionStateMcpServerInfo self = new GetSatelliteExtensionResponseBodyExtensionStateMcpServerInfo();
            return TeaModel.build(map, self);
        }

        public GetSatelliteExtensionResponseBodyExtensionStateMcpServerInfo setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetSatelliteExtensionResponseBodyExtensionStateMcpServerInfo setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class GetSatelliteExtensionResponseBodyExtensionStateMcp extends TeaModel {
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
        public GetSatelliteExtensionResponseBodyExtensionStateMcpServerInfo serverInfo;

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

        public static GetSatelliteExtensionResponseBodyExtensionStateMcp build(java.util.Map<String, ?> map) throws Exception {
            GetSatelliteExtensionResponseBodyExtensionStateMcp self = new GetSatelliteExtensionResponseBodyExtensionStateMcp();
            return TeaModel.build(map, self);
        }

        public GetSatelliteExtensionResponseBodyExtensionStateMcp setProtocolVersion(String protocolVersion) {
            this.protocolVersion = protocolVersion;
            return this;
        }
        public String getProtocolVersion() {
            return this.protocolVersion;
        }

        public GetSatelliteExtensionResponseBodyExtensionStateMcp setServerInfo(GetSatelliteExtensionResponseBodyExtensionStateMcpServerInfo serverInfo) {
            this.serverInfo = serverInfo;
            return this;
        }
        public GetSatelliteExtensionResponseBodyExtensionStateMcpServerInfo getServerInfo() {
            return this.serverInfo;
        }

        public GetSatelliteExtensionResponseBodyExtensionStateMcp setTransport(String transport) {
            this.transport = transport;
            return this;
        }
        public String getTransport() {
            return this.transport;
        }

    }

    public static class GetSatelliteExtensionResponseBodyExtensionStateSkippedTools extends TeaModel {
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

        public static GetSatelliteExtensionResponseBodyExtensionStateSkippedTools build(java.util.Map<String, ?> map) throws Exception {
            GetSatelliteExtensionResponseBodyExtensionStateSkippedTools self = new GetSatelliteExtensionResponseBodyExtensionStateSkippedTools();
            return TeaModel.build(map, self);
        }

        public GetSatelliteExtensionResponseBodyExtensionStateSkippedTools setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetSatelliteExtensionResponseBodyExtensionStateSkippedTools setReason(String reason) {
            this.reason = reason;
            return this;
        }
        public String getReason() {
            return this.reason;
        }

    }

    public static class GetSatelliteExtensionResponseBodyExtensionStateTools extends TeaModel {
        /**
         * <p>The effective mode of the tool. Valid values:</p>
         * <ul>
         * <li>auto: The automatic mode.</li>
         * <li>hil: The human-in-the-loop mode.</li>
         * <li>disabled: The disabled mode.</li>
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
         * <p>The tool definition, which is the JSON text of the MCP Tool object. Preserve the original numbers when parsing.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;name&quot;:&quot;search_issues&quot;,&quot;description&quot;:&quot;Search issues.&quot;,&quot;inputSchema&quot;:{&quot;type&quot;:&quot;object&quot;}}</p>
         */
        @NameInMap("toolJson")
        public String toolJson;

        public static GetSatelliteExtensionResponseBodyExtensionStateTools build(java.util.Map<String, ?> map) throws Exception {
            GetSatelliteExtensionResponseBodyExtensionStateTools self = new GetSatelliteExtensionResponseBodyExtensionStateTools();
            return TeaModel.build(map, self);
        }

        public GetSatelliteExtensionResponseBodyExtensionStateTools setEffectiveMode(String effectiveMode) {
            this.effectiveMode = effectiveMode;
            return this;
        }
        public String getEffectiveMode() {
            return this.effectiveMode;
        }

        public GetSatelliteExtensionResponseBodyExtensionStateTools setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetSatelliteExtensionResponseBodyExtensionStateTools setToolJson(String toolJson) {
            this.toolJson = toolJson;
            return this;
        }
        public String getToolJson() {
            return this.toolJson;
        }

    }

    public static class GetSatelliteExtensionResponseBodyExtensionState extends TeaModel {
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
        public GetSatelliteExtensionResponseBodyExtensionStateMcp mcp;

        /**
         * <p>The tools that are not provided.</p>
         */
        @NameInMap("skippedTools")
        public java.util.List<GetSatelliteExtensionResponseBodyExtensionStateSkippedTools> skippedTools;

        /**
         * <p>The current stage. Valid values:</p>
         * <ul>
         * <li>CONFIG: The configuration stage.</li>
         * <li>START: The start stage.</li>
         * <li>INITIALIZE: The initialization stage.</li>
         * <li>LIST_TOOLS: The tool listing stage.
         * When the status is STARTING, this field indicates the current stage. When the status is ERROR, this field indicates the stage where the failure occurred. In other states, the value is an empty string.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>LIST_TOOLS</p>
         */
        @NameInMap("stage")
        public String stage;

        /**
         * <p>The runtime status. Valid values:</p>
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
         * <p>The tool catalog that was last successfully read. The catalog may be outdated if the status is not READY. Refer to the catalogAt field for the exact time.</p>
         */
        @NameInMap("tools")
        public java.util.List<GetSatelliteExtensionResponseBodyExtensionStateTools> tools;

        public static GetSatelliteExtensionResponseBodyExtensionState build(java.util.Map<String, ?> map) throws Exception {
            GetSatelliteExtensionResponseBodyExtensionState self = new GetSatelliteExtensionResponseBodyExtensionState();
            return TeaModel.build(map, self);
        }

        public GetSatelliteExtensionResponseBodyExtensionState setCatalogAt(String catalogAt) {
            this.catalogAt = catalogAt;
            return this;
        }
        public String getCatalogAt() {
            return this.catalogAt;
        }

        public GetSatelliteExtensionResponseBodyExtensionState setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public GetSatelliteExtensionResponseBodyExtensionState setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public GetSatelliteExtensionResponseBodyExtensionState setMcp(GetSatelliteExtensionResponseBodyExtensionStateMcp mcp) {
            this.mcp = mcp;
            return this;
        }
        public GetSatelliteExtensionResponseBodyExtensionStateMcp getMcp() {
            return this.mcp;
        }

        public GetSatelliteExtensionResponseBodyExtensionState setSkippedTools(java.util.List<GetSatelliteExtensionResponseBodyExtensionStateSkippedTools> skippedTools) {
            this.skippedTools = skippedTools;
            return this;
        }
        public java.util.List<GetSatelliteExtensionResponseBodyExtensionStateSkippedTools> getSkippedTools() {
            return this.skippedTools;
        }

        public GetSatelliteExtensionResponseBodyExtensionState setStage(String stage) {
            this.stage = stage;
            return this;
        }
        public String getStage() {
            return this.stage;
        }

        public GetSatelliteExtensionResponseBodyExtensionState setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetSatelliteExtensionResponseBodyExtensionState setTools(java.util.List<GetSatelliteExtensionResponseBodyExtensionStateTools> tools) {
            this.tools = tools;
            return this;
        }
        public java.util.List<GetSatelliteExtensionResponseBodyExtensionStateTools> getTools() {
            return this.tools;
        }

    }

    public static class GetSatelliteExtensionResponseBodyExtensionToolPolicies extends TeaModel {
        /**
         * <p>The target mode for the tool. Valid values:</p>
         * <ul>
         * <li>auto: The automatic mode.</li>
         * <li>hil: The human-in-the-loop mode.</li>
         * <li>disabled: The disabled mode.</li>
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

        public static GetSatelliteExtensionResponseBodyExtensionToolPolicies build(java.util.Map<String, ?> map) throws Exception {
            GetSatelliteExtensionResponseBodyExtensionToolPolicies self = new GetSatelliteExtensionResponseBodyExtensionToolPolicies();
            return TeaModel.build(map, self);
        }

        public GetSatelliteExtensionResponseBodyExtensionToolPolicies setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public GetSatelliteExtensionResponseBodyExtensionToolPolicies setToolName(String toolName) {
            this.toolName = toolName;
            return this;
        }
        public String getToolName() {
            return this.toolName;
        }

    }

    public static class GetSatelliteExtensionResponseBodyExtension extends TeaModel {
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
         * <li>auto: The automatic mode.</li>
         * <li>hil: The human-in-the-loop mode.</li>
         * <li>disabled: The disabled mode.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>disabled</p>
         */
        @NameInMap("defaultToolMode")
        public String defaultToolMode;

        /**
         * <p>The description of the extension. The value is an empty string if it is not set.</p>
         * 
         * <strong>example:</strong>
         * <p>Internal Jira MCP service</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The display name. The value is an empty string if it is not set.</p>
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
        public GetSatelliteExtensionResponseBodyExtensionMcp mcp;

        /**
         * <p>The runtime status of the extension. This status is asynchronously reported by the machine and may lag behind the current configuration. To determine whether the current configuration is applied, check the appliedConfigRevision field. The value is an empty object if the machine has not reported the extension.</p>
         */
        @NameInMap("state")
        public GetSatelliteExtensionResponseBodyExtensionState state;

        /**
         * <p>The mode settings for individual tools.</p>
         */
        @NameInMap("toolPolicies")
        public java.util.List<GetSatelliteExtensionResponseBodyExtensionToolPolicies> toolPolicies;

        /**
         * <p>The type of the extension. The current value is mcp.</p>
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

        public static GetSatelliteExtensionResponseBodyExtension build(java.util.Map<String, ?> map) throws Exception {
            GetSatelliteExtensionResponseBodyExtension self = new GetSatelliteExtensionResponseBodyExtension();
            return TeaModel.build(map, self);
        }

        public GetSatelliteExtensionResponseBodyExtension setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public GetSatelliteExtensionResponseBodyExtension setDefaultToolMode(String defaultToolMode) {
            this.defaultToolMode = defaultToolMode;
            return this;
        }
        public String getDefaultToolMode() {
            return this.defaultToolMode;
        }

        public GetSatelliteExtensionResponseBodyExtension setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetSatelliteExtensionResponseBodyExtension setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetSatelliteExtensionResponseBodyExtension setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetSatelliteExtensionResponseBodyExtension setExtensionName(String extensionName) {
            this.extensionName = extensionName;
            return this;
        }
        public String getExtensionName() {
            return this.extensionName;
        }

        public GetSatelliteExtensionResponseBodyExtension setMcp(GetSatelliteExtensionResponseBodyExtensionMcp mcp) {
            this.mcp = mcp;
            return this;
        }
        public GetSatelliteExtensionResponseBodyExtensionMcp getMcp() {
            return this.mcp;
        }

        public GetSatelliteExtensionResponseBodyExtension setState(GetSatelliteExtensionResponseBodyExtensionState state) {
            this.state = state;
            return this;
        }
        public GetSatelliteExtensionResponseBodyExtensionState getState() {
            return this.state;
        }

        public GetSatelliteExtensionResponseBodyExtension setToolPolicies(java.util.List<GetSatelliteExtensionResponseBodyExtensionToolPolicies> toolPolicies) {
            this.toolPolicies = toolPolicies;
            return this;
        }
        public java.util.List<GetSatelliteExtensionResponseBodyExtensionToolPolicies> getToolPolicies() {
            return this.toolPolicies;
        }

        public GetSatelliteExtensionResponseBodyExtension setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetSatelliteExtensionResponseBodyExtension setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

    }

}
