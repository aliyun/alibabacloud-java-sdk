// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class DescribeBoundRamUsersRequest extends TeaModel {
    /**
     * <p>The channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    public static DescribeBoundRamUsersRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeBoundRamUsersRequest self = new DescribeBoundRamUsersRequest();
        return TeaModel.build(map, self);
    }

    public DescribeBoundRamUsersRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

}
