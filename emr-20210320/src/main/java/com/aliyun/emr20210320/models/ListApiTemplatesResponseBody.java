// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class ListApiTemplatesResponseBody extends TeaModel {
    /**
     * <p>The list of API templates.</p>
     */
    @NameInMap("ApiTemplates")
    @Deprecated
    public java.util.List<ApiTemplate> apiTemplates;

    /**
     * <p>The maximum number of records returned in the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token that indicates the position of the returned data.</p>
     * 
     * <strong>example:</strong>
     * <p>DD6B1B2A-5837-5237-ABE4-FF0C89568980</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>DD6B1B2A-5837-5237-ABE4-FF0C8944****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of records that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListApiTemplatesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListApiTemplatesResponseBody self = new ListApiTemplatesResponseBody();
        return TeaModel.build(map, self);
    }

    @Deprecated
    public ListApiTemplatesResponseBody setApiTemplates(java.util.List<ApiTemplate> apiTemplates) {
        this.apiTemplates = apiTemplates;
        return this;
    }
    public java.util.List<ApiTemplate> getApiTemplates() {
        return this.apiTemplates;
    }

    public ListApiTemplatesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListApiTemplatesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListApiTemplatesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListApiTemplatesResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

}
