// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class PutIncidentCommandResponseBody extends TeaModel {
    /**
     * <p>The business return value of the command. The specific content varies depending on the command. When the <code>CLAIM</code> command is executed successfully, the value is a JSON string that contains the updated event information.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;{&quot;incidentUuid&quot;:&quot;incident-0123456789abcdefghijklmno3-1j8abcde0&quot;,&quot;state&quot;:&quot;acknowledged&quot;}&quot;</p>
     */
    @NameInMap("data")
    public Object data;

    /**
     * <p>The results returned on the current page for a list query command. When the <code>LIST_INCIDENTS</code> command is executed, this field contains the event records on the current page that match the query conditions.</p>
     */
    @NameInMap("dataList")
    public java.util.List<?> dataList;

    /**
     * <p>The maximum number of entries to return per page during paging in the current paged query. When the <code>LIST_INCIDENTS</code> command is executed, the default value is 20 if no positive integer is specified, and the maximum value is 100.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Long maxResults;

    /**
     * <p>The cursor used to continue paging in a paged query. For example, when the <code>LIST_INCIDENTS</code> command is executed, you can pass the cursor returned in the response to the <code>commandContent.nextToken</code> field of the same query to request subsequent results.</p>
     * 
     * <strong>example:</strong>
     * <p>ZXhhbXBsZS1wYWdlLWN1cnNvcg==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>123e4567-e89b-42d3-a456-426614174000</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of records that match the conditional criteria during paging in a paged query.</p>
     * 
     * <strong>example:</strong>
     * <p>42</p>
     */
    @NameInMap("totalLong")
    public Long totalLong;

    public static PutIncidentCommandResponseBody build(java.util.Map<String, ?> map) throws Exception {
        PutIncidentCommandResponseBody self = new PutIncidentCommandResponseBody();
        return TeaModel.build(map, self);
    }

    public PutIncidentCommandResponseBody setData(Object data) {
        this.data = data;
        return this;
    }
    public Object getData() {
        return this.data;
    }

    public PutIncidentCommandResponseBody setDataList(java.util.List<?> dataList) {
        this.dataList = dataList;
        return this;
    }
    public java.util.List<?> getDataList() {
        return this.dataList;
    }

    public PutIncidentCommandResponseBody setMaxResults(Long maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Long getMaxResults() {
        return this.maxResults;
    }

    public PutIncidentCommandResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public PutIncidentCommandResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public PutIncidentCommandResponseBody setTotalLong(Long totalLong) {
        this.totalLong = totalLong;
        return this;
    }
    public Long getTotalLong() {
        return this.totalLong;
    }

}
