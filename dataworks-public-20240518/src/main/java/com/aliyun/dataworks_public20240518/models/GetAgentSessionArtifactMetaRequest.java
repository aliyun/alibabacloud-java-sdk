// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetAgentSessionArtifactMetaRequest extends TeaModel {
    /**
     * <p>The ID provided by the requester. This value is returned as-is.</p>
     * 
     * <strong>example:</strong>
     * <p>900335678024</p>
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
     * <p>The business parameters.</p>
     */
    @NameInMap("Params")
    public GetAgentSessionArtifactMetaRequestParams params;

    public static GetAgentSessionArtifactMetaRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAgentSessionArtifactMetaRequest self = new GetAgentSessionArtifactMetaRequest();
        return TeaModel.build(map, self);
    }

    public GetAgentSessionArtifactMetaRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public GetAgentSessionArtifactMetaRequest setJsonrpc(String jsonrpc) {
        this.jsonrpc = jsonrpc;
        return this;
    }
    public String getJsonrpc() {
        return this.jsonrpc;
    }

    public GetAgentSessionArtifactMetaRequest setParams(GetAgentSessionArtifactMetaRequestParams params) {
        this.params = params;
        return this;
    }
    public GetAgentSessionArtifactMetaRequestParams getParams() {
        return this.params;
    }

    public static class GetAgentSessionArtifactMetaRequestParams extends TeaModel {
        /**
         * <p>The artifact path. This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>mock/mock_report.md</p>
         */
        @NameInMap("ArtifactPath")
        public String artifactPath;

        /**
         * <p>Specifies whether to include the content. Default value: true. If both optional parameters are omitted, the original content reading method is retained. Set this parameter to false and omit IncludeDownloadUrl when only metadata is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IncludeContent")
        public Boolean includeContent;

        /**
         * <p>Specifies whether to issue a temporary download URL for the current file. Default value: false. Set this parameter to true and set IncludeContent to false when downloading binary files.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IncludeDownloadUrl")
        public Boolean includeDownloadUrl;

        /**
         * <p>The session ID. This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sess_0f12abc34</p>
         */
        @NameInMap("SessionId")
        public String sessionId;

        public static GetAgentSessionArtifactMetaRequestParams build(java.util.Map<String, ?> map) throws Exception {
            GetAgentSessionArtifactMetaRequestParams self = new GetAgentSessionArtifactMetaRequestParams();
            return TeaModel.build(map, self);
        }

        public GetAgentSessionArtifactMetaRequestParams setArtifactPath(String artifactPath) {
            this.artifactPath = artifactPath;
            return this;
        }
        public String getArtifactPath() {
            return this.artifactPath;
        }

        public GetAgentSessionArtifactMetaRequestParams setIncludeContent(Boolean includeContent) {
            this.includeContent = includeContent;
            return this;
        }
        public Boolean getIncludeContent() {
            return this.includeContent;
        }

        public GetAgentSessionArtifactMetaRequestParams setIncludeDownloadUrl(Boolean includeDownloadUrl) {
            this.includeDownloadUrl = includeDownloadUrl;
            return this;
        }
        public Boolean getIncludeDownloadUrl() {
            return this.includeDownloadUrl;
        }

        public GetAgentSessionArtifactMetaRequestParams setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

    }

}
