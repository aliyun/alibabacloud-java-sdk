// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class ListOptimizationProjectsRequest extends TeaModel {
    /**
     * <p>Valid values: 1 to 100. Default value: 50.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token returned from the previous page. Use the same maxResults value for subsequent pages.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJ2IjoxLCJsayI6ImRpbmd0YWxrLXFhIn0.9-SlYAIYfBTWhYruMsV3m1UPW0JDDb1GDtwT5aTT0Wg</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListOptimizationProjectsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListOptimizationProjectsRequest self = new ListOptimizationProjectsRequest();
        return TeaModel.build(map, self);
    }

    public ListOptimizationProjectsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListOptimizationProjectsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}
