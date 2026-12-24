// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListThreadsShrinkRequest extends TeaModel {
    /**
     * <p>The filter conditions for the query. If this parameter is not specified, all threads under the instance are queried.</p>
     */
    @NameInMap("filter")
    public String filterShrink;

    /**
     * <p>Specifies whether to include threads created by missions.</p>
     */
    @NameInMap("includeMission")
    public Boolean includeMission;

    /**
     * <p>The maximum number of results to return. Maximum value: 200.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Long maxResults;

    /**
     * <p>The pagination token.</p>
     * 
     * <strong>example:</strong>
     * <p>L68HAD9z4e4W2QIJYR36YbUC9VDyYQm5PoeS2XlAdOFI17K4cy1dVtowlRBHAVP8</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The session status.</p>
     * 
     * <strong>example:</strong>
     * <p>active</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The session ID.</p>
     * 
     * <strong>example:</strong>
     * <p>thread-123123</p>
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
