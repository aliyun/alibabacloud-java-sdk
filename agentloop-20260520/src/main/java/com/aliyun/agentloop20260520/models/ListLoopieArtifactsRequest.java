// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class ListLoopieArtifactsRequest extends TeaModel {
    /**
     * <p>The path of the folder to list. You can specify threads/{threadId}/ or upload/ and their subdirectories. The maximum length of the path is 1,024 bytes.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>threads/thread-abc123/</p>
     */
    @NameInMap("artifactPath")
    public String artifactPath;

    /**
     * <p>The maximum number of files and folders to return per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Omit this parameter for the first query. For subsequent queries in the same folder, pass the nextToken value from the previous response.</p>
     * 
     * <strong>example:</strong>
     * <p>token-example-001</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListLoopieArtifactsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListLoopieArtifactsRequest self = new ListLoopieArtifactsRequest();
        return TeaModel.build(map, self);
    }

    public ListLoopieArtifactsRequest setArtifactPath(String artifactPath) {
        this.artifactPath = artifactPath;
        return this;
    }
    public String getArtifactPath() {
        return this.artifactPath;
    }

    public ListLoopieArtifactsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListLoopieArtifactsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}
