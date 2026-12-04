// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class FetchSatelliteExtensionToolsResponseBody extends TeaModel {
    /**
     * <p>The error code. Examples: STARTUP_TIMEOUT (retrieval timed out), FETCH_BUSY (too many ongoing retrievals on the machine). If the retrieval is successful, an empty string is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>STARTUP_TIMEOUT</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message. It is an English technical message of up to 2 KiB in size, in which credentials are replaced with ***. Callers must not parse its content. If the retrieval is successful, an empty string is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>failed to connect to the MCP server: connection refused</p>
     */
    @NameInMap("errorMessage")
    public String errorMessage;

    /**
     * <p>The ID of the machine that performs the retrieval.</p>
     * 
     * <strong>example:</strong>
     * <p>c-0123456789abcdef</p>
     */
    @NameInMap("machineId")
    public String machineId;

    /**
     * <p>The connection information of the MCP server, which is for display purposes only.</p>
     */
    @NameInMap("mcp")
    public FetchSatelliteExtensionToolsResponseBodyMcp mcp;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0E5B3C2A-1D4F-4A6B-8C9D-7E1F2A3B4C5D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The tools that are not provided.</p>
     */
    @NameInMap("skippedTools")
    public java.util.List<FetchSatelliteExtensionToolsResponseBodySkippedTools> skippedTools;

    /**
     * <p>The stage where the failure occurred. Valid values: CONFIG, START, INITIALIZE, LIST_TOOLS. If the retrieval is successful, an empty string is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>INITIALIZE</p>
     */
    @NameInMap("stage")
    public String stage;

    /**
     * <p>The retrieval result. Valid values: READY (retrieval succeeded), ERROR (retrieval failed), UNSUPPORTED_TYPE (the machine does not support the extension type). Failures on the MCP server side, such as connection or authentication failures, are returned in this field while the HTTP status code remains 200.</p>
     * 
     * <strong>example:</strong>
     * <p>READY</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The retrieved tool catalog. If the retrieval fails, an empty array is returned.</p>
     */
    @NameInMap("tools")
    public java.util.List<FetchSatelliteExtensionToolsResponseBodyTools> tools;

    public static FetchSatelliteExtensionToolsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        FetchSatelliteExtensionToolsResponseBody self = new FetchSatelliteExtensionToolsResponseBody();
        return TeaModel.build(map, self);
    }

    public FetchSatelliteExtensionToolsResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public FetchSatelliteExtensionToolsResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public FetchSatelliteExtensionToolsResponseBody setMachineId(String machineId) {
        this.machineId = machineId;
        return this;
    }
    public String getMachineId() {
        return this.machineId;
    }

    public FetchSatelliteExtensionToolsResponseBody setMcp(FetchSatelliteExtensionToolsResponseBodyMcp mcp) {
        this.mcp = mcp;
        return this;
    }
    public FetchSatelliteExtensionToolsResponseBodyMcp getMcp() {
        return this.mcp;
    }

    public FetchSatelliteExtensionToolsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public FetchSatelliteExtensionToolsResponseBody setSkippedTools(java.util.List<FetchSatelliteExtensionToolsResponseBodySkippedTools> skippedTools) {
        this.skippedTools = skippedTools;
        return this;
    }
    public java.util.List<FetchSatelliteExtensionToolsResponseBodySkippedTools> getSkippedTools() {
        return this.skippedTools;
    }

    public FetchSatelliteExtensionToolsResponseBody setStage(String stage) {
        this.stage = stage;
        return this;
    }
    public String getStage() {
        return this.stage;
    }

    public FetchSatelliteExtensionToolsResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public FetchSatelliteExtensionToolsResponseBody setTools(java.util.List<FetchSatelliteExtensionToolsResponseBodyTools> tools) {
        this.tools = tools;
        return this;
    }
    public java.util.List<FetchSatelliteExtensionToolsResponseBodyTools> getTools() {
        return this.tools;
    }

    public static class FetchSatelliteExtensionToolsResponseBodyMcpServerInfo extends TeaModel {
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

        public static FetchSatelliteExtensionToolsResponseBodyMcpServerInfo build(java.util.Map<String, ?> map) throws Exception {
            FetchSatelliteExtensionToolsResponseBodyMcpServerInfo self = new FetchSatelliteExtensionToolsResponseBodyMcpServerInfo();
            return TeaModel.build(map, self);
        }

        public FetchSatelliteExtensionToolsResponseBodyMcpServerInfo setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public FetchSatelliteExtensionToolsResponseBodyMcpServerInfo setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class FetchSatelliteExtensionToolsResponseBodyMcp extends TeaModel {
        /**
         * <p>The MCP protocol version actually used.</p>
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
        public FetchSatelliteExtensionToolsResponseBodyMcpServerInfo serverInfo;

        /**
         * <p>The transport method actually used. Valid values: streamable-http, sse.</p>
         * 
         * <strong>example:</strong>
         * <p>streamable-http</p>
         */
        @NameInMap("transport")
        public String transport;

        public static FetchSatelliteExtensionToolsResponseBodyMcp build(java.util.Map<String, ?> map) throws Exception {
            FetchSatelliteExtensionToolsResponseBodyMcp self = new FetchSatelliteExtensionToolsResponseBodyMcp();
            return TeaModel.build(map, self);
        }

        public FetchSatelliteExtensionToolsResponseBodyMcp setProtocolVersion(String protocolVersion) {
            this.protocolVersion = protocolVersion;
            return this;
        }
        public String getProtocolVersion() {
            return this.protocolVersion;
        }

        public FetchSatelliteExtensionToolsResponseBodyMcp setServerInfo(FetchSatelliteExtensionToolsResponseBodyMcpServerInfo serverInfo) {
            this.serverInfo = serverInfo;
            return this;
        }
        public FetchSatelliteExtensionToolsResponseBodyMcpServerInfo getServerInfo() {
            return this.serverInfo;
        }

        public FetchSatelliteExtensionToolsResponseBodyMcp setTransport(String transport) {
            this.transport = transport;
            return this;
        }
        public String getTransport() {
            return this.transport;
        }

    }

    public static class FetchSatelliteExtensionToolsResponseBodySkippedTools extends TeaModel {
        /**
         * <p>The name of the tool.</p>
         * 
         * <strong>example:</strong>
         * <p>long_export</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The reason why the tool is not provided. Valid values: TASK_REQUIRED, INVALID_X_MCP_HEADER, DUPLICATE_NAME, INVALID_NAME, TOO_LARGE.</p>
         * 
         * <strong>example:</strong>
         * <p>TASK_REQUIRED</p>
         */
        @NameInMap("reason")
        public String reason;

        public static FetchSatelliteExtensionToolsResponseBodySkippedTools build(java.util.Map<String, ?> map) throws Exception {
            FetchSatelliteExtensionToolsResponseBodySkippedTools self = new FetchSatelliteExtensionToolsResponseBodySkippedTools();
            return TeaModel.build(map, self);
        }

        public FetchSatelliteExtensionToolsResponseBodySkippedTools setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public FetchSatelliteExtensionToolsResponseBodySkippedTools setReason(String reason) {
            this.reason = reason;
            return this;
        }
        public String getReason() {
            return this.reason;
        }

    }

    public static class FetchSatelliteExtensionToolsResponseBodyTools extends TeaModel {
        /**
         * <p>The name of the tool.</p>
         * 
         * <strong>example:</strong>
         * <p>search_issues</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The tool definition in the JSON text format of the MCP Tool object. Original numbers must be preserved during parsing.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;name&quot;:&quot;search_issues&quot;,&quot;description&quot;:&quot;Search issues.&quot;,&quot;inputSchema&quot;:{&quot;type&quot;:&quot;object&quot;}}</p>
         */
        @NameInMap("toolJson")
        public String toolJson;

        public static FetchSatelliteExtensionToolsResponseBodyTools build(java.util.Map<String, ?> map) throws Exception {
            FetchSatelliteExtensionToolsResponseBodyTools self = new FetchSatelliteExtensionToolsResponseBodyTools();
            return TeaModel.build(map, self);
        }

        public FetchSatelliteExtensionToolsResponseBodyTools setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public FetchSatelliteExtensionToolsResponseBodyTools setToolJson(String toolJson) {
            this.toolJson = toolJson;
            return this;
        }
        public String getToolJson() {
            return this.toolJson;
        }

    }

}
