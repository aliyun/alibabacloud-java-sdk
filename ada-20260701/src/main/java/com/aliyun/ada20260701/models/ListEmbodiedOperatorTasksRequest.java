// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class ListEmbodiedOperatorTasksRequest extends TeaModel {
    /**
     * <p>Optional. Matches the prefix of the task name, task or operator ID, Chinese display name of the operator, or visible dataset name. The match is case-insensitive. The length is 1 to 255 characters. Omit this parameter if filtering is not required.</p>
     * 
     * <strong>example:</strong>
     * <p>qc-demo</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("Keyword")
    public String keyword;

    /**
     * <p>Optional. The maximum number of entries to return per page. Default value: <code>20</code>. If you pass <code>0</code>, the default value is used. If the value is greater than <code>100</code>, it is processed as <code>100</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>Optional. The NextToken returned from the previous page. It is bound to the current filter conditions. You can adjust MaxResults for subsequent pages. If you change the filter conditions, you must omit this parameter to restart pagination.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJvZmZzZXQiOjIwfQ==</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>Optional. Filters tasks for a specified operator exactly. If not provided, tasks for all operators are returned. The filter is executed before pagination, and the same filter conditions must be maintained for subsequent pages.</p>
     * 
     * <strong>example:</strong>
     * <p>embodied_precheck_mc</p>
     */
    @NameInMap("OperatorId")
    public String operatorId;

    /**
     * <p>Optional. A comma-separated list of lowercase status values. Valid values: <code>accepted</code>, <code>submitting</code>, <code>queued</code>, <code>running</code>, <code>cancelling</code>, <code>succeeded</code>, <code>failed</code>, <code>cancelled</code>, and <code>unknown</code>. Only matched records are returned. Omit this parameter if filtering is not required. Empty strings are not accepted. Invalid values return a <code>400 InvalidParameter</code> error.</p>
     * 
     * <strong>example:</strong>
     * <p>running,succeeded</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("Statuses")
    public String statuses;

    public static ListEmbodiedOperatorTasksRequest build(java.util.Map<String, ?> map) throws Exception {
        ListEmbodiedOperatorTasksRequest self = new ListEmbodiedOperatorTasksRequest();
        return TeaModel.build(map, self);
    }

    public ListEmbodiedOperatorTasksRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public ListEmbodiedOperatorTasksRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListEmbodiedOperatorTasksRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListEmbodiedOperatorTasksRequest setOperatorId(String operatorId) {
        this.operatorId = operatorId;
        return this;
    }
    public String getOperatorId() {
        return this.operatorId;
    }

    public ListEmbodiedOperatorTasksRequest setStatuses(String statuses) {
        this.statuses = statuses;
        return this;
    }
    public String getStatuses() {
        return this.statuses;
    }

}
