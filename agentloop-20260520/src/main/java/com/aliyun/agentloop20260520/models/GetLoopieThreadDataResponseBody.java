// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class GetLoopieThreadDataResponseBody extends TeaModel {
    /**
     * <p>The session history records on the current page. Each record can contain a group of messages.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;messages&quot;:[{&quot;role&quot;:&quot;user&quot;,&quot;contents&quot;:[{&quot;type&quot;:&quot;text&quot;,&quot;value&quot;:&quot;List the datasets in the current workspace&quot;}]}]}]</p>
     */
    @NameInMap("data")
    public java.util.List<java.util.Map<String, ?>> data;

    /**
     * <p>The maximum number of records to return per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Long maxResults;

    /**
     * <p>The pagination token for the next page. If this value is not empty, use it as the nextToken parameter in the next request. If this value is not returned or is empty, stop pagination.</p>
     * 
     * <strong>example:</strong>
     * <p>token-example-002</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The unique identifier of the request, which is used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>7B6B5D4C-3F28-4AE2-9BCF-98B4A7A3C211</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The session ID.</p>
     * 
     * <strong>example:</strong>
     * <p>thread-abc123</p>
     */
    @NameInMap("threadId")
    public String threadId;

    public static GetLoopieThreadDataResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetLoopieThreadDataResponseBody self = new GetLoopieThreadDataResponseBody();
        return TeaModel.build(map, self);
    }

    public GetLoopieThreadDataResponseBody setData(java.util.List<java.util.Map<String, ?>> data) {
        this.data = data;
        return this;
    }
    public java.util.List<java.util.Map<String, ?>> getData() {
        return this.data;
    }

    public GetLoopieThreadDataResponseBody setMaxResults(Long maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Long getMaxResults() {
        return this.maxResults;
    }

    public GetLoopieThreadDataResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public GetLoopieThreadDataResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetLoopieThreadDataResponseBody setThreadId(String threadId) {
        this.threadId = threadId;
        return this;
    }
    public String getThreadId() {
        return this.threadId;
    }

}
