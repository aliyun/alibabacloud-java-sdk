// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetAgentSessionArtifactMetaResponseBody extends TeaModel {
    /**
     * <p>The JSON-RPC response result.</p>
     */
    @NameInMap("JsonRpcResponse")
    public GetAgentSessionArtifactMetaResponseBodyJsonRpcResponse jsonRpcResponse;

    /**
     * <p>The <code>trace_id</code> of the request. You can use it to correlate with logs.</p>
     * 
     * <strong>example:</strong>
     * <p>CE70C54F-A3BD-5C19-88EF-2A7D3451C449</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetAgentSessionArtifactMetaResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAgentSessionArtifactMetaResponseBody self = new GetAgentSessionArtifactMetaResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAgentSessionArtifactMetaResponseBody setJsonRpcResponse(GetAgentSessionArtifactMetaResponseBodyJsonRpcResponse jsonRpcResponse) {
        this.jsonRpcResponse = jsonRpcResponse;
        return this;
    }
    public GetAgentSessionArtifactMetaResponseBodyJsonRpcResponse getJsonRpcResponse() {
        return this.jsonRpcResponse;
    }

    public GetAgentSessionArtifactMetaResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAgentSessionArtifactMetaResponseBodyJsonRpcResponseResult extends TeaModel {
        /**
         * <p>The artifact content.</p>
         * 
         * <strong>example:</strong>
         * <p>This is md content</p>
         */
        @NameInMap("ArtifactContent")
        public String artifactContent;

        /**
         * <p>The artifact ID, which is consistent with the artifact ID returned by ListAgentSessionArtifacts.</p>
         * 
         * <strong>example:</strong>
         * <p>artifact-example-id</p>
         */
        @NameInMap("ArtifactId")
        public String artifactId;

        /**
         * <p>The artifact name.</p>
         * 
         * <strong>example:</strong>
         * <p>mock_report.md</p>
         */
        @NameInMap("ArtifactName")
        public String artifactName;

        /**
         * <p>The artifact path.</p>
         * 
         * <strong>example:</strong>
         * <p>mock/mock_report.md</p>
         */
        @NameInMap("ArtifactPath")
        public String artifactPath;

        /**
         * <p>The artifact type, which is usually the file name extension.</p>
         * 
         * <strong>example:</strong>
         * <p>csv</p>
         */
        @NameInMap("ArtifactType")
        public String artifactType;

        /**
         * <p>The temporary HTTPS download URL issued only when IncludeDownloadUrl is set to true. The URL is valid for 10 minutes. Request a new URL after it expires. Use the URL as is. Do not log or forward it.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com/example.csv?signature=example">https://example-bucket.oss-cn-hangzhou.aliyuncs.com/example.csv?signature=example</a></p>
         */
        @NameInMap("DownloadUrl")
        public String downloadUrl;

        /**
         * <p>The expiration time of the download URL in ISO 8601 format in UTC. This parameter is provided only when a download URL is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-22T02:30:00Z</p>
         */
        @NameInMap("DownloadUrlExpireTime")
        public String downloadUrlExpireTime;

        /**
         * <p>The size of the original file, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>71</p>
         */
        @NameInMap("FileSize")
        public Long fileSize;

        public static GetAgentSessionArtifactMetaResponseBodyJsonRpcResponseResult build(java.util.Map<String, ?> map) throws Exception {
            GetAgentSessionArtifactMetaResponseBodyJsonRpcResponseResult self = new GetAgentSessionArtifactMetaResponseBodyJsonRpcResponseResult();
            return TeaModel.build(map, self);
        }

        public GetAgentSessionArtifactMetaResponseBodyJsonRpcResponseResult setArtifactContent(String artifactContent) {
            this.artifactContent = artifactContent;
            return this;
        }
        public String getArtifactContent() {
            return this.artifactContent;
        }

        public GetAgentSessionArtifactMetaResponseBodyJsonRpcResponseResult setArtifactId(String artifactId) {
            this.artifactId = artifactId;
            return this;
        }
        public String getArtifactId() {
            return this.artifactId;
        }

        public GetAgentSessionArtifactMetaResponseBodyJsonRpcResponseResult setArtifactName(String artifactName) {
            this.artifactName = artifactName;
            return this;
        }
        public String getArtifactName() {
            return this.artifactName;
        }

        public GetAgentSessionArtifactMetaResponseBodyJsonRpcResponseResult setArtifactPath(String artifactPath) {
            this.artifactPath = artifactPath;
            return this;
        }
        public String getArtifactPath() {
            return this.artifactPath;
        }

        public GetAgentSessionArtifactMetaResponseBodyJsonRpcResponseResult setArtifactType(String artifactType) {
            this.artifactType = artifactType;
            return this;
        }
        public String getArtifactType() {
            return this.artifactType;
        }

        public GetAgentSessionArtifactMetaResponseBodyJsonRpcResponseResult setDownloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
            return this;
        }
        public String getDownloadUrl() {
            return this.downloadUrl;
        }

        public GetAgentSessionArtifactMetaResponseBodyJsonRpcResponseResult setDownloadUrlExpireTime(String downloadUrlExpireTime) {
            this.downloadUrlExpireTime = downloadUrlExpireTime;
            return this;
        }
        public String getDownloadUrlExpireTime() {
            return this.downloadUrlExpireTime;
        }

        public GetAgentSessionArtifactMetaResponseBodyJsonRpcResponseResult setFileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }
        public Long getFileSize() {
            return this.fileSize;
        }

    }

    public static class GetAgentSessionArtifactMetaResponseBodyJsonRpcResponse extends TeaModel {
        /**
         * <p>The ID provided by the requester. This value is returned as-is.</p>
         * 
         * <strong>example:</strong>
         * <p>300010555</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The JSON-RPC version. Fixed at 2.0.</p>
         * 
         * <strong>example:</strong>
         * <p>2.0</p>
         */
        @NameInMap("Jsonrpc")
        public String jsonrpc;

        /**
         * <p>The metadata of the model artifact.</p>
         */
        @NameInMap("Result")
        public GetAgentSessionArtifactMetaResponseBodyJsonRpcResponseResult result;

        public static GetAgentSessionArtifactMetaResponseBodyJsonRpcResponse build(java.util.Map<String, ?> map) throws Exception {
            GetAgentSessionArtifactMetaResponseBodyJsonRpcResponse self = new GetAgentSessionArtifactMetaResponseBodyJsonRpcResponse();
            return TeaModel.build(map, self);
        }

        public GetAgentSessionArtifactMetaResponseBodyJsonRpcResponse setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetAgentSessionArtifactMetaResponseBodyJsonRpcResponse setJsonrpc(String jsonrpc) {
            this.jsonrpc = jsonrpc;
            return this;
        }
        public String getJsonrpc() {
            return this.jsonrpc;
        }

        public GetAgentSessionArtifactMetaResponseBodyJsonRpcResponse setResult(GetAgentSessionArtifactMetaResponseBodyJsonRpcResponseResult result) {
            this.result = result;
            return this;
        }
        public GetAgentSessionArtifactMetaResponseBodyJsonRpcResponseResult getResult() {
            return this.result;
        }

    }

}
