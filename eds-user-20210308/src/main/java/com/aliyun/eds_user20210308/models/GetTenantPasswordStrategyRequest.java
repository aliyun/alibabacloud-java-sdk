// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class GetTenantPasswordStrategyRequest extends TeaModel {
    /**
     * <p>The business channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    public static GetTenantPasswordStrategyRequest build(java.util.Map<String, ?> map) throws Exception {
        GetTenantPasswordStrategyRequest self = new GetTenantPasswordStrategyRequest();
        return TeaModel.build(map, self);
    }

    public GetTenantPasswordStrategyRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

}
