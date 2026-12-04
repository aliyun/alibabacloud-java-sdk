// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class DedicatedIpPoolCreateRequest extends TeaModel {
    /**
     * <p>Instance IDs of the purchased IP instances. Separate multiple IDs with commas (,). You can obtain instance IDs from the response of the DedicatedIpNonePoolList operation.</p>
     * 
     * <strong>example:</strong>
     * <p>dmipsg15cdc5517xxxxxx696b25f47xxx86271,dmipsg15cdc5517xxxxxx696b25f47xxx86272</p>
     */
    @NameInMap("BuyResourceIds")
    public String buyResourceIds;

    /**
     * <p>The name of the IP address pool. The name must be 1 to 50 characters in length and can contain letters, digits, underscores (_), and hyphens (-). The name cannot be modified after the IP address pool is created.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-ip-pool</p>
     */
    @NameInMap("Name")
    public String name;

    public static DedicatedIpPoolCreateRequest build(java.util.Map<String, ?> map) throws Exception {
        DedicatedIpPoolCreateRequest self = new DedicatedIpPoolCreateRequest();
        return TeaModel.build(map, self);
    }

    public DedicatedIpPoolCreateRequest setBuyResourceIds(String buyResourceIds) {
        this.buyResourceIds = buyResourceIds;
        return this;
    }
    public String getBuyResourceIds() {
        return this.buyResourceIds;
    }

    public DedicatedIpPoolCreateRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

}
