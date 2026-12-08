// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class ListGymsResponseBody extends TeaModel {
    /**
     * <p>The basic information about the training gyms on the current page. Deep-level fields such as params and result in config, assets, and actions are omitted.</p>
     */
    @NameInMap("gyms")
    public java.util.List<Gym> gyms;

    /**
     * <p>The maximum number of items per page used in the current query.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token for the next page. A valid value is returned only when more matching results exist.</p>
     * 
     * <strong>example:</strong>
     * <p>MTIzNDU2Nzg5MA==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>9ACFB10A-1B2C-4D4E-8F6A-7B8C9D0E1F2A</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of training gyms that meet all filter conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("totalCount")
    public Integer totalCount;

    public static ListGymsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListGymsResponseBody self = new ListGymsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListGymsResponseBody setGyms(java.util.List<Gym> gyms) {
        this.gyms = gyms;
        return this;
    }
    public java.util.List<Gym> getGyms() {
        return this.gyms;
    }

    public ListGymsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListGymsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListGymsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListGymsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

}
