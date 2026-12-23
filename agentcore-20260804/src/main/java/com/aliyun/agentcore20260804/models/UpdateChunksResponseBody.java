// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateChunksResponseBody extends TeaModel {
    /**
     * <p>The stable result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The asset processing status. A synchronous return of COMPLETED indicates that the current write operation is complete, which does not change the original processing status of the asset. SUCCEEDED or FAILED is returned for each item. Partial success is allowed. Atomicity of the entire batch or inheritance of the current modification by concurrently published new results is not guaranteed. Polling is not required.</p>
     */
    @NameInMap("data")
    public UpdateChunksResponseBodyData data;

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
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li>true: The request has been processed, but this does not mean that every item is successful. Check results and failedCount.</li>
     * <li>false: The entire request is rejected due to token expiration or resource status.</li>
     * </ul>
     */
    @NameInMap("success")
    public Boolean success;

    public static UpdateChunksResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateChunksResponseBody self = new UpdateChunksResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateChunksResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateChunksResponseBody setData(UpdateChunksResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateChunksResponseBodyData getData() {
        return this.data;
    }

    public UpdateChunksResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public UpdateChunksResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateChunksResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateChunksResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class UpdateChunksResponseBodyDataChunkUpdateResults extends TeaModel {
        /**
         * <p>The target sequence number for this update.</p>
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
         * <li>ACCEPTED: The content editing has been accepted but not completed.</li>
         * <li>SUCCEEDED: The pure enablement or disablement has been written to the target determined at the start of the request, or the content editing has been published. It is not guaranteed that concurrently published new results inherit the enablement or disablement.</li>
         * <li>FAILED: The item is not completed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SUCCEEDED</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>Indicates whether the item is executed successfully. This is returned only in the final state. Valid values:</p>
         * <ul>
         * <li>true: The status is SUCCEEDED.</li>
         * <li>false: The status is FAILED.
         * This field is not returned when the status is ACCEPTED. An accepted status cannot be regarded as a successful write. This field is independent of the top-level success that indicates request acceptance or query success.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("success")
        public Boolean success;

        public static UpdateChunksResponseBodyDataChunkUpdateResults build(java.util.Map<String, ?> map) throws Exception {
            UpdateChunksResponseBodyDataChunkUpdateResults self = new UpdateChunksResponseBodyDataChunkUpdateResults();
            return TeaModel.build(map, self);
        }

        public UpdateChunksResponseBodyDataChunkUpdateResults setChunkSeq(Integer chunkSeq) {
            this.chunkSeq = chunkSeq;
            return this;
        }
        public Integer getChunkSeq() {
            return this.chunkSeq;
        }

        public UpdateChunksResponseBodyDataChunkUpdateResults setFailureReason(String failureReason) {
            this.failureReason = failureReason;
            return this;
        }
        public String getFailureReason() {
            return this.failureReason;
        }

        public UpdateChunksResponseBodyDataChunkUpdateResults setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public UpdateChunksResponseBodyDataChunkUpdateResults setSuccess(Boolean success) {
            this.success = success;
            return this;
        }
        public Boolean getSuccess() {
            return this.success;
        }

    }

    public static class UpdateChunksResponseBodyDataChunkUpdate extends TeaModel {
        /**
         * <p>The client token of the original UpdateChunk. This is returned only for asynchronous content editing and is used for idempotent retries. GetAsset does not receive or return clientToken. Pure enablement or disablement does not create asynchronous receipts. If the same token is reused for different parameters within the same asset, IdempotencyConflict is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>chunk-update-001</p>
         */
        @NameInMap("clientToken")
        public String clientToken;

        /**
         * <p>The reserved expiration time for idempotent result retention. This field is not currently output and cannot be used as the basis for document status queries or automatic retries.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-03T02:05:00Z</p>
         */
        @NameInMap("expiresAt")
        public String expiresAt;

        /**
         * <p>The number of FAILED items in this request. When the asynchronous content editing is still ACCEPTED, 0 cannot be regarded as a successful modification.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("failedCount")
        public Integer failedCount;

        /**
         * <p>The item-by-item results of the current UpdateChunk or UpdateChunks. Pure enablement or disablement synchronously returns SUCCEEDED or FAILED, and partial success is allowed for batch operations. Content editing first returns ACCEPTED, and idempotent replay may return the recorded processing results. You can determine whether the current document is completed based on the status returned by GetAsset. The item-by-item results are independent of the top-level success.</p>
         */
        @NameInMap("results")
        public java.util.List<UpdateChunksResponseBodyDataChunkUpdateResults> results;

        /**
         * <p>The number of chunks submitted in this request. The value is 1 for UpdateChunk, and 1 to 100 for UpdateChunks.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("totalCount")
        public Integer totalCount;

        public static UpdateChunksResponseBodyDataChunkUpdate build(java.util.Map<String, ?> map) throws Exception {
            UpdateChunksResponseBodyDataChunkUpdate self = new UpdateChunksResponseBodyDataChunkUpdate();
            return TeaModel.build(map, self);
        }

        public UpdateChunksResponseBodyDataChunkUpdate setClientToken(String clientToken) {
            this.clientToken = clientToken;
            return this;
        }
        public String getClientToken() {
            return this.clientToken;
        }

        public UpdateChunksResponseBodyDataChunkUpdate setExpiresAt(String expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }
        public String getExpiresAt() {
            return this.expiresAt;
        }

        public UpdateChunksResponseBodyDataChunkUpdate setFailedCount(Integer failedCount) {
            this.failedCount = failedCount;
            return this;
        }
        public Integer getFailedCount() {
            return this.failedCount;
        }

        public UpdateChunksResponseBodyDataChunkUpdate setResults(java.util.List<UpdateChunksResponseBodyDataChunkUpdateResults> results) {
            this.results = results;
            return this;
        }
        public java.util.List<UpdateChunksResponseBodyDataChunkUpdateResults> getResults() {
            return this.results;
        }

        public UpdateChunksResponseBodyDataChunkUpdate setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

    public static class UpdateChunksResponseBodyDataLastError extends TeaModel {
        /**
         * <p>The stable product error code. It does not return internal task identifiers, stacks, or storage addresses.</p>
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

        public static UpdateChunksResponseBodyDataLastError build(java.util.Map<String, ?> map) throws Exception {
            UpdateChunksResponseBodyDataLastError self = new UpdateChunksResponseBodyDataLastError();
            return TeaModel.build(map, self);
        }

        public UpdateChunksResponseBodyDataLastError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public UpdateChunksResponseBodyDataLastError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

    }

    public static class UpdateChunksResponseBodyData extends TeaModel {
        /**
         * <p>The target asset for processing.</p>
         * 
         * <strong>example:</strong>
         * <p>asset-001</p>
         */
        @NameInMap("assetId")
        public String assetId;

        /**
         * <p>The item-by-item results returned by UpdateChunk or UpdateChunks. Synchronous enablement or disablement directly returns the final results. Asynchronous content editing returns the acceptance results, and idempotent replay returns the recorded request results. You can query the current status of the document by calling GetAsset. GetAsset does not return this field. The item-by-item results are not represented by the top-level success of the API operation.</p>
         */
        @NameInMap("chunkUpdate")
        public UpdateChunksResponseBodyDataChunkUpdate chunkUpdate;

        /**
         * <p>The target knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-001</p>
         */
        @NameInMap("knowledgeBaseId")
        public String knowledgeBaseId;

        /**
         * <p>The desensitized error summary of the current processing.</p>
         */
        @NameInMap("lastError")
        public UpdateChunksResponseBodyDataLastError lastError;

        /**
         * <p>Indicates whether the published result is available after considering disablement and tombstones.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("publishedResultAvailable")
        public Boolean publishedResultAvailable;

        /**
         * <p>The acceptance or execution result of UpdateChunk or UpdateChunks. The COMPLETED status in the synchronous chunk enablement or disablement response only indicates that the current write operation is complete, which does not change the original processing status of the asset. The acceptance and idempotent replay results of asynchronous content editing do not represent the current status of the document. You can query the document status by calling GetAsset.</p>
         * 
         * <strong>example:</strong>
         * <p>COMPLETED</p>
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

        public static UpdateChunksResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateChunksResponseBodyData self = new UpdateChunksResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateChunksResponseBodyData setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public UpdateChunksResponseBodyData setChunkUpdate(UpdateChunksResponseBodyDataChunkUpdate chunkUpdate) {
            this.chunkUpdate = chunkUpdate;
            return this;
        }
        public UpdateChunksResponseBodyDataChunkUpdate getChunkUpdate() {
            return this.chunkUpdate;
        }

        public UpdateChunksResponseBodyData setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public UpdateChunksResponseBodyData setLastError(UpdateChunksResponseBodyDataLastError lastError) {
            this.lastError = lastError;
            return this;
        }
        public UpdateChunksResponseBodyDataLastError getLastError() {
            return this.lastError;
        }

        public UpdateChunksResponseBodyData setPublishedResultAvailable(Boolean publishedResultAvailable) {
            this.publishedResultAvailable = publishedResultAvailable;
            return this;
        }
        public Boolean getPublishedResultAvailable() {
            return this.publishedResultAvailable;
        }

        public UpdateChunksResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public UpdateChunksResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public UpdateChunksResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
