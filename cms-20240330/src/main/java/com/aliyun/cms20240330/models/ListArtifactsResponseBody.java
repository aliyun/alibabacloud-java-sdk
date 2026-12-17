// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListArtifactsResponseBody extends TeaModel {
    /**
     * <p>The list of artifacts returned by this query.</p>
     */
    @NameInMap("artifacts")
    public java.util.List<ListArtifactsResponseBodyArtifacts> artifacts;

    /**
     * <p>The maximum number of results used in this paging query.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The token used to query the next page.</p>
     * 
     * <strong>example:</strong>
     * <p>agents/1234567890123456/de-report-demo/home/starops/missions/mission-report-demo/artifacts/summary.md</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>0A1B2C3D-4E5F-6789-ABCD-1234567890AB</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListArtifactsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListArtifactsResponseBody self = new ListArtifactsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListArtifactsResponseBody setArtifacts(java.util.List<ListArtifactsResponseBodyArtifacts> artifacts) {
        this.artifacts = artifacts;
        return this;
    }
    public java.util.List<ListArtifactsResponseBodyArtifacts> getArtifacts() {
        return this.artifacts;
    }

    public ListArtifactsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListArtifactsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListArtifactsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListArtifactsResponseBodyArtifacts extends TeaModel {
        /**
         * <p>Indicates whether the artifact entry is a directory.</p>
         */
        @NameInMap("isDirectory")
        public Boolean isDirectory;

        /**
         * <p>The last modification time of the current artifact entry.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-04-30T16:03:54Z</p>
         */
        @NameInMap("lastModified")
        public String lastModified;

        /**
         * <p>The path of the current artifact entry.</p>
         * 
         * <strong>example:</strong>
         * <p>missions/mission-report-demo/artifacts/summary.md</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>The size of the current artifact entry.</p>
         * 
         * <strong>example:</strong>
         * <p>21950</p>
         */
        @NameInMap("size")
        public Long size;

        public static ListArtifactsResponseBodyArtifacts build(java.util.Map<String, ?> map) throws Exception {
            ListArtifactsResponseBodyArtifacts self = new ListArtifactsResponseBodyArtifacts();
            return TeaModel.build(map, self);
        }

        public ListArtifactsResponseBodyArtifacts setIsDirectory(Boolean isDirectory) {
            this.isDirectory = isDirectory;
            return this;
        }
        public Boolean getIsDirectory() {
            return this.isDirectory;
        }

        public ListArtifactsResponseBodyArtifacts setLastModified(String lastModified) {
            this.lastModified = lastModified;
            return this;
        }
        public String getLastModified() {
            return this.lastModified;
        }

        public ListArtifactsResponseBodyArtifacts setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public ListArtifactsResponseBodyArtifacts setSize(Long size) {
            this.size = size;
            return this;
        }
        public Long getSize() {
            return this.size;
        }

    }

}
