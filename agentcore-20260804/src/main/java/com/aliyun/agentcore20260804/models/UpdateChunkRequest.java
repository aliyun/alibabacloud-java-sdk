// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateChunkRequest extends TeaModel {
    /**
     * <p>You must provide the chunkToken and at least one of the content or enabled parameters.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public UpdateChunkRequestBody body;

    /**
     * <p>Required when modifying the content. Used for idempotent retries of asynchronous editing. Not used as a query parameter for GetAsset. If the same token is used with different parameters, IdempotencyConflict is returned. Can be omitted when only modifying the enabled status, and no asynchronous receipt is created.</p>
     * 
     * <strong>example:</strong>
     * <p>chunk-update-001</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    public static UpdateChunkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateChunkRequest self = new UpdateChunkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateChunkRequest setBody(UpdateChunkRequestBody body) {
        this.body = body;
        return this;
    }
    public UpdateChunkRequestBody getBody() {
        return this.body;
    }

    public UpdateChunkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public static class UpdateChunkRequestBody extends TeaModel {
        /**
         * <p>Pass back the chunkToken returned by GetChunk, ListChunks, or SearchKnowledgeBase as is. Do not parse or generate it yourself. If the token has expired at the beginning of the request, Chunk.VersionConflict is returned.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ct-0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("chunkToken")
        public String chunkToken;

        /**
         * <p>Replaces the chunk content. The maximum length is 32,768 characters. Affected vectors are regenerated before the new generation is published. If omitted, the original content is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>Welcome to the product</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <p>Specifies whether to enable the chunk. A value of true indicates that the chunk is enabled, and a value of false indicates that the chunk is disabled. A pure enable or disable operation only modifies the published result determined at the beginning of the request, and does not follow new results during the process. Indexes are synchronized asynchronously, and retrieval may experience brief delays. If omitted, the original enabled status is retained.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static UpdateChunkRequestBody build(java.util.Map<String, ?> map) throws Exception {
            UpdateChunkRequestBody self = new UpdateChunkRequestBody();
            return TeaModel.build(map, self);
        }

        public UpdateChunkRequestBody setChunkToken(String chunkToken) {
            this.chunkToken = chunkToken;
            return this;
        }
        public String getChunkToken() {
            return this.chunkToken;
        }

        public UpdateChunkRequestBody setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public UpdateChunkRequestBody setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

}
