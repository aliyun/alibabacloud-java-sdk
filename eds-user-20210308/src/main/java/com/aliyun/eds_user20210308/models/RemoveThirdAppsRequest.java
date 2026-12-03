// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class RemoveThirdAppsRequest extends TeaModel {
    /**
     * <p>The list of third-party application identifiers to delete.</p>
     */
    @NameInMap("AppKeys")
    public java.util.List<String> appKeys;

    /**
     * <p>The channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    public static RemoveThirdAppsRequest build(java.util.Map<String, ?> map) throws Exception {
        RemoveThirdAppsRequest self = new RemoveThirdAppsRequest();
        return TeaModel.build(map, self);
    }

    public RemoveThirdAppsRequest setAppKeys(java.util.List<String> appKeys) {
        this.appKeys = appKeys;
        return this;
    }
    public java.util.List<String> getAppKeys() {
        return this.appKeys;
    }

    public RemoveThirdAppsRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

}
