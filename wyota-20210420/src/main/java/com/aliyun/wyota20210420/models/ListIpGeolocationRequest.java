// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class ListIpGeolocationRequest extends TeaModel {
    /**
     * <p>The device type. Valid values: 0: Hardware terminal. 1: Software terminal.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("ClientType")
    public Integer clientType;

    /**
     * <p>The main business type.</p>
     * 
     * <strong>example:</strong>
     * <p>enterprise</p>
     */
    @NameInMap("MainBizType")
    public String mainBizType;

    public static ListIpGeolocationRequest build(java.util.Map<String, ?> map) throws Exception {
        ListIpGeolocationRequest self = new ListIpGeolocationRequest();
        return TeaModel.build(map, self);
    }

    public ListIpGeolocationRequest setClientType(Integer clientType) {
        this.clientType = clientType;
        return this;
    }
    public Integer getClientType() {
        return this.clientType;
    }

    public ListIpGeolocationRequest setMainBizType(String mainBizType) {
        this.mainBizType = mainBizType;
        return this;
    }
    public String getMainBizType() {
        return this.mainBizType;
    }

}
