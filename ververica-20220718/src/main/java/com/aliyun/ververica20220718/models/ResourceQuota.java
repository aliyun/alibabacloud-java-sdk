// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class ResourceQuota extends TeaModel {
    /**
     * <p>The allocated resources.</p>
     */
    @NameInMap("limit")
    public ResourceSpec limit;

    /**
     * <p>The guaranteed resources.</p>
     */
    @NameInMap("request")
    public ResourceSpec request;

    /**
     * <p>The used resources.</p>
     */
    @NameInMap("used")
    public ResourceSpec used;

    public static ResourceQuota build(java.util.Map<String, ?> map) throws Exception {
        ResourceQuota self = new ResourceQuota();
        return TeaModel.build(map, self);
    }

    public ResourceQuota setLimit(ResourceSpec limit) {
        this.limit = limit;
        return this;
    }
    public ResourceSpec getLimit() {
        return this.limit;
    }

    public ResourceQuota setRequest(ResourceSpec request) {
        this.request = request;
        return this;
    }
    public ResourceSpec getRequest() {
        return this.request;
    }

    public ResourceQuota setUsed(ResourceSpec used) {
        this.used = used;
        return this;
    }
    public ResourceSpec getUsed() {
        return this.used;
    }

}
