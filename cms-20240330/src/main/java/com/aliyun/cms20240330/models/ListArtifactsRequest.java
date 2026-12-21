// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListArtifactsRequest extends TeaModel {
    /**
     * <p>The path for which to list artifacts.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>missions/mission-report-demo/artifacts</p>
     */
    @NameInMap("artifactPath")
    public String artifactPath;

    /**
     * <p>The maximum number of artifact entries to return per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The token used to query the next page. Use the <code>nextToken</code> value from the previous response.</p>
     * 
     * <strong>example:</strong>
     * <p>agents/1234567890123456/de-report-demo/home/starops/missions/mission-report-demo/artifacts/summary.md</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListArtifactsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListArtifactsRequest self = new ListArtifactsRequest();
        return TeaModel.build(map, self);
    }

    public ListArtifactsRequest setArtifactPath(String artifactPath) {
        this.artifactPath = artifactPath;
        return this;
    }
    public String getArtifactPath() {
        return this.artifactPath;
    }

    public ListArtifactsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListArtifactsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}
