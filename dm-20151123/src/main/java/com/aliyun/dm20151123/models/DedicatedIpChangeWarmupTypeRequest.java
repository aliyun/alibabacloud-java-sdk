// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class DedicatedIpChangeWarmupTypeRequest extends TeaModel {
    /**
     * <p>The ID of the independent IP address, which is the same as the ID of the purchased instance.</p>
     * 
     * <strong>example:</strong>
     * <p>dmipsg15cdc5517xxxxxx696b25f47xxx8627f</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The warm-up method.</p>
     * 
     * <strong>example:</strong>
     * <p>sysCusStream</p>
     */
    @NameInMap("WarmupType")
    public String warmupType;

    public static DedicatedIpChangeWarmupTypeRequest build(java.util.Map<String, ?> map) throws Exception {
        DedicatedIpChangeWarmupTypeRequest self = new DedicatedIpChangeWarmupTypeRequest();
        return TeaModel.build(map, self);
    }

    public DedicatedIpChangeWarmupTypeRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public DedicatedIpChangeWarmupTypeRequest setWarmupType(String warmupType) {
        this.warmupType = warmupType;
        return this;
    }
    public String getWarmupType() {
        return this.warmupType;
    }

}
