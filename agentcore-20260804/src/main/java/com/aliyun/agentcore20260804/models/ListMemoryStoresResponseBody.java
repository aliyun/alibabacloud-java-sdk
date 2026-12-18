// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListMemoryStoresResponseBody extends TeaModel {
    /**
     * <p>The business status code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>Indicates whether the current workspace allows the creation of Memory V2 instances that use customer-managed keys.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("customerManagedEncryptionAvailable")
    public Boolean customerManagedEncryptionAvailable;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The list of MemoryStores.</p>
     */
    @NameInMap("items")
    public java.util.List<ListMemoryStoresResponseBodyItems> items;

    /**
     * <p>The maximum number of records per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The response message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The pagination token for the next page.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJvZmZzZXQiOjEwfQ==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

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
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    /**
     * <p>The total number of records.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("totalCount")
    public Long totalCount;

    public static ListMemoryStoresResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListMemoryStoresResponseBody self = new ListMemoryStoresResponseBody();
        return TeaModel.build(map, self);
    }

    public ListMemoryStoresResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListMemoryStoresResponseBody setCustomerManagedEncryptionAvailable(Boolean customerManagedEncryptionAvailable) {
        this.customerManagedEncryptionAvailable = customerManagedEncryptionAvailable;
        return this;
    }
    public Boolean getCustomerManagedEncryptionAvailable() {
        return this.customerManagedEncryptionAvailable;
    }

    public ListMemoryStoresResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListMemoryStoresResponseBody setItems(java.util.List<ListMemoryStoresResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListMemoryStoresResponseBodyItems> getItems() {
        return this.items;
    }

    public ListMemoryStoresResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListMemoryStoresResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListMemoryStoresResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListMemoryStoresResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListMemoryStoresResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ListMemoryStoresResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class ListMemoryStoresResponseBodyItemsEncryption extends TeaModel {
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
         * <p>The masked identifier of the customer-managed key.</p>
         * 
         * <strong>example:</strong>
         * <p>****abcdef</p>
         */
        @NameInMap("maskedKeyId")
        public String maskedKeyId;

        /**
         * <p>The encryption mode. Valid values: NONE (resource-level KMS encryption is disabled), PLATFORM_MANAGED (platform-managed), and CUSTOMER_MANAGED (customer-managed).</p>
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

        public static ListMemoryStoresResponseBodyItemsEncryption build(java.util.Map<String, ?> map) throws Exception {
            ListMemoryStoresResponseBodyItemsEncryption self = new ListMemoryStoresResponseBodyItemsEncryption();
            return TeaModel.build(map, self);
        }

        public ListMemoryStoresResponseBodyItemsEncryption setCoverageVersion(String coverageVersion) {
            this.coverageVersion = coverageVersion;
            return this;
        }
        public String getCoverageVersion() {
            return this.coverageVersion;
        }

        public ListMemoryStoresResponseBodyItemsEncryption setKeyStatus(String keyStatus) {
            this.keyStatus = keyStatus;
            return this;
        }
        public String getKeyStatus() {
            return this.keyStatus;
        }

        public ListMemoryStoresResponseBodyItemsEncryption setMaskedKeyId(String maskedKeyId) {
            this.maskedKeyId = maskedKeyId;
            return this;
        }
        public String getMaskedKeyId() {
            return this.maskedKeyId;
        }

        public ListMemoryStoresResponseBodyItemsEncryption setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public ListMemoryStoresResponseBodyItemsEncryption setScope(String scope) {
            this.scope = scope;
            return this;
        }
        public String getScope() {
            return this.scope;
        }

    }

    public static class ListMemoryStoresResponseBodyItemsImportProgress extends TeaModel {
        /**
         * <p>PENDING indicates waiting for initialization. BACKFILLING indicates backfilling is in progress. FOLLOWING indicates that historical data has transitioned to incremental consumption. RETRYING indicates that a retry is in progress due to a dependency error.</p>
         * 
         * <strong>example:</strong>
         * <p>FOLLOWING</p>
         */
        @NameInMap("status")
        public String status;

        public static ListMemoryStoresResponseBodyItemsImportProgress build(java.util.Map<String, ?> map) throws Exception {
            ListMemoryStoresResponseBodyItemsImportProgress self = new ListMemoryStoresResponseBodyItemsImportProgress();
            return TeaModel.build(map, self);
        }

        public ListMemoryStoresResponseBodyItemsImportProgress setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class ListMemoryStoresResponseBodyItemsSourceResource extends TeaModel {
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
         * <p>Required when source is specified. Enter the name of the AgentLoop space to which the source belongs. It must be in the same region as the workspace to which the memory store belongs. The backend parses the trajectory storage location.</p>
         * 
         * <strong>example:</strong>
         * <p>support-demo</p>
         */
        @NameInMap("agentSpace")
        public String agentSpace;

        /**
         * <p>Read by trajectory reception time in ISO 8601 format. If this parameter is omitted, the import starts from the creation time of the memory store.</p>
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

        public static ListMemoryStoresResponseBodyItemsSourceResource build(java.util.Map<String, ?> map) throws Exception {
            ListMemoryStoresResponseBodyItemsSourceResource self = new ListMemoryStoresResponseBodyItemsSourceResource();
            return TeaModel.build(map, self);
        }

        public ListMemoryStoresResponseBodyItemsSourceResource setAgentIds(java.util.List<String> agentIds) {
            this.agentIds = agentIds;
            return this;
        }
        public java.util.List<String> getAgentIds() {
            return this.agentIds;
        }

        public ListMemoryStoresResponseBodyItemsSourceResource setAgentNames(java.util.List<String> agentNames) {
            this.agentNames = agentNames;
            return this;
        }
        public java.util.List<String> getAgentNames() {
            return this.agentNames;
        }

        public ListMemoryStoresResponseBodyItemsSourceResource setAgentSpace(String agentSpace) {
            this.agentSpace = agentSpace;
            return this;
        }
        public String getAgentSpace() {
            return this.agentSpace;
        }

        public ListMemoryStoresResponseBodyItemsSourceResource setBeginTime(String beginTime) {
            this.beginTime = beginTime;
            return this;
        }
        public String getBeginTime() {
            return this.beginTime;
        }

        public ListMemoryStoresResponseBodyItemsSourceResource setMinStepCount(Integer minStepCount) {
            this.minStepCount = minStepCount;
            return this;
        }
        public Integer getMinStepCount() {
            return this.minStepCount;
        }

        public ListMemoryStoresResponseBodyItemsSourceResource setServiceNames(java.util.List<String> serviceNames) {
            this.serviceNames = serviceNames;
            return this;
        }
        public java.util.List<String> getServiceNames() {
            return this.serviceNames;
        }

    }

    public static class ListMemoryStoresResponseBodyItemsSource extends TeaModel {
        /**
         * <p>Required when source is specified. Select the AgentLoop AgentSpace and trajectory filter conditions.</p>
         */
        @NameInMap("resource")
        public ListMemoryStoresResponseBodyItemsSourceResource resource;

        /**
         * <p>Required when source is specified. Valid value: TRAJECTORY (imports AgentLoop trajectories).</p>
         * 
         * <strong>example:</strong>
         * <p>TRAJECTORY</p>
         */
        @NameInMap("type")
        public String type;

        public static ListMemoryStoresResponseBodyItemsSource build(java.util.Map<String, ?> map) throws Exception {
            ListMemoryStoresResponseBodyItemsSource self = new ListMemoryStoresResponseBodyItemsSource();
            return TeaModel.build(map, self);
        }

        public ListMemoryStoresResponseBodyItemsSource setResource(ListMemoryStoresResponseBodyItemsSourceResource resource) {
            this.resource = resource;
            return this;
        }
        public ListMemoryStoresResponseBodyItemsSourceResource getResource() {
            return this.resource;
        }

        public ListMemoryStoresResponseBodyItemsSource setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListMemoryStoresResponseBodyItems extends TeaModel {
        /**
         * <p>The creation time. The time is in RFC 3339 format. The Z at the end of the example indicates the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-23T10:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The description of the MemoryStore.</p>
         * 
         * <strong>example:</strong>
         * <p>Used to store long-term user preferences</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The encryption mode and verified coverage of the current memory store.</p>
         */
        @NameInMap("encryption")
        public ListMemoryStoresResponseBodyItemsEncryption encryption;

        /**
         * <p>The custom extraction instructions.</p>
         * 
         * <strong>example:</strong>
         * <p>Extract only long-term preferences explicitly expressed by the user</p>
         */
        @NameInMap("extractInstructions")
        public String extractInstructions;

        /**
         * <p>The progress of historical backfill and incremental consumption when an SLS source is bound.</p>
         */
        @NameInMap("importProgress")
        public ListMemoryStoresResponseBodyItemsImportProgress importProgress;

        /**
         * <p>The MemoryStore ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ms-2f5f9c5a8d0e4c3b</p>
         */
        @NameInMap("memoryStoreId")
        public String memoryStoreId;

        /**
         * <p>The name of the MemoryStore. It cannot be modified after creation.</p>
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
        public ListMemoryStoresResponseBodyItemsSource source;

        /**
         * <p>The lifecycle status of the MemoryStore.</p>
         * 
         * <strong>example:</strong>
         * <p>Ready</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The last updated time. The time is in RFC 3339 format. The Z at the end of the example indicates the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-23T10:05:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        /**
         * <p>The AgentCore workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-2f5f9c5a8d0e4c3b</p>
         */
        @NameInMap("workspaceId")
        public String workspaceId;

        public static ListMemoryStoresResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListMemoryStoresResponseBodyItems self = new ListMemoryStoresResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListMemoryStoresResponseBodyItems setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListMemoryStoresResponseBodyItems setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListMemoryStoresResponseBodyItems setEncryption(ListMemoryStoresResponseBodyItemsEncryption encryption) {
            this.encryption = encryption;
            return this;
        }
        public ListMemoryStoresResponseBodyItemsEncryption getEncryption() {
            return this.encryption;
        }

        public ListMemoryStoresResponseBodyItems setExtractInstructions(String extractInstructions) {
            this.extractInstructions = extractInstructions;
            return this;
        }
        public String getExtractInstructions() {
            return this.extractInstructions;
        }

        public ListMemoryStoresResponseBodyItems setImportProgress(ListMemoryStoresResponseBodyItemsImportProgress importProgress) {
            this.importProgress = importProgress;
            return this;
        }
        public ListMemoryStoresResponseBodyItemsImportProgress getImportProgress() {
            return this.importProgress;
        }

        public ListMemoryStoresResponseBodyItems setMemoryStoreId(String memoryStoreId) {
            this.memoryStoreId = memoryStoreId;
            return this;
        }
        public String getMemoryStoreId() {
            return this.memoryStoreId;
        }

        public ListMemoryStoresResponseBodyItems setMemoryStoreName(String memoryStoreName) {
            this.memoryStoreName = memoryStoreName;
            return this;
        }
        public String getMemoryStoreName() {
            return this.memoryStoreName;
        }

        public ListMemoryStoresResponseBodyItems setSource(ListMemoryStoresResponseBodyItemsSource source) {
            this.source = source;
            return this;
        }
        public ListMemoryStoresResponseBodyItemsSource getSource() {
            return this.source;
        }

        public ListMemoryStoresResponseBodyItems setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListMemoryStoresResponseBodyItems setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public ListMemoryStoresResponseBodyItems setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
