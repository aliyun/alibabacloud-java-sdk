// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateChunkResponseBody extends TeaModel {
    /**
     * <p>The stable result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>For pure enable or disable operations, COMPLETED and the final state of each item are returned synchronously, indicating that the current write operation is complete. This does not change the original processing status of the asset or guarantee that concurrently published new results inherit the modifications. Polling is not required. When the content parameter is included, poll the current status returned by GetAsset until it reaches COMPLETED or FAILED. For the cause of failure, see lastError. GetAsset does not accept clientToken or return chunkUpdate. ACCEPTED does not indicate completion.</p>
     */
    @NameInMap("data")
    public UpdateChunkResponseBodyData data;

    /**
     * <p>The actual HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The desensitized result description.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request tracking ID.</p>
     * 
     * <strong>example:</strong>
     * <p>01A00000-0000-0000-0000-000000000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successfully processed or accepted. Valid values:</p>
     * <ul>
     * <li>true: The request is successfully processed or accepted. For pure enable or disable operations, check the final result of each item. For content editing, wait for the asynchronous final state.</li>
     * <li>false: The entire request is rejected due to token expiration, authentication failure, or resource status issues.</li>
     * </ul>
     */
    @NameInMap("success")
    public Boolean success;

    public static UpdateChunkResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateChunkResponseBody self = new UpdateChunkResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateChunkResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateChunkResponseBody setData(UpdateChunkResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateChunkResponseBodyData getData() {
        return this.data;
    }

    public UpdateChunkResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public UpdateChunkResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateChunkResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateChunkResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class UpdateChunkResponseBodyDataChunkUpdateResults extends TeaModel {
        /**
         * <p>The target sequence number for this modification.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("chunkSeq")
        public Integer chunkSeq;

        /**
         * <p>The desensitized reason for the failure. It does not contain internal task, execution, or physical storage identifiers.</p>
         * 
         * <strong>example:</strong>
         * <p>The target chunk does not exist</p>
         */
        @NameInMap("failureReason")
        public String failureReason;

        /**
         * <p>The status of the item. Valid values:</p>
         * <ul>
         * <li>ACCEPTED: The content editing is accepted but not completed.</li>
         * <li>SUCCEEDED: The pure enable or disable operation has been written to the target determined at the beginning of the request, or the content editing has been published. It is not guaranteed that concurrently published new results inherit the enable or disable operations.</li>
         * <li>FAILED: The item is not completed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ACCEPTED</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>Indicates whether the item is successfully executed. This parameter is returned only in the final state. Valid values:</p>
         * <ul>
         * <li>true: The status is SUCCEEDED.</li>
         * <li>false: The status is FAILED.
         * This parameter is not returned when the status is ACCEPTED. An accepted status does not indicate a successful write operation. This parameter is independent of the top-level success parameter that indicates request acceptance or query success.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("success")
        public Boolean success;

        public static UpdateChunkResponseBodyDataChunkUpdateResults build(java.util.Map<String, ?> map) throws Exception {
            UpdateChunkResponseBodyDataChunkUpdateResults self = new UpdateChunkResponseBodyDataChunkUpdateResults();
            return TeaModel.build(map, self);
        }

        public UpdateChunkResponseBodyDataChunkUpdateResults setChunkSeq(Integer chunkSeq) {
            this.chunkSeq = chunkSeq;
            return this;
        }
        public Integer getChunkSeq() {
            return this.chunkSeq;
        }

        public UpdateChunkResponseBodyDataChunkUpdateResults setFailureReason(String failureReason) {
            this.failureReason = failureReason;
            return this;
        }
        public String getFailureReason() {
            return this.failureReason;
        }

        public UpdateChunkResponseBodyDataChunkUpdateResults setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public UpdateChunkResponseBodyDataChunkUpdateResults setSuccess(Boolean success) {
            this.success = success;
            return this;
        }
        public Boolean getSuccess() {
            return this.success;
        }

    }

    public static class UpdateChunkResponseBodyDataChunkUpdate extends TeaModel {
        /**
         * <p>The clientToken of the original UpdateChunk request. This parameter is returned only for asynchronous content editing and is used for idempotent retries. GetAsset does not accept or return clientToken. Pure enable or disable operations do not create asynchronous receipts. If the same token is reused with different parameters within the same asset, IdempotencyConflict is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>chunk-update-001</p>
         */
        @NameInMap("clientToken")
        public String clientToken;

        /**
         * <p>The reserved expiration time for retaining idempotent results. This parameter is not currently output and is not used as the basis for document status queries or automatic retries.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-03T02:05:00Z</p>
         */
        @NameInMap("expiresAt")
        public String expiresAt;

        /**
         * <p>The number of failed items in this request. When asynchronous content editing is still in the ACCEPTED state, a value of 0 does not indicate that the modification is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("failedCount")
        public Integer failedCount;

        /**
         * <p>The itemized results of the current UpdateChunk or UpdateChunks request. Synchronous enable or disable operations return SUCCEEDED or FAILED, and batch operations allow partial success. Content editing first returns ACCEPTED, and idempotent replays may return recorded processing results. You can determine whether the current document is completed by checking the status returned by GetAsset. The itemized results are independent of the top-level success parameter.</p>
         */
        @NameInMap("results")
        public java.util.List<UpdateChunkResponseBodyDataChunkUpdateResults> results;

        /**
         * <p>The number of chunks submitted in this request. The value is 1 for UpdateChunk and 1 to 100 for UpdateChunks.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("totalCount")
        public Integer totalCount;

        public static UpdateChunkResponseBodyDataChunkUpdate build(java.util.Map<String, ?> map) throws Exception {
            UpdateChunkResponseBodyDataChunkUpdate self = new UpdateChunkResponseBodyDataChunkUpdate();
            return TeaModel.build(map, self);
        }

        public UpdateChunkResponseBodyDataChunkUpdate setClientToken(String clientToken) {
            this.clientToken = clientToken;
            return this;
        }
        public String getClientToken() {
            return this.clientToken;
        }

        public UpdateChunkResponseBodyDataChunkUpdate setExpiresAt(String expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }
        public String getExpiresAt() {
            return this.expiresAt;
        }

        public UpdateChunkResponseBodyDataChunkUpdate setFailedCount(Integer failedCount) {
            this.failedCount = failedCount;
            return this;
        }
        public Integer getFailedCount() {
            return this.failedCount;
        }

        public UpdateChunkResponseBodyDataChunkUpdate setResults(java.util.List<UpdateChunkResponseBodyDataChunkUpdateResults> results) {
            this.results = results;
            return this;
        }
        public java.util.List<UpdateChunkResponseBodyDataChunkUpdateResults> getResults() {
            return this.results;
        }

        public UpdateChunkResponseBodyDataChunkUpdate setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

    public static class UpdateChunkResponseBodyDataLastError extends TeaModel {
        /**
         * <p>The stable product error code. It does not return internal task identifiers, stack traces, or storage addresses.</p>
         * 
         * <strong>example:</strong>
         * <p>ProcessingFailed</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>The desensitized error summary that can be displayed to users.</p>
         * 
         * <strong>example:</strong>
         * <p>File parsing failed</p>
         */
        @NameInMap("message")
        public String message;

        public static UpdateChunkResponseBodyDataLastError build(java.util.Map<String, ?> map) throws Exception {
            UpdateChunkResponseBodyDataLastError self = new UpdateChunkResponseBodyDataLastError();
            return TeaModel.build(map, self);
        }

        public UpdateChunkResponseBodyDataLastError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public UpdateChunkResponseBodyDataLastError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

    }

    public static class UpdateChunkResponseBodyData extends TeaModel {
        /**
         * <p>The target asset for processing.</p>
         * 
         * <strong>example:</strong>
         * <p>asset-001</p>
         */
        @NameInMap("assetId")
        public String assetId;

        /**
         * <p>The itemized results returned by UpdateChunk or UpdateChunks. Synchronous enable or disable operations directly return the final results. Asynchronous content editing returns the acceptance results, and idempotent replays return the recorded request results. You can query the current status of the document by calling GetAsset. GetAsset does not return this field. The itemized results are not represented by the top-level success parameter of the operation.</p>
         */
        @NameInMap("chunkUpdate")
        public UpdateChunkResponseBodyDataChunkUpdate chunkUpdate;

        /**
         * <p>The target knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-001</p>
         */
        @NameInMap("knowledgeBaseId")
        public String knowledgeBaseId;

        /**
         * <p>The desensitized summary of the current processing error.</p>
         */
        @NameInMap("lastError")
        public UpdateChunkResponseBodyDataLastError lastError;

        /**
         * <p>Indicates whether the published results are available after considering disabled items and tombstones.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("publishedResultAvailable")
        public Boolean publishedResultAvailable;

        /**
         * <p>The acceptance or execution result of UpdateChunk or UpdateChunks. The COMPLETED status in the synchronous response for enabling or disabling a chunk only indicates that the current write operation is complete and does not change the original processing status of the asset. The acceptance and idempotent replay results of asynchronous content editing do not represent the current status of the document. You can query the document status by calling GetAsset.</p>
         * 
         * <strong>example:</strong>
         * <p>PENDING</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The update time in ISO 8601 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-27T02:05:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        /**
         * <p>The target workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-001</p>
         */
        @NameInMap("workspaceId")
        public String workspaceId;

        public static UpdateChunkResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateChunkResponseBodyData self = new UpdateChunkResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateChunkResponseBodyData setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public UpdateChunkResponseBodyData setChunkUpdate(UpdateChunkResponseBodyDataChunkUpdate chunkUpdate) {
            this.chunkUpdate = chunkUpdate;
            return this;
        }
        public UpdateChunkResponseBodyDataChunkUpdate getChunkUpdate() {
            return this.chunkUpdate;
        }

        public UpdateChunkResponseBodyData setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public UpdateChunkResponseBodyData setLastError(UpdateChunkResponseBodyDataLastError lastError) {
            this.lastError = lastError;
            return this;
        }
        public UpdateChunkResponseBodyDataLastError getLastError() {
            return this.lastError;
        }

        public UpdateChunkResponseBodyData setPublishedResultAvailable(Boolean publishedResultAvailable) {
            this.publishedResultAvailable = publishedResultAvailable;
            return this;
        }
        public Boolean getPublishedResultAvailable() {
            return this.publishedResultAvailable;
        }

        public UpdateChunkResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public UpdateChunkResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public UpdateChunkResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
