// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListEventMetaCacheAllKeysResponseBody extends TeaModel {
    /**
     * <p>The lists of keys grouped by field type.</p>
     */
    @NameInMap("data")
    public ListEventMetaCacheAllKeysDataResult data;

    /**
     * <p>The actual maximum number of cache keys applied to each type in the current query.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>This operation returns only the first batch of results for each type. The pagination token is empty.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>452faed9-ab3b-4340-8a92-bc7d9b98f17a</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListEventMetaCacheAllKeysResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListEventMetaCacheAllKeysResponseBody self = new ListEventMetaCacheAllKeysResponseBody();
        return TeaModel.build(map, self);
    }

    public ListEventMetaCacheAllKeysResponseBody setData(ListEventMetaCacheAllKeysDataResult data) {
        this.data = data;
        return this;
    }
    public ListEventMetaCacheAllKeysDataResult getData() {
        return this.data;
    }

    public ListEventMetaCacheAllKeysResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListEventMetaCacheAllKeysResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListEventMetaCacheAllKeysResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
