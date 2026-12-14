// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListEventLabelCacheValuesResponseBody extends TeaModel {
    /**
     * <p>The maximum number of results returned for the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The unique identifier of the request, which is used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>8FDE2569-626B-5176-9844-28877A*****</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The list of all matched tag values.</p>
     */
    @NameInMap("values")
    public java.util.List<String> values;

    public static ListEventLabelCacheValuesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListEventLabelCacheValuesResponseBody self = new ListEventLabelCacheValuesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListEventLabelCacheValuesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListEventLabelCacheValuesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListEventLabelCacheValuesResponseBody setValues(java.util.List<String> values) {
        this.values = values;
        return this;
    }
    public java.util.List<String> getValues() {
        return this.values;
    }

}
