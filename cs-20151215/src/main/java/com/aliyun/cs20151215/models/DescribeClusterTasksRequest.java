// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cs20151215.models;

import com.aliyun.tea.*;

public class DescribeClusterTasksRequest extends TeaModel {
    /**
     * <p>The maximum number of results to return for a single request.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("max_results")
    public Integer maxResults;

    /**
     * <p>The query token. Set the value to the next_token value returned from the previous API call.</p>
     * 
     * <strong>example:</strong>
     * <p>0123456789ab4cde8f0123456789abcd</p>
     */
    @NameInMap("next_token")
    public String nextToken;

    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("page_number")
    public Integer pageNumber;

    /**
     * <p>The number of entries to return on each page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("page_size")
    public Integer pageSize;

    public static DescribeClusterTasksRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeClusterTasksRequest self = new DescribeClusterTasksRequest();
        return TeaModel.build(map, self);
    }

    public DescribeClusterTasksRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribeClusterTasksRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeClusterTasksRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeClusterTasksRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

}
