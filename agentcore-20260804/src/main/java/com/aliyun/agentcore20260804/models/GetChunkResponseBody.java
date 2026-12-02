// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetChunkResponseBody extends TeaModel {
    /**
     * <p>The stable result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The details of the chunk with the specified sequence number in the currently published generation of the asset.</p>
     */
    @NameInMap("data")
    public GetChunkResponseBodyData data;

    /**
     * <p>The actual HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The description of the data masking result.</p>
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
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static GetChunkResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetChunkResponseBody self = new GetChunkResponseBody();
        return TeaModel.build(map, self);
    }

    public GetChunkResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetChunkResponseBody setData(GetChunkResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetChunkResponseBodyData getData() {
        return this.data;
    }

    public GetChunkResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetChunkResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetChunkResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetChunkResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetChunkResponseBodyData extends TeaModel {
        /**
         * <p>The asset to which the chunk belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>asset-001</p>
         */
        @NameInMap("assetId")
        public String assetId;

        /**
         * <p>The 1-based logical sequence number within the published asset. Re-chunking may change the sequence number. You must pass back the chunkToken of this item when editing.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("chunkSeq")
        public Integer chunkSeq;

        /**
         * <p>The number of UTF-16 code units in the chunk content, following the EB ChunkSize metric.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("chunkSize")
        public Integer chunkSize;

        /**
         * <p>The opaque token to be passed back as-is during updates. It is verified against the current published result at the beginning of the request. An error is reported if the token has expired. After a pure enable or disable operation starts, the token does not follow new results of concurrent publishing. Do not parse or generate the token manually.</p>
         * 
         * <strong>example:</strong>
         * <p>ct-0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("chunkToken")
        public String chunkToken;

        /**
         * <p>The content of the currently published chunk.</p>
         * 
         * <strong>example:</strong>
         * <p>Welcome to the product</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <p>The creation time in ISO 8601 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-27T02:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>Indicates whether the chunk is enabled. Disabled chunks do not participate in retrieval. Administrative permissions are still required for chunk O&amp;M queries.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The name of the original file corresponding to the published chunk.</p>
         * 
         * <strong>example:</strong>
         * <p>guide.pdf</p>
         */
        @NameInMap("fileName")
        public String fileName;

        /**
         * <p>The location in the original file, following the EB positioning format, such as p.3 for PDF, s.2 for PPT, or the worksheet name for spreadsheets. The previous location is not returned when manual editing invalidates the mapping.</p>
         * 
         * <strong>example:</strong>
         * <p>p.3</p>
         */
        @NameInMap("sourceLocation")
        public String sourceLocation;

        /**
         * <p>The hierarchical title path where the chunk is located. This parameter is not returned if the location cannot be determined.</p>
         * 
         * <strong>example:</strong>
         * <p>Product Guide &gt; Configuration</p>
         */
        @NameInMap("titlePath")
        public String titlePath;

        /**
         * <p>The creation time in ISO 8601 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-27T02:05:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static GetChunkResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetChunkResponseBodyData self = new GetChunkResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetChunkResponseBodyData setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public GetChunkResponseBodyData setChunkSeq(Integer chunkSeq) {
            this.chunkSeq = chunkSeq;
            return this;
        }
        public Integer getChunkSeq() {
            return this.chunkSeq;
        }

        public GetChunkResponseBodyData setChunkSize(Integer chunkSize) {
            this.chunkSize = chunkSize;
            return this;
        }
        public Integer getChunkSize() {
            return this.chunkSize;
        }

        public GetChunkResponseBodyData setChunkToken(String chunkToken) {
            this.chunkToken = chunkToken;
            return this;
        }
        public String getChunkToken() {
            return this.chunkToken;
        }

        public GetChunkResponseBodyData setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public GetChunkResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetChunkResponseBodyData setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetChunkResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public GetChunkResponseBodyData setSourceLocation(String sourceLocation) {
            this.sourceLocation = sourceLocation;
            return this;
        }
        public String getSourceLocation() {
            return this.sourceLocation;
        }

        public GetChunkResponseBodyData setTitlePath(String titlePath) {
            this.titlePath = titlePath;
            return this;
        }
        public String getTitlePath() {
            return this.titlePath;
        }

        public GetChunkResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

}
