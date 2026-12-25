// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListEventMetaCacheKeysResponseBody extends TeaModel {
    /**
     * <p>The key list.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;_cms_rule_id&quot;,&quot;_cms_rule_name&quot;]</p>
     */
    @NameInMap("data")
    public java.util.List<String> data;

    /**
     * <p>The maximum number of results returned per page by the server for the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination cursor used to query the next page. If a value is returned, pass this value as is in the nextToken parameter of the next request. If the cursor is empty, the pagination for the current query ends.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJ0eXBlIjoiZ3JvdXBieSIsImN1cnNvciI6Il9jbXNfcnVsZV9uYW1lIn0</p>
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

    public static ListEventMetaCacheKeysResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListEventMetaCacheKeysResponseBody self = new ListEventMetaCacheKeysResponseBody();
        return TeaModel.build(map, self);
    }

    public ListEventMetaCacheKeysResponseBody setData(java.util.List<String> data) {
        this.data = data;
        return this;
    }
    public java.util.List<String> getData() {
        return this.data;
    }

    public ListEventMetaCacheKeysResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListEventMetaCacheKeysResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListEventMetaCacheKeysResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
