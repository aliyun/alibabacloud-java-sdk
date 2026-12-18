// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateMemoryStoreResponseBody extends TeaModel {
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
    public CreateMemoryStoreResponseBodyData data;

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

    public static CreateMemoryStoreResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateMemoryStoreResponseBody self = new CreateMemoryStoreResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateMemoryStoreResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateMemoryStoreResponseBody setData(CreateMemoryStoreResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateMemoryStoreResponseBodyData getData() {
        return this.data;
    }

    public CreateMemoryStoreResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public CreateMemoryStoreResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateMemoryStoreResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateMemoryStoreResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CreateMemoryStoreResponseBodyDataEncryption extends TeaModel {
        /**
         * <p>The encryption coverage version.</p>
         * 
         * <strong>example:</strong>
         * <p>memory-common-pool-memories-ots-v1</p>
         */
        @NameInMap("coverageVersion")
        public String coverageVersion;

        /**
         * <p>The key usage status.</p>
         * 
         * <strong>example:</strong>
         * <p>AVAILABLE</p>
         */
        @NameInMap("keyStatus")
        public String keyStatus;

        /**
         * <p>The masked key ID.</p>
         * 
         * <strong>example:</strong>
         * <p>****abcdef</p>
         */
        @NameInMap("maskedKeyId")
        public String maskedKeyId;

        /**
         * <p>The encryption mode.</p>
         * 
         * <strong>example:</strong>
         * <p>NONE</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>The verified coverage scope.</p>
         * 
         * <strong>example:</strong>
         * <p>OTS_BASE_TABLES</p>
         */
        @NameInMap("scope")
        public String scope;

        public static CreateMemoryStoreResponseBodyDataEncryption build(java.util.Map<String, ?> map) throws Exception {
            CreateMemoryStoreResponseBodyDataEncryption self = new CreateMemoryStoreResponseBodyDataEncryption();
            return TeaModel.build(map, self);
        }

        public CreateMemoryStoreResponseBodyDataEncryption setCoverageVersion(String coverageVersion) {
            this.coverageVersion = coverageVersion;
            return this;
        }
        public String getCoverageVersion() {
            return this.coverageVersion;
        }

        public CreateMemoryStoreResponseBodyDataEncryption setKeyStatus(String keyStatus) {
            this.keyStatus = keyStatus;
            return this;
        }
        public String getKeyStatus() {
            return this.keyStatus;
        }

        public CreateMemoryStoreResponseBodyDataEncryption setMaskedKeyId(String maskedKeyId) {
            this.maskedKeyId = maskedKeyId;
            return this;
        }
        public String getMaskedKeyId() {
            return this.maskedKeyId;
        }

        public CreateMemoryStoreResponseBodyDataEncryption setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public CreateMemoryStoreResponseBodyDataEncryption setScope(String scope) {
            this.scope = scope;
            return this;
        }
        public String getScope() {
            return this.scope;
        }

    }

    public static class CreateMemoryStoreResponseBodyDataImportProgress extends TeaModel {
        /**
         * <p>The import phase. PENDING indicates that the system is waiting for initialization. BACKFILLING indicates that backfilling is in progress. FOLLOWING indicates that historical data has transitioned to incremental consumption. RETRYING indicates that the system is retrying due to dependency errors.</p>
         * 
         * <strong>example:</strong>
         * <p>FOLLOWING</p>
         */
        @NameInMap("status")
        public String status;

        public static CreateMemoryStoreResponseBodyDataImportProgress build(java.util.Map<String, ?> map) throws Exception {
            CreateMemoryStoreResponseBodyDataImportProgress self = new CreateMemoryStoreResponseBodyDataImportProgress();
            return TeaModel.build(map, self);
        }

        public CreateMemoryStoreResponseBodyDataImportProgress setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class CreateMemoryStoreResponseBodyDataSourceResource extends TeaModel {
        /**
         * <p>The exact match for the primary agent name. If this parameter is omitted or an empty array is passed, all agents are imported.</p>
         */
        @NameInMap("agentIds")
        public java.util.List<String> agentIds;

        /**
         * <p>Matches any agent name in the trajectory. If this parameter is omitted or an empty array is passed, all agents are matched.</p>
         */
        @NameInMap("agentNames")
        public java.util.List<String> agentNames;

        /**
         * <p>Required when source is specified. Enter the name of the AgentLoop space to which the source belongs. The space must be in the same region as the workspace to which the memory store belongs. The system resolves the trajectory storage location in the background.</p>
         * 
         * <strong>example:</strong>
         * <p>support-demo</p>
         */
        @NameInMap("agentSpace")
        public String agentSpace;

        /**
         * <p>The start time for reading trajectories based on the trajectory reception time, in ISO 8601 format. If this parameter is omitted, the import starts from the creation time of the memory store.</p>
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
         * <p>Matches any service name. A trailing asterisk (*) is supported in the name. If this parameter is omitted or an empty array is passed, all services are matched.</p>
         */
        @NameInMap("serviceNames")
        public java.util.List<String> serviceNames;

        public static CreateMemoryStoreResponseBodyDataSourceResource build(java.util.Map<String, ?> map) throws Exception {
            CreateMemoryStoreResponseBodyDataSourceResource self = new CreateMemoryStoreResponseBodyDataSourceResource();
            return TeaModel.build(map, self);
        }

        public CreateMemoryStoreResponseBodyDataSourceResource setAgentIds(java.util.List<String> agentIds) {
            this.agentIds = agentIds;
            return this;
        }
        public java.util.List<String> getAgentIds() {
            return this.agentIds;
        }

        public CreateMemoryStoreResponseBodyDataSourceResource setAgentNames(java.util.List<String> agentNames) {
            this.agentNames = agentNames;
            return this;
        }
        public java.util.List<String> getAgentNames() {
            return this.agentNames;
        }

        public CreateMemoryStoreResponseBodyDataSourceResource setAgentSpace(String agentSpace) {
            this.agentSpace = agentSpace;
            return this;
        }
        public String getAgentSpace() {
            return this.agentSpace;
        }

        public CreateMemoryStoreResponseBodyDataSourceResource setBeginTime(String beginTime) {
            this.beginTime = beginTime;
            return this;
        }
        public String getBeginTime() {
            return this.beginTime;
        }

        public CreateMemoryStoreResponseBodyDataSourceResource setMinStepCount(Integer minStepCount) {
            this.minStepCount = minStepCount;
            return this;
        }
        public Integer getMinStepCount() {
            return this.minStepCount;
        }

        public CreateMemoryStoreResponseBodyDataSourceResource setServiceNames(java.util.List<String> serviceNames) {
            this.serviceNames = serviceNames;
            return this;
        }
        public java.util.List<String> getServiceNames() {
            return this.serviceNames;
        }

    }

    public static class CreateMemoryStoreResponseBodyDataSource extends TeaModel {
        /**
         * <p>Required when source is specified. Select an AgentLoop AgentSpace and trajectory filter conditions.</p>
         */
        @NameInMap("resource")
        public CreateMemoryStoreResponseBodyDataSourceResource resource;

        /**
         * <p>Required when source is specified. Set the value to TRAJECTORY, which indicates that AgentLoop trajectories are imported.</p>
         * 
         * <strong>example:</strong>
         * <p>TRAJECTORY</p>
         */
        @NameInMap("type")
        public String type;

        public static CreateMemoryStoreResponseBodyDataSource build(java.util.Map<String, ?> map) throws Exception {
            CreateMemoryStoreResponseBodyDataSource self = new CreateMemoryStoreResponseBodyDataSource();
            return TeaModel.build(map, self);
        }

        public CreateMemoryStoreResponseBodyDataSource setResource(CreateMemoryStoreResponseBodyDataSourceResource resource) {
            this.resource = resource;
            return this;
        }
        public CreateMemoryStoreResponseBodyDataSourceResource getResource() {
            return this.resource;
        }

        public CreateMemoryStoreResponseBodyDataSource setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class CreateMemoryStoreResponseBodyData extends TeaModel {
        /**
         * <p>The creation time. It is in RFC 3339 format. The Z at the end of the example indicates the UTC time zone.</p>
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
         * <p>Used to store long-term user preferences</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The data encryption settings.</p>
         */
        @NameInMap("encryption")
        public CreateMemoryStoreResponseBodyDataEncryption encryption;

        /**
         * <p>The number of events.</p>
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
         * <p>The progress of historical backfill and incremental consumption. This field is returned when an SLS source is bound.</p>
         */
        @NameInMap("importProgress")
        public CreateMemoryStoreResponseBodyDataImportProgress importProgress;

        /**
         * <p>The number of valid memories.</p>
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
         * <p>The automatic import source bound during creation. This field is returned only for memory stores configured with external imports.</p>
         */
        @NameInMap("source")
        public CreateMemoryStoreResponseBodyDataSource source;

        /**
         * <p>The lifecycle status of the MemoryStore.</p>
         * 
         * <strong>example:</strong>
         * <p>Ready</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The last updated time. It is in RFC 3339 format. The Z at the end of the example indicates the UTC time zone.</p>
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

        public static CreateMemoryStoreResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateMemoryStoreResponseBodyData self = new CreateMemoryStoreResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateMemoryStoreResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public CreateMemoryStoreResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateMemoryStoreResponseBodyData setEncryption(CreateMemoryStoreResponseBodyDataEncryption encryption) {
            this.encryption = encryption;
            return this;
        }
        public CreateMemoryStoreResponseBodyDataEncryption getEncryption() {
            return this.encryption;
        }

        public CreateMemoryStoreResponseBodyData setEventCount(Long eventCount) {
            this.eventCount = eventCount;
            return this;
        }
        public Long getEventCount() {
            return this.eventCount;
        }

        public CreateMemoryStoreResponseBodyData setExtractInstructions(String extractInstructions) {
            this.extractInstructions = extractInstructions;
            return this;
        }
        public String getExtractInstructions() {
            return this.extractInstructions;
        }

        public CreateMemoryStoreResponseBodyData setImportProgress(CreateMemoryStoreResponseBodyDataImportProgress importProgress) {
            this.importProgress = importProgress;
            return this;
        }
        public CreateMemoryStoreResponseBodyDataImportProgress getImportProgress() {
            return this.importProgress;
        }

        public CreateMemoryStoreResponseBodyData setMemoryCount(Long memoryCount) {
            this.memoryCount = memoryCount;
            return this;
        }
        public Long getMemoryCount() {
            return this.memoryCount;
        }

        public CreateMemoryStoreResponseBodyData setMemoryStoreId(String memoryStoreId) {
            this.memoryStoreId = memoryStoreId;
            return this;
        }
        public String getMemoryStoreId() {
            return this.memoryStoreId;
        }

        public CreateMemoryStoreResponseBodyData setMemoryStoreName(String memoryStoreName) {
            this.memoryStoreName = memoryStoreName;
            return this;
        }
        public String getMemoryStoreName() {
            return this.memoryStoreName;
        }

        public CreateMemoryStoreResponseBodyData setSource(CreateMemoryStoreResponseBodyDataSource source) {
            this.source = source;
            return this;
        }
        public CreateMemoryStoreResponseBodyDataSource getSource() {
            return this.source;
        }

        public CreateMemoryStoreResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public CreateMemoryStoreResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public CreateMemoryStoreResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
