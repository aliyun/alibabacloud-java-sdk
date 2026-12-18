// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetMemoryStoreResponseBody extends TeaModel {
    /**
     * <p>The business status code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The MemoryStore details.</p>
     */
    @NameInMap("data")
    public GetMemoryStoreResponseBodyData data;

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
     * <p>01A00000-0000-0000-0000-000000000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static GetMemoryStoreResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetMemoryStoreResponseBody self = new GetMemoryStoreResponseBody();
        return TeaModel.build(map, self);
    }

    public GetMemoryStoreResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetMemoryStoreResponseBody setData(GetMemoryStoreResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetMemoryStoreResponseBodyData getData() {
        return this.data;
    }

    public GetMemoryStoreResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetMemoryStoreResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetMemoryStoreResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetMemoryStoreResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetMemoryStoreResponseBodyDataEncryption extends TeaModel {
        /**
         * <p>The version of the verified coverage list.</p>
         * 
         * <strong>example:</strong>
         * <p>memory-common-pool-memories-ots-v1</p>
         */
        @NameInMap("coverageVersion")
        public String coverageVersion;

        /**
         * <p>The authorization and availability status of the customer key. Refer to the details for the real-time status.</p>
         * 
         * <strong>example:</strong>
         * <p>AVAILABLE</p>
         */
        @NameInMap("keyStatus")
        public String keyStatus;

        /**
         * <p>The masked ID of the customer-managed key.</p>
         * 
         * <strong>example:</strong>
         * <p>****abcdef</p>
         */
        @NameInMap("maskedKeyId")
        public String maskedKeyId;

        /**
         * <p>The encryption mode. Valid values: NONE (resource-level KMS encryption is disabled), PLATFORM_MANAGED (platform-managed encryption), and CUSTOMER_MANAGED (customer-managed encryption).</p>
         * 
         * <strong>example:</strong>
         * <p>NONE</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>The verified coverage. This field is omitted in NONE mode. Valid values: OTS_BASE_TABLES (independent base tables are verified) and UNVERIFIED (coverage is pending verification).</p>
         * 
         * <strong>example:</strong>
         * <p>OTS_BASE_TABLES</p>
         */
        @NameInMap("scope")
        public String scope;

        public static GetMemoryStoreResponseBodyDataEncryption build(java.util.Map<String, ?> map) throws Exception {
            GetMemoryStoreResponseBodyDataEncryption self = new GetMemoryStoreResponseBodyDataEncryption();
            return TeaModel.build(map, self);
        }

        public GetMemoryStoreResponseBodyDataEncryption setCoverageVersion(String coverageVersion) {
            this.coverageVersion = coverageVersion;
            return this;
        }
        public String getCoverageVersion() {
            return this.coverageVersion;
        }

        public GetMemoryStoreResponseBodyDataEncryption setKeyStatus(String keyStatus) {
            this.keyStatus = keyStatus;
            return this;
        }
        public String getKeyStatus() {
            return this.keyStatus;
        }

        public GetMemoryStoreResponseBodyDataEncryption setMaskedKeyId(String maskedKeyId) {
            this.maskedKeyId = maskedKeyId;
            return this;
        }
        public String getMaskedKeyId() {
            return this.maskedKeyId;
        }

        public GetMemoryStoreResponseBodyDataEncryption setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public GetMemoryStoreResponseBodyDataEncryption setScope(String scope) {
            this.scope = scope;
            return this;
        }
        public String getScope() {
            return this.scope;
        }

    }

    public static class GetMemoryStoreResponseBodyDataImportProgress extends TeaModel {
        /**
         * <p>The import phase. Valid values: PENDING (waiting for initialization), BACKFILLING (backfilling in progress), FOLLOWING (historical data has transitioned to incremental consumption), and RETRYING (retrying due to dependency errors).</p>
         * 
         * <strong>example:</strong>
         * <p>FOLLOWING</p>
         */
        @NameInMap("status")
        public String status;

        public static GetMemoryStoreResponseBodyDataImportProgress build(java.util.Map<String, ?> map) throws Exception {
            GetMemoryStoreResponseBodyDataImportProgress self = new GetMemoryStoreResponseBodyDataImportProgress();
            return TeaModel.build(map, self);
        }

        public GetMemoryStoreResponseBodyDataImportProgress setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class GetMemoryStoreResponseBodyDataSourceResource extends TeaModel {
        /**
         * <p>Exact match for the primary agent name. If this parameter is omitted or an empty array is passed, all agents are imported.</p>
         */
        @NameInMap("agentIds")
        public java.util.List<String> agentIds;

        /**
         * <p>Matches any agent name in the trajectory. If this parameter is omitted or an empty array is passed, all agents are matched.</p>
         */
        @NameInMap("agentNames")
        public java.util.List<String> agentNames;

        /**
         * <p>Required when source is specified. Enter the name of the AgentLoop space to which the source belongs. It must be in the same region as the workspace to which the memory space belongs. The backend parses the trajectory storage location.</p>
         * 
         * <strong>example:</strong>
         * <p>support-demo</p>
         */
        @NameInMap("agentSpace")
        public String agentSpace;

        /**
         * <p>Read by trajectory reception time in ISO 8601 format. If this parameter is omitted, the import starts from the creation time of the memory space.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-02T06:00:00Z</p>
         */
        @NameInMap("beginTime")
        public String beginTime;

        /**
         * <p>A non-negative integer. If this parameter is omitted, no limit is applied.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("minStepCount")
        public Integer minStepCount;

        /**
         * <p>Matches any service name. A single asterisk at the end of the name is supported. If this parameter is omitted or an empty array is passed, all services are matched.</p>
         */
        @NameInMap("serviceNames")
        public java.util.List<String> serviceNames;

        public static GetMemoryStoreResponseBodyDataSourceResource build(java.util.Map<String, ?> map) throws Exception {
            GetMemoryStoreResponseBodyDataSourceResource self = new GetMemoryStoreResponseBodyDataSourceResource();
            return TeaModel.build(map, self);
        }

        public GetMemoryStoreResponseBodyDataSourceResource setAgentIds(java.util.List<String> agentIds) {
            this.agentIds = agentIds;
            return this;
        }
        public java.util.List<String> getAgentIds() {
            return this.agentIds;
        }

        public GetMemoryStoreResponseBodyDataSourceResource setAgentNames(java.util.List<String> agentNames) {
            this.agentNames = agentNames;
            return this;
        }
        public java.util.List<String> getAgentNames() {
            return this.agentNames;
        }

        public GetMemoryStoreResponseBodyDataSourceResource setAgentSpace(String agentSpace) {
            this.agentSpace = agentSpace;
            return this;
        }
        public String getAgentSpace() {
            return this.agentSpace;
        }

        public GetMemoryStoreResponseBodyDataSourceResource setBeginTime(String beginTime) {
            this.beginTime = beginTime;
            return this;
        }
        public String getBeginTime() {
            return this.beginTime;
        }

        public GetMemoryStoreResponseBodyDataSourceResource setMinStepCount(Integer minStepCount) {
            this.minStepCount = minStepCount;
            return this;
        }
        public Integer getMinStepCount() {
            return this.minStepCount;
        }

        public GetMemoryStoreResponseBodyDataSourceResource setServiceNames(java.util.List<String> serviceNames) {
            this.serviceNames = serviceNames;
            return this;
        }
        public java.util.List<String> getServiceNames() {
            return this.serviceNames;
        }

    }

    public static class GetMemoryStoreResponseBodyDataSource extends TeaModel {
        /**
         * <p>Required when source is specified. Select the AgentLoop AgentSpace and trajectory filter conditions.</p>
         */
        @NameInMap("resource")
        public GetMemoryStoreResponseBodyDataSourceResource resource;

        /**
         * <p>Required when source is specified. Valid values: TRAJECTORY (imports AgentLoop trajectories).</p>
         * 
         * <strong>example:</strong>
         * <p>TRAJECTORY</p>
         */
        @NameInMap("type")
        public String type;

        public static GetMemoryStoreResponseBodyDataSource build(java.util.Map<String, ?> map) throws Exception {
            GetMemoryStoreResponseBodyDataSource self = new GetMemoryStoreResponseBodyDataSource();
            return TeaModel.build(map, self);
        }

        public GetMemoryStoreResponseBodyDataSource setResource(GetMemoryStoreResponseBodyDataSourceResource resource) {
            this.resource = resource;
            return this;
        }
        public GetMemoryStoreResponseBodyDataSourceResource getResource() {
            return this.resource;
        }

        public GetMemoryStoreResponseBodyDataSource setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetMemoryStoreResponseBodyData extends TeaModel {
        /**
         * <p>The creation time. The time is in RFC 3339 format. The Z at the end of the example indicates the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-23T10:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The MemoryStore description.</p>
         * 
         * <strong>example:</strong>
         * <p>Used to save long-term user preferences</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The encryption mode and verified coverage of the current memory store.</p>
         */
        @NameInMap("encryption")
        public GetMemoryStoreResponseBodyDataEncryption encryption;

        /**
         * <p>The number of events. You can query this by calling GetMemoryStore.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("eventCount")
        public Long eventCount;

        /**
         * <p>The custom extraction instructions.</p>
         * 
         * <strong>example:</strong>
         * <p>Extract only long-term preferences explicitly expressed by the user</p>
         */
        @NameInMap("extractInstructions")
        public String extractInstructions;

        /**
         * <p>The historical backfill and incremental consumption progress returned when an SLS source is bound.</p>
         */
        @NameInMap("importProgress")
        public GetMemoryStoreResponseBodyDataImportProgress importProgress;

        /**
         * <p>The number of valid memories. You can query this by calling GetMemoryStore.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("memoryCount")
        public Long memoryCount;

        /**
         * <p>The MemoryStore ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ms-2f5f9c5a8d0e4c3b</p>
         */
        @NameInMap("memoryStoreId")
        public String memoryStoreId;

        /**
         * <p>The MemoryStore name. It cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>customer-memory</p>
         */
        @NameInMap("memoryStoreName")
        public String memoryStoreName;

        /**
         * <p>The automatic import source bound during creation. This field is returned only for memory spaces configured with external imports.</p>
         */
        @NameInMap("source")
        public GetMemoryStoreResponseBodyDataSource source;

        /**
         * <p>The lifecycle status of the MemoryStore.</p>
         * 
         * <strong>example:</strong>
         * <p>Ready</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The last update time. The time is in RFC 3339 format. The Z at the end of the example indicates the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-23T10:05:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        /**
         * <p>The ID of the AgentCore workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-2f5f9c5a8d0e4c3b</p>
         */
        @NameInMap("workspaceId")
        public String workspaceId;

        public static GetMemoryStoreResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetMemoryStoreResponseBodyData self = new GetMemoryStoreResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetMemoryStoreResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetMemoryStoreResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetMemoryStoreResponseBodyData setEncryption(GetMemoryStoreResponseBodyDataEncryption encryption) {
            this.encryption = encryption;
            return this;
        }
        public GetMemoryStoreResponseBodyDataEncryption getEncryption() {
            return this.encryption;
        }

        public GetMemoryStoreResponseBodyData setEventCount(Long eventCount) {
            this.eventCount = eventCount;
            return this;
        }
        public Long getEventCount() {
            return this.eventCount;
        }

        public GetMemoryStoreResponseBodyData setExtractInstructions(String extractInstructions) {
            this.extractInstructions = extractInstructions;
            return this;
        }
        public String getExtractInstructions() {
            return this.extractInstructions;
        }

        public GetMemoryStoreResponseBodyData setImportProgress(GetMemoryStoreResponseBodyDataImportProgress importProgress) {
            this.importProgress = importProgress;
            return this;
        }
        public GetMemoryStoreResponseBodyDataImportProgress getImportProgress() {
            return this.importProgress;
        }

        public GetMemoryStoreResponseBodyData setMemoryCount(Long memoryCount) {
            this.memoryCount = memoryCount;
            return this;
        }
        public Long getMemoryCount() {
            return this.memoryCount;
        }

        public GetMemoryStoreResponseBodyData setMemoryStoreId(String memoryStoreId) {
            this.memoryStoreId = memoryStoreId;
            return this;
        }
        public String getMemoryStoreId() {
            return this.memoryStoreId;
        }

        public GetMemoryStoreResponseBodyData setMemoryStoreName(String memoryStoreName) {
            this.memoryStoreName = memoryStoreName;
            return this;
        }
        public String getMemoryStoreName() {
            return this.memoryStoreName;
        }

        public GetMemoryStoreResponseBodyData setSource(GetMemoryStoreResponseBodyDataSource source) {
            this.source = source;
            return this;
        }
        public GetMemoryStoreResponseBodyDataSource getSource() {
            return this.source;
        }

        public GetMemoryStoreResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetMemoryStoreResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public GetMemoryStoreResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
