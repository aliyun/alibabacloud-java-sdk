// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateChunksRequest extends TeaModel {
    /**
     * <p>同一资产内最多 100 条。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public UpdateChunksRequestBody body;

    public static UpdateChunksRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateChunksRequest self = new UpdateChunksRequest();
        return TeaModel.build(map, self);
    }

    public UpdateChunksRequest setBody(UpdateChunksRequestBody body) {
        this.body = body;
        return this;
    }
    public UpdateChunksRequestBody getBody() {
        return this.body;
    }

    public static class UpdateChunksRequestBodyChunks extends TeaModel {
        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("chunkSeq")
        public Integer chunkSeq;

        /**
         * <p>原样回传查询返回的 chunkToken，请求开始已过期返回 Chunk.VersionConflict。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ct-0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("chunkToken")
        public String chunkToken;

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static UpdateChunksRequestBodyChunks build(java.util.Map<String, ?> map) throws Exception {
            UpdateChunksRequestBodyChunks self = new UpdateChunksRequestBodyChunks();
            return TeaModel.build(map, self);
        }

        public UpdateChunksRequestBodyChunks setChunkSeq(Integer chunkSeq) {
            this.chunkSeq = chunkSeq;
            return this;
        }
        public Integer getChunkSeq() {
            return this.chunkSeq;
        }

        public UpdateChunksRequestBodyChunks setChunkToken(String chunkToken) {
            this.chunkToken = chunkToken;
            return this;
        }
        public String getChunkToken() {
            return this.chunkToken;
        }

        public UpdateChunksRequestBodyChunks setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class UpdateChunksRequestBody extends TeaModel {
        /**
         * <p>1 至 100 项，chunkSeq 不得重复。按请求开始读取的已发布结果校验所有令牌并固定写入目标。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("chunks")
        public java.util.List<UpdateChunksRequestBodyChunks> chunks;

        public static UpdateChunksRequestBody build(java.util.Map<String, ?> map) throws Exception {
            UpdateChunksRequestBody self = new UpdateChunksRequestBody();
            return TeaModel.build(map, self);
        }

        public UpdateChunksRequestBody setChunks(java.util.List<UpdateChunksRequestBodyChunks> chunks) {
            this.chunks = chunks;
            return this;
        }
        public java.util.List<UpdateChunksRequestBodyChunks> getChunks() {
            return this.chunks;
        }

    }

}
