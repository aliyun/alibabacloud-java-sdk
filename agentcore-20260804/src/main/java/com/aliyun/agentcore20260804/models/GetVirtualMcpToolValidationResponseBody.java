// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetVirtualMcpToolValidationResponseBody extends TeaModel {
    /**
     * <p>The business status code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The validation result.</p>
     */
    @NameInMap("data")
    public GetVirtualMcpToolValidationResponseBodyData data;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The response message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>request-123456</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static GetVirtualMcpToolValidationResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetVirtualMcpToolValidationResponseBody self = new GetVirtualMcpToolValidationResponseBody();
        return TeaModel.build(map, self);
    }

    public GetVirtualMcpToolValidationResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetVirtualMcpToolValidationResponseBody setData(GetVirtualMcpToolValidationResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetVirtualMcpToolValidationResponseBodyData getData() {
        return this.data;
    }

    public GetVirtualMcpToolValidationResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetVirtualMcpToolValidationResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetVirtualMcpToolValidationResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetVirtualMcpToolValidationResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetVirtualMcpToolValidationResponseBodyDataItemsSourcesToolsCurrentDefinition extends TeaModel {
        /**
         * <p>The JSON Schema for input parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:&quot;object&quot;,&quot;properties&quot;:{}}</p>
         */
        @NameInMap("inputSchema")
        public String inputSchema;

        /**
         * <p>The JSON Schema for output results.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:&quot;object&quot;,&quot;properties&quot;:{&quot;time&quot;:{&quot;type&quot;:&quot;string&quot;}}}</p>
         */
        @NameInMap("outputSchema")
        public String outputSchema;

        /**
         * <p>The tool description.</p>
         * 
         * <strong>example:</strong>
         * <p>Get the current time</p>
         */
        @NameInMap("toolDescription")
        public String toolDescription;

        /**
         * <p>The tool name.</p>
         * 
         * <strong>example:</strong>
         * <p>get-current-time</p>
         */
        @NameInMap("toolName")
        public String toolName;

        public static GetVirtualMcpToolValidationResponseBodyDataItemsSourcesToolsCurrentDefinition build(java.util.Map<String, ?> map) throws Exception {
            GetVirtualMcpToolValidationResponseBodyDataItemsSourcesToolsCurrentDefinition self = new GetVirtualMcpToolValidationResponseBodyDataItemsSourcesToolsCurrentDefinition();
            return TeaModel.build(map, self);
        }

        public GetVirtualMcpToolValidationResponseBodyDataItemsSourcesToolsCurrentDefinition setInputSchema(String inputSchema) {
            this.inputSchema = inputSchema;
            return this;
        }
        public String getInputSchema() {
            return this.inputSchema;
        }

        public GetVirtualMcpToolValidationResponseBodyDataItemsSourcesToolsCurrentDefinition setOutputSchema(String outputSchema) {
            this.outputSchema = outputSchema;
            return this;
        }
        public String getOutputSchema() {
            return this.outputSchema;
        }

        public GetVirtualMcpToolValidationResponseBodyDataItemsSourcesToolsCurrentDefinition setToolDescription(String toolDescription) {
            this.toolDescription = toolDescription;
            return this;
        }
        public String getToolDescription() {
            return this.toolDescription;
        }

        public GetVirtualMcpToolValidationResponseBodyDataItemsSourcesToolsCurrentDefinition setToolName(String toolName) {
            this.toolName = toolName;
            return this;
        }
        public String getToolName() {
            return this.toolName;
        }

    }

    public static class GetVirtualMcpToolValidationResponseBodyDataItemsSourcesTools extends TeaModel {
        /**
         * <p>The current definition. This field is not returned if the read fails or the tool does not exist.</p>
         */
        @NameInMap("currentDefinition")
        public GetVirtualMcpToolValidationResponseBodyDataItemsSourcesToolsCurrentDefinition currentDefinition;

        /**
         * <p>The digest of the current definition.</p>
         * 
         * <strong>example:</strong>
         * <p>e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855</p>
         */
        @NameInMap("currentDigest")
        public String currentDigest;

        /**
         * <p>The name of the source tool.</p>
         * 
         * <strong>example:</strong>
         * <p>get-current-time</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The digest saved upon selection.</p>
         * 
         * <strong>example:</strong>
         * <p>e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855</p>
         */
        @NameInMap("savedDigest")
        public String savedDigest;

        /**
         * <p>The tool status. Valid values: UNCHANGED, CHANGED, REMOVED, and UNKNOWN.</p>
         * 
         * <strong>example:</strong>
         * <p>UNCHANGED</p>
         */
        @NameInMap("status")
        public String status;

        public static GetVirtualMcpToolValidationResponseBodyDataItemsSourcesTools build(java.util.Map<String, ?> map) throws Exception {
            GetVirtualMcpToolValidationResponseBodyDataItemsSourcesTools self = new GetVirtualMcpToolValidationResponseBodyDataItemsSourcesTools();
            return TeaModel.build(map, self);
        }

        public GetVirtualMcpToolValidationResponseBodyDataItemsSourcesTools setCurrentDefinition(GetVirtualMcpToolValidationResponseBodyDataItemsSourcesToolsCurrentDefinition currentDefinition) {
            this.currentDefinition = currentDefinition;
            return this;
        }
        public GetVirtualMcpToolValidationResponseBodyDataItemsSourcesToolsCurrentDefinition getCurrentDefinition() {
            return this.currentDefinition;
        }

        public GetVirtualMcpToolValidationResponseBodyDataItemsSourcesTools setCurrentDigest(String currentDigest) {
            this.currentDigest = currentDigest;
            return this;
        }
        public String getCurrentDigest() {
            return this.currentDigest;
        }

        public GetVirtualMcpToolValidationResponseBodyDataItemsSourcesTools setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetVirtualMcpToolValidationResponseBodyDataItemsSourcesTools setSavedDigest(String savedDigest) {
            this.savedDigest = savedDigest;
            return this;
        }
        public String getSavedDigest() {
            return this.savedDigest;
        }

        public GetVirtualMcpToolValidationResponseBodyDataItemsSourcesTools setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class GetVirtualMcpToolValidationResponseBodyDataItemsSources extends TeaModel {
        /**
         * <p>The IDs of the virtual MCPs that reference this source. This field is for display purposes only.</p>
         */
        @NameInMap("affectedVirtualMcps")
        public java.util.List<String> affectedVirtualMcps;

        /**
         * <p>The source check time in UTC ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-25T10:00:03Z</p>
         */
        @NameInMap("checkedAt")
        public String checkedAt;

        /**
         * <p>The source MCP ID.</p>
         * 
         * <strong>example:</strong>
         * <p>mcp-server-source-1</p>
         */
        @NameInMap("mcpServerId")
        public String mcpServerId;

        /**
         * <p>The reason code for an unreadable source. A read failure is not treated as tool deletion.</p>
         * 
         * <strong>example:</strong>
         * <p>SourceUnavailable</p>
         */
        @NameInMap("reasonCode")
        public String reasonCode;

        /**
         * <p>The source read status. Valid values: AVAILABLE and UNKNOWN.</p>
         * 
         * <strong>example:</strong>
         * <p>AVAILABLE</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The validation results of the selected tools.</p>
         */
        @NameInMap("tools")
        public java.util.List<GetVirtualMcpToolValidationResponseBodyDataItemsSourcesTools> tools;

        public static GetVirtualMcpToolValidationResponseBodyDataItemsSources build(java.util.Map<String, ?> map) throws Exception {
            GetVirtualMcpToolValidationResponseBodyDataItemsSources self = new GetVirtualMcpToolValidationResponseBodyDataItemsSources();
            return TeaModel.build(map, self);
        }

        public GetVirtualMcpToolValidationResponseBodyDataItemsSources setAffectedVirtualMcps(java.util.List<String> affectedVirtualMcps) {
            this.affectedVirtualMcps = affectedVirtualMcps;
            return this;
        }
        public java.util.List<String> getAffectedVirtualMcps() {
            return this.affectedVirtualMcps;
        }

        public GetVirtualMcpToolValidationResponseBodyDataItemsSources setCheckedAt(String checkedAt) {
            this.checkedAt = checkedAt;
            return this;
        }
        public String getCheckedAt() {
            return this.checkedAt;
        }

        public GetVirtualMcpToolValidationResponseBodyDataItemsSources setMcpServerId(String mcpServerId) {
            this.mcpServerId = mcpServerId;
            return this;
        }
        public String getMcpServerId() {
            return this.mcpServerId;
        }

        public GetVirtualMcpToolValidationResponseBodyDataItemsSources setReasonCode(String reasonCode) {
            this.reasonCode = reasonCode;
            return this;
        }
        public String getReasonCode() {
            return this.reasonCode;
        }

        public GetVirtualMcpToolValidationResponseBodyDataItemsSources setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetVirtualMcpToolValidationResponseBodyDataItemsSources setTools(java.util.List<GetVirtualMcpToolValidationResponseBodyDataItemsSourcesTools> tools) {
            this.tools = tools;
            return this;
        }
        public java.util.List<GetVirtualMcpToolValidationResponseBodyDataItemsSourcesTools> getTools() {
            return this.tools;
        }

    }

    public static class GetVirtualMcpToolValidationResponseBodyDataItems extends TeaModel {
        /**
         * <p>The revision number for this check.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("checkedRevision")
        public Long checkedRevision;

        /**
         * <p>The results returned by source.</p>
         */
        @NameInMap("sources")
        public java.util.List<GetVirtualMcpToolValidationResponseBodyDataItemsSources> sources;

        /**
         * <p>The ID of the checked virtual MCP.</p>
         * 
         * <strong>example:</strong>
         * <p>mcp-server-virtual-1</p>
         */
        @NameInMap("virtualMcpServerId")
        public String virtualMcpServerId;

        public static GetVirtualMcpToolValidationResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            GetVirtualMcpToolValidationResponseBodyDataItems self = new GetVirtualMcpToolValidationResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public GetVirtualMcpToolValidationResponseBodyDataItems setCheckedRevision(Long checkedRevision) {
            this.checkedRevision = checkedRevision;
            return this;
        }
        public Long getCheckedRevision() {
            return this.checkedRevision;
        }

        public GetVirtualMcpToolValidationResponseBodyDataItems setSources(java.util.List<GetVirtualMcpToolValidationResponseBodyDataItemsSources> sources) {
            this.sources = sources;
            return this;
        }
        public java.util.List<GetVirtualMcpToolValidationResponseBodyDataItemsSources> getSources() {
            return this.sources;
        }

        public GetVirtualMcpToolValidationResponseBodyDataItems setVirtualMcpServerId(String virtualMcpServerId) {
            this.virtualMcpServerId = virtualMcpServerId;
            return this;
        }
        public String getVirtualMcpServerId() {
            return this.virtualMcpServerId;
        }

    }

    public static class GetVirtualMcpToolValidationResponseBodyData extends TeaModel {
        /**
         * <p>The validation submission time in UTC ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-25T10:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>Returned only when the status is FAILED. Workspace.NotFound indicates that the workspace no longer exists during execution. ValidationFailed indicates a task execution exception. Source MCP read failures are returned through items.sources.reasonCode, and the corresponding task status is PARTIAL_FAILED.</p>
         * 
         * <strong>example:</strong>
         * <p>ValidationFailed</p>
         */
        @NameInMap("failureCode")
        public String failureCode;

        /**
         * <p>The secure reason description returned only when the status is FAILED. It does not contain internal exceptions, credentials, or upstream raw responses. When querying a failed task, the API operation itself still succeeds. You need to read data.status and this field.</p>
         * 
         * <strong>example:</strong>
         * <p>Failed to validate virtual MCP tools.</p>
         */
        @NameInMap("failureMessage")
        public String failureMessage;

        /**
         * <p>The validation completion time in UTC ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-25T10:00:05Z</p>
         */
        @NameInMap("finishedAt")
        public String finishedAt;

        /**
         * <p>The itemized validation report. Tool selection is not modified.</p>
         */
        @NameInMap("items")
        public java.util.List<GetVirtualMcpToolValidationResponseBodyDataItems> items;

        /**
         * <p>The validation status. Valid values: PENDING, RUNNING, COMPLETED, PARTIAL_FAILED, and FAILED.</p>
         * 
         * <strong>example:</strong>
         * <p>COMPLETED</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The validation task ID.</p>
         * 
         * <strong>example:</strong>
         * <p>val-1234567890</p>
         */
        @NameInMap("validationId")
        public String validationId;

        public static GetVirtualMcpToolValidationResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetVirtualMcpToolValidationResponseBodyData self = new GetVirtualMcpToolValidationResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetVirtualMcpToolValidationResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetVirtualMcpToolValidationResponseBodyData setFailureCode(String failureCode) {
            this.failureCode = failureCode;
            return this;
        }
        public String getFailureCode() {
            return this.failureCode;
        }

        public GetVirtualMcpToolValidationResponseBodyData setFailureMessage(String failureMessage) {
            this.failureMessage = failureMessage;
            return this;
        }
        public String getFailureMessage() {
            return this.failureMessage;
        }

        public GetVirtualMcpToolValidationResponseBodyData setFinishedAt(String finishedAt) {
            this.finishedAt = finishedAt;
            return this;
        }
        public String getFinishedAt() {
            return this.finishedAt;
        }

        public GetVirtualMcpToolValidationResponseBodyData setItems(java.util.List<GetVirtualMcpToolValidationResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<GetVirtualMcpToolValidationResponseBodyDataItems> getItems() {
            return this.items;
        }

        public GetVirtualMcpToolValidationResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetVirtualMcpToolValidationResponseBodyData setValidationId(String validationId) {
            this.validationId = validationId;
            return this;
        }
        public String getValidationId() {
            return this.validationId;
        }

    }

}
