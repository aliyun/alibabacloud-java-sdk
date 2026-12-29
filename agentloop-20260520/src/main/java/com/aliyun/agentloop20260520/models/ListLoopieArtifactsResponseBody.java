// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class ListLoopieArtifactsResponseBody extends TeaModel {
    /**
     * <p>The list of files and subdirectories in the current directory.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;path&quot;:&quot;threads/thread-abc123/report.md&quot;,&quot;size&quot;:2048,&quot;lastModified&quot;:&quot;2026-12-01T08:05:00Z&quot;,&quot;isDirectory&quot;:false}]</p>
     */
    @NameInMap("artifacts")
    public java.util.List<ListLoopieArtifactsResponseBodyArtifacts> artifacts;

    /**
     * <p>The maximum number of files and directories to return per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token for the next page. If this parameter is not returned or is empty, it indicates that the last page is reached.</p>
     * 
     * <strong>example:</strong>
     * <p>token-example-002</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The unique identifier of the request, which is used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>7B6B5D4C-3F28-4AE2-9BCF-98B4A7A3C211</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListLoopieArtifactsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListLoopieArtifactsResponseBody self = new ListLoopieArtifactsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListLoopieArtifactsResponseBody setArtifacts(java.util.List<ListLoopieArtifactsResponseBodyArtifacts> artifacts) {
        this.artifacts = artifacts;
        return this;
    }
    public java.util.List<ListLoopieArtifactsResponseBodyArtifacts> getArtifacts() {
        return this.artifacts;
    }

    public ListLoopieArtifactsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListLoopieArtifactsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListLoopieArtifactsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListLoopieArtifactsResponseBodyArtifacts extends TeaModel {
        /**
         * <p>Indicates whether the item is a directory. A value of true indicates a directory, and a value of false indicates a file.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("isDirectory")
        public Boolean isDirectory;

        /**
         * <p>The last modified time of the file. An empty string may be returned for a directory.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T08:05:00Z</p>
         */
        @NameInMap("lastModified")
        public String lastModified;

        /**
         * <p>The relative path of the file or directory. When downloading a file, pass the file path as the artifactPath parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>threads/thread-abc123/report.md</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>The size of the file, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>2048</p>
         */
        @NameInMap("size")
        public Long size;

        public static ListLoopieArtifactsResponseBodyArtifacts build(java.util.Map<String, ?> map) throws Exception {
            ListLoopieArtifactsResponseBodyArtifacts self = new ListLoopieArtifactsResponseBodyArtifacts();
            return TeaModel.build(map, self);
        }

        public ListLoopieArtifactsResponseBodyArtifacts setIsDirectory(Boolean isDirectory) {
            this.isDirectory = isDirectory;
            return this;
        }
        public Boolean getIsDirectory() {
            return this.isDirectory;
        }

        public ListLoopieArtifactsResponseBodyArtifacts setLastModified(String lastModified) {
            this.lastModified = lastModified;
            return this;
        }
        public String getLastModified() {
            return this.lastModified;
        }

        public ListLoopieArtifactsResponseBodyArtifacts setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public ListLoopieArtifactsResponseBodyArtifacts setSize(Long size) {
            this.size = size;
            return this;
        }
        public Long getSize() {
            return this.size;
        }

    }

}
