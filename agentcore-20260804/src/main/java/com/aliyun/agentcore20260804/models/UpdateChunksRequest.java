// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateChunksRequest extends TeaModel {
    /**
     * <p>A maximum of 100 items within the same asset.</p>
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
         * <p>The logical sequence number of the chunk within the asset, starting from 1. This number must be returned together with the chunkToken of the item.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("chunkSeq")
        public Integer chunkSeq;

        /**
         * <p>The chunk token returned by the query. Pass this value back as is. If the token has expired at the start of the request, Chunk.VersionConflict is returned.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ct-0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("chunkToken")
        public String chunkToken;

        /**
         * <p>Specifies whether to enable the chunk. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.
         * Only the published results determined at the start of the request are modified. Indexes are synchronized asynchronously, and retrieval may experience brief delays.</li>
         * </ul>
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
         * <p>The list of chunks. 1 to 100 items are supported, and chunkSeq must be unique. All tokens are validated and write targets are fixed based on the published results read at the start of the request.</p>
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
