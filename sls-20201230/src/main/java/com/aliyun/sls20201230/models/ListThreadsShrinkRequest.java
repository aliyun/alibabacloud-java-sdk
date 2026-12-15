// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class ListThreadsShrinkRequest extends TeaModel {
    /**
     * <p>The list of filter conditions. You can filter threads by key-value pairs in the thread <code>attributes</code>, or by <code>title</code>, <code>status</code>, <code>workspace</code>, or <code>project</code>. Multiple conditions are combined with the logical AND operator.</p>
     */
    @NameInMap("filter")
    public String filterShrink;

    /**
     * <p>Specifies whether to include threads that are automatically created by missions.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("includeMission")
    public Boolean includeMission;

    /**
     * <p>The maximum number of threads to return per page. Maximum value: 200.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Long maxResults;

    /**
     * <p>The pagination cursor. Pass the nextToken value returned in the previous response to retrieve the next page. You do not need to specify this parameter for the first query.</p>
     * 
     * <strong>example:</strong>
     * <p>e81493d42a7d212810e0ac****</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>Filters threads by status. The valid values are the same as the status values in the response, such as active.</p>
     * 
     * <strong>example:</strong>
     * <p>active</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>Filters threads by thread ID. Use this parameter to query a specific thread.</p>
     * 
     * <strong>example:</strong>
     * <p>thread-tiirv9-irwdoal8t4rm</p>
     */
    @NameInMap("threadId")
    public String threadId;

    public static ListThreadsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListThreadsShrinkRequest self = new ListThreadsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListThreadsShrinkRequest setFilterShrink(String filterShrink) {
        this.filterShrink = filterShrink;
        return this;
    }
    public String getFilterShrink() {
        return this.filterShrink;
    }

    public ListThreadsShrinkRequest setIncludeMission(Boolean includeMission) {
        this.includeMission = includeMission;
        return this;
    }
    public Boolean getIncludeMission() {
        return this.includeMission;
    }

    public ListThreadsShrinkRequest setMaxResults(Long maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Long getMaxResults() {
        return this.maxResults;
    }

    public ListThreadsShrinkRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListThreadsShrinkRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListThreadsShrinkRequest setThreadId(String threadId) {
        this.threadId = threadId;
        return this;
    }
    public String getThreadId() {
        return this.threadId;
    }

}
