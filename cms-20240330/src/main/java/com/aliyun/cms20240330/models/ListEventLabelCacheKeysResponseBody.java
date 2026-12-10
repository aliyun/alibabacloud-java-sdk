// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListEventLabelCacheKeysResponseBody extends TeaModel {
    /**
     * <p>The list of all matched tag keys.</p>
     */
    @NameInMap("keys")
    public java.util.List<String> keys;

    /**
     * <p>The maximum number of results returned for the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The unique ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>E5B1D3D4-BB28-5996-8AD2-***********</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListEventLabelCacheKeysResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListEventLabelCacheKeysResponseBody self = new ListEventLabelCacheKeysResponseBody();
        return TeaModel.build(map, self);
    }

    public ListEventLabelCacheKeysResponseBody setKeys(java.util.List<String> keys) {
        this.keys = keys;
        return this;
    }
    public java.util.List<String> getKeys() {
        return this.keys;
    }

    public ListEventLabelCacheKeysResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListEventLabelCacheKeysResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
