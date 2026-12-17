// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class ListOptimizationProjectsResponseBody extends TeaModel {
    /**
     * <p>The maximum number of items per page for the current query.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>An empty string indicates that the last page has been reached.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJ2IjoxLCJsayI6ImRpbmd0YWxrLXFhIn0.9-SlYAIYfBTWhYruMsV3m1UPW0JDDb1GDtwT5aTT0Wg</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The list of optimization projects.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;projectName&quot;:&quot;dingtalk-qa&quot;,&quot;status&quot;:&quot;Active&quot;}]</p>
     */
    @NameInMap("projects")
    public java.util.List<OptimizationProjectSummary> projects;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>9ACFB10A-1B2C-3D4E-5F6A-7B8C9D0E1F2A</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of optimization projects in the Active state within the space.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("totalCount")
    public Integer totalCount;

    public static ListOptimizationProjectsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListOptimizationProjectsResponseBody self = new ListOptimizationProjectsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListOptimizationProjectsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListOptimizationProjectsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListOptimizationProjectsResponseBody setProjects(java.util.List<OptimizationProjectSummary> projects) {
        this.projects = projects;
        return this;
    }
    public java.util.List<OptimizationProjectSummary> getProjects() {
        return this.projects;
    }

    public ListOptimizationProjectsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListOptimizationProjectsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

}
