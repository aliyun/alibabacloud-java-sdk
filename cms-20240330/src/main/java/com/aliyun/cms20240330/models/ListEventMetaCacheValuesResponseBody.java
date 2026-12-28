// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListEventMetaCacheValuesResponseBody extends TeaModel {
    /**
     * <p>The list of values.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;rule-abc-123&quot;,&quot;rule-xyz-456&quot;]</p>
     */
    @NameInMap("data")
    public java.util.List<String> data;

    /**
     * <p>The maximum number of entries returned for the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token used to query the next page. An empty value indicates that the query is complete.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJ0eXBlIjoiZ3JvdXBieSIsImN1cnNvciI6InJ1bGUteHl6LTQ1NiJ9</p>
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

    public static ListEventMetaCacheValuesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListEventMetaCacheValuesResponseBody self = new ListEventMetaCacheValuesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListEventMetaCacheValuesResponseBody setData(java.util.List<String> data) {
        this.data = data;
        return this;
    }
    public java.util.List<String> getData() {
        return this.data;
    }

    public ListEventMetaCacheValuesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListEventMetaCacheValuesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListEventMetaCacheValuesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
