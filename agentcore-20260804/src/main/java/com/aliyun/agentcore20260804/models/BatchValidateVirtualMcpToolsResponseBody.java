// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class BatchValidateVirtualMcpToolsResponseBody extends TeaModel {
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
    public BatchValidateVirtualMcpToolsResponseBodyData data;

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

    public static BatchValidateVirtualMcpToolsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        BatchValidateVirtualMcpToolsResponseBody self = new BatchValidateVirtualMcpToolsResponseBody();
        return TeaModel.build(map, self);
    }

    public BatchValidateVirtualMcpToolsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public BatchValidateVirtualMcpToolsResponseBody setData(BatchValidateVirtualMcpToolsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public BatchValidateVirtualMcpToolsResponseBodyData getData() {
        return this.data;
    }

    public BatchValidateVirtualMcpToolsResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public BatchValidateVirtualMcpToolsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public BatchValidateVirtualMcpToolsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public BatchValidateVirtualMcpToolsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesToolsCurrentDefinition extends TeaModel {
        /**
         * <p>The JSON schema for input parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:&quot;object&quot;,&quot;properties&quot;:{}}</p>
         */
        @NameInMap("inputSchema")
        public String inputSchema;

        /**
         * <p>The JSON schema for output results.</p>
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

        public static BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesToolsCurrentDefinition build(java.util.Map<String, ?> map) throws Exception {
            BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesToolsCurrentDefinition self = new BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesToolsCurrentDefinition();
            return TeaModel.build(map, self);
        }

        public BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesToolsCurrentDefinition setInputSchema(String inputSchema) {
            this.inputSchema = inputSchema;
            return this;
        }
        public String getInputSchema() {
            return this.inputSchema;
        }

        public BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesToolsCurrentDefinition setOutputSchema(String outputSchema) {
            this.outputSchema = outputSchema;
            return this;
        }
        public String getOutputSchema() {
            return this.outputSchema;
        }

        public BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesToolsCurrentDefinition setToolDescription(String toolDescription) {
            this.toolDescription = toolDescription;
            return this;
        }
        public String getToolDescription() {
            return this.toolDescription;
        }

        public BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesToolsCurrentDefinition setToolName(String toolName) {
            this.toolName = toolName;
            return this;
        }
        public String getToolName() {
            return this.toolName;
        }

    }

    public static class BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesTools extends TeaModel {
        /**
         * <p>The current definition. This field is not returned if the read operation fails or the tool does not exist.</p>
         */
        @NameInMap("currentDefinition")
        public BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesToolsCurrentDefinition currentDefinition;

        /**
         * <p>The digest of the current definition.</p>
         * 
         * <strong>example:</strong>
         * <p>e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855</p>
         */
        @NameInMap("currentDigest")
        public String currentDigest;

        /**
         * <p>The source tool name.</p>
         * 
         * <strong>example:</strong>
         * <p>get-current-time</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The digest saved at the time of selection.</p>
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

        public static BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesTools build(java.util.Map<String, ?> map) throws Exception {
            BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesTools self = new BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesTools();
            return TeaModel.build(map, self);
        }

        public BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesTools setCurrentDefinition(BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesToolsCurrentDefinition currentDefinition) {
            this.currentDefinition = currentDefinition;
            return this;
        }
        public BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesToolsCurrentDefinition getCurrentDefinition() {
            return this.currentDefinition;
        }

        public BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesTools setCurrentDigest(String currentDigest) {
            this.currentDigest = currentDigest;
            return this;
        }
        public String getCurrentDigest() {
            return this.currentDigest;
        }

        public BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesTools setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesTools setSavedDigest(String savedDigest) {
            this.savedDigest = savedDigest;
            return this;
        }
        public String getSavedDigest() {
            return this.savedDigest;
        }

        public BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesTools setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class BatchValidateVirtualMcpToolsResponseBodyDataItemsSources extends TeaModel {
        /**
         * <p>The virtual MCP IDs that reference this source. This field is for display purposes only.</p>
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
         * <p>The reason code for an unreadable source. A read failure is not treated as a tool deletion.</p>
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
        public java.util.List<BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesTools> tools;

        public static BatchValidateVirtualMcpToolsResponseBodyDataItemsSources build(java.util.Map<String, ?> map) throws Exception {
            BatchValidateVirtualMcpToolsResponseBodyDataItemsSources self = new BatchValidateVirtualMcpToolsResponseBodyDataItemsSources();
            return TeaModel.build(map, self);
        }

        public BatchValidateVirtualMcpToolsResponseBodyDataItemsSources setAffectedVirtualMcps(java.util.List<String> affectedVirtualMcps) {
            this.affectedVirtualMcps = affectedVirtualMcps;
            return this;
        }
        public java.util.List<String> getAffectedVirtualMcps() {
            return this.affectedVirtualMcps;
        }

        public BatchValidateVirtualMcpToolsResponseBodyDataItemsSources setCheckedAt(String checkedAt) {
            this.checkedAt = checkedAt;
            return this;
        }
        public String getCheckedAt() {
            return this.checkedAt;
        }

        public BatchValidateVirtualMcpToolsResponseBodyDataItemsSources setMcpServerId(String mcpServerId) {
            this.mcpServerId = mcpServerId;
            return this;
        }
        public String getMcpServerId() {
            return this.mcpServerId;
        }

        public BatchValidateVirtualMcpToolsResponseBodyDataItemsSources setReasonCode(String reasonCode) {
            this.reasonCode = reasonCode;
            return this;
        }
        public String getReasonCode() {
            return this.reasonCode;
        }

        public BatchValidateVirtualMcpToolsResponseBodyDataItemsSources setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public BatchValidateVirtualMcpToolsResponseBodyDataItemsSources setTools(java.util.List<BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesTools> tools) {
            this.tools = tools;
            return this;
        }
        public java.util.List<BatchValidateVirtualMcpToolsResponseBodyDataItemsSourcesTools> getTools() {
            return this.tools;
        }

    }

    public static class BatchValidateVirtualMcpToolsResponseBodyDataItems extends TeaModel {
        /**
         * <p>The revision number checked in this validation.</p>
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
        public java.util.List<BatchValidateVirtualMcpToolsResponseBodyDataItemsSources> sources;

        /**
         * <p>The checked virtual MCP ID.</p>
         * 
         * <strong>example:</strong>
         * <p>mcp-server-virtual-1</p>
         */
        @NameInMap("virtualMcpServerId")
        public String virtualMcpServerId;

        public static BatchValidateVirtualMcpToolsResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            BatchValidateVirtualMcpToolsResponseBodyDataItems self = new BatchValidateVirtualMcpToolsResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public BatchValidateVirtualMcpToolsResponseBodyDataItems setCheckedRevision(Long checkedRevision) {
            this.checkedRevision = checkedRevision;
            return this;
        }
        public Long getCheckedRevision() {
            return this.checkedRevision;
        }

        public BatchValidateVirtualMcpToolsResponseBodyDataItems setSources(java.util.List<BatchValidateVirtualMcpToolsResponseBodyDataItemsSources> sources) {
            this.sources = sources;
            return this;
        }
        public java.util.List<BatchValidateVirtualMcpToolsResponseBodyDataItemsSources> getSources() {
            return this.sources;
        }

        public BatchValidateVirtualMcpToolsResponseBodyDataItems setVirtualMcpServerId(String virtualMcpServerId) {
            this.virtualMcpServerId = virtualMcpServerId;
            return this;
        }
        public String getVirtualMcpServerId() {
            return this.virtualMcpServerId;
        }

    }

    public static class BatchValidateVirtualMcpToolsResponseBodyData extends TeaModel {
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
         * <p>The secure reason description returned only when the status is FAILED. It does not contain internal exceptions, credentials, or upstream raw responses. When querying a failed task, the API itself still returns a success response. You need to read data.status and this field.</p>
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
         * <p>The itemized validation report. Tool selections are not modified.</p>
         */
        @NameInMap("items")
        public java.util.List<BatchValidateVirtualMcpToolsResponseBodyDataItems> items;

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

        public static BatchValidateVirtualMcpToolsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            BatchValidateVirtualMcpToolsResponseBodyData self = new BatchValidateVirtualMcpToolsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public BatchValidateVirtualMcpToolsResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public BatchValidateVirtualMcpToolsResponseBodyData setFailureCode(String failureCode) {
            this.failureCode = failureCode;
            return this;
        }
        public String getFailureCode() {
            return this.failureCode;
        }

        public BatchValidateVirtualMcpToolsResponseBodyData setFailureMessage(String failureMessage) {
            this.failureMessage = failureMessage;
            return this;
        }
        public String getFailureMessage() {
            return this.failureMessage;
        }

        public BatchValidateVirtualMcpToolsResponseBodyData setFinishedAt(String finishedAt) {
            this.finishedAt = finishedAt;
            return this;
        }
        public String getFinishedAt() {
            return this.finishedAt;
        }

        public BatchValidateVirtualMcpToolsResponseBodyData setItems(java.util.List<BatchValidateVirtualMcpToolsResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<BatchValidateVirtualMcpToolsResponseBodyDataItems> getItems() {
            return this.items;
        }

        public BatchValidateVirtualMcpToolsResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public BatchValidateVirtualMcpToolsResponseBodyData setValidationId(String validationId) {
            this.validationId = validationId;
            return this;
        }
        public String getValidationId() {
            return this.validationId;
        }

    }

}
