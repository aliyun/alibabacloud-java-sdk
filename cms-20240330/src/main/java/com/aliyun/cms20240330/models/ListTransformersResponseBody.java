// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListTransformersResponseBody extends TeaModel {
    /**
     * <p>The maximum number of results per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token.</p>
     * 
     * <strong>example:</strong>
     * <p>xxxxxxxxxx</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>111111-222-333-1111-33333</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The list of event transformers.</p>
     */
    @NameInMap("transformerList")
    public java.util.List<TransformerForView> transformerList;

    public static ListTransformersResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListTransformersResponseBody self = new ListTransformersResponseBody();
        return TeaModel.build(map, self);
    }

    public ListTransformersResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListTransformersResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListTransformersResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListTransformersResponseBody setTransformerList(java.util.List<TransformerForView> transformerList) {
        this.transformerList = transformerList;
        return this;
    }
    public java.util.List<TransformerForView> getTransformerList() {
        return this.transformerList;
    }

}
