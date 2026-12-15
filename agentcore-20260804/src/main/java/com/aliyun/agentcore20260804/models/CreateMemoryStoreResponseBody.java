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
     * <p>The memory store details.</p>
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
         * <p>The version of the verified coverage list.</p>
         * 
         * <strong>example:</strong>
         * <p>memory-common-pool-memories-ots-v1</p>
         */
        @NameInMap("coverageVersion")
        public String coverageVersion;

        /**
         * <p>The authorization and availability status of the customer key. For the real-time status, refer to the details.</p>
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
         * <p>The encryption mode. NONE indicates that resource-level KMS encryption is not enabled. PLATFORM_MANAGED indicates platform-managed encryption. CUSTOMER_MANAGED indicates customer-managed encryption.</p>
         * 
         * <strong>example:</strong>
         * <p>NONE</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>This field is omitted in NONE mode. OTS_BASE_TABLES indicates that independent base tables have passed verification. UNVERIFIED indicates that the coverage is pending verification.</p>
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

    public static class CreateMemoryStoreResponseBodyData extends TeaModel {
        /**
         * <p>The creation time. The time is in RFC 3339 format. The Z at the end of the example indicates the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-23T10:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The description of the memory store.</p>
         * 
         * <strong>example:</strong>
         * <p>Saves long-term user preferences</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The encryption mode and verified coverage of the current memory store.</p>
         */
        @NameInMap("encryption")
        public CreateMemoryStoreResponseBodyDataEncryption encryption;

        /**
         * <p>The number of events. You can call GetMemoryStore to query this value.</p>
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
         * <p>The number of valid memories. You can call GetMemoryStore to query this value.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("memoryCount")
        public Long memoryCount;

        /**
         * <p>The ID of the memory store.</p>
         * 
         * <strong>example:</strong>
         * <p>ms-2f5f9c5a8d0e4c3b</p>
         */
        @NameInMap("memoryStoreId")
        public String memoryStoreId;

        /**
         * <p>The name of the memory store. The name cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>customer-memory</p>
         */
        @NameInMap("memoryStoreName")
        public String memoryStoreName;

        /**
         * <p>The lifecycle status of the memory store.</p>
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
