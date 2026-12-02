// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateChunksResponseBody extends TeaModel {
    @NameInMap("code")
    public String code;

    /**
     * <p>同步返回 COMPLETED 表示本次写入结束，不改变资产原有处理状态；逐项返回 SUCCEEDED 或 FAILED，允许部分成功，不保证整批原子性或并发发布的新结果继承本次修改。无需轮询。</p>
     */
    @NameInMap("data")
    public UpdateChunksResponseBodyData data;

    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    @NameInMap("message")
    public String message;

    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>true 表示请求已处理，不表示每一项都成功；检查 results 和 failedCount。令牌过期或资源状态等整次拒绝时为 false。</p>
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
         * <p>本次修改的目标序号。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("chunkSeq")
        public Integer chunkSeq;

        /**
         * <p>失败时的脱敏原因；不包含内部任务、执行或物理存储标识。</p>
         * 
         * <strong>example:</strong>
         * <p>目标 Chunk 不存在。</p>
         */
        @NameInMap("failureReason")
        public String failureReason;

        /**
         * <p>ACCEPTED 表示内容编辑已受理但未完成；SUCCEEDED 表示纯启停已写入请求开始确定的目标或内容编辑已发布；不承诺并发发布的新结果继承启停。FAILED 表示该项未完成。</p>
         * 
         * <strong>example:</strong>
         * <p>ACCEPTED</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>仅终态返回：SUCCEEDED 为 true，FAILED 为 false；ACCEPTED 时不返回，不能将已受理当成写入成功。与表示请求受理或查询成功的接口顶层 success 独立。</p>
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
         * <p>仅异步内容编辑返回原 UpdateChunk 的 clientToken，用于幂等重试；GetAsset 不接收或返回 clientToken。纯启停不创建异步回执。同一资产内不同参数复用同 token 返回 IdempotencyConflict。</p>
         * 
         * <strong>example:</strong>
         * <p>chunk-update-001</p>
         */
        @NameInMap("clientToken")
        public String clientToken;

        /**
         * <p>预留的幂等结果保留截止时间，当前未输出；不作为文档状态查询或自动重试的依据。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-03T02:05:00Z</p>
         */
        @NameInMap("expiresAt")
        public String expiresAt;

        /**
         * <p>本次 FAILED 项数量；异步内容编辑仍为 ACCEPTED 时，不能将 0 视为修改成功。</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("failedCount")
        public Integer failedCount;

        /**
         * <p>本次 UpdateChunk 或 UpdateChunks 的逐项结果。纯启停同步返回 SUCCEEDED/FAILED，批量允许部分成功；内容编辑先返回 ACCEPTED，幂等重放可返回已记录的处理结果。当前文档是否完成通过 GetAsset 的 status 判断。逐项结果与顶层 success 独立。</p>
         */
        @NameInMap("results")
        public java.util.List<UpdateChunksResponseBodyDataChunkUpdateResults> results;

        /**
         * <p>本次提交的 Chunk 数量；UpdateChunk 为 1，UpdateChunks 为 1 至 100。</p>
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
         * <p>稳定的产品错误码；不返回内部任务标识、堆栈或存储地址。</p>
         * 
         * <strong>example:</strong>
         * <p>ProcessingFailed</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>可向用户展示的脱敏错误摘要。</p>
         * 
         * <strong>example:</strong>
         * <p>文件解析失败。</p>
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
         * <p>处理目标资产。</p>
         * 
         * <strong>example:</strong>
         * <p>asset-001</p>
         */
        @NameInMap("assetId")
        public String assetId;

        /**
         * <p>UpdateChunk 或 UpdateChunks 返回的逐项结果。同步启停直接返回最终结果；异步内容编辑返回受理结果，幂等重放返回已记录的请求结果。文档当前状态通过 GetAsset 查询，GetAsset 不返回此字段。逐项结果不由接口顶层 success 表示。</p>
         */
        @NameInMap("chunkUpdate")
        public UpdateChunksResponseBodyDataChunkUpdate chunkUpdate;

        /**
         * <p>目标知识库。</p>
         * 
         * <strong>example:</strong>
         * <p>kb-001</p>
         */
        @NameInMap("knowledgeBaseId")
        public String knowledgeBaseId;

        /**
         * <p>当前处理的脱敏错误摘要。</p>
         */
        @NameInMap("lastError")
        public UpdateChunksResponseBodyDataLastError lastError;

        /**
         * <p>考虑禁用和墓碑后的已发布结果可用性。</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("publishedResultAvailable")
        public Boolean publishedResultAvailable;

        /**
         * <p>UpdateChunk 或 UpdateChunks 的受理或执行结果；同步 Chunk 启停响应的 COMPLETED 仅表示本次写入结束，不改变资产原处理状态。异步内容编辑的受理和幂等重放结果不代表文档当前状态，文档状态通过 GetAsset 查询。</p>
         * 
         * <strong>example:</strong>
         * <p>PENDING</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>ISO 8601 UTC 时间。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-27T02:05:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        /**
         * <p>目标工作空间。</p>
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
