// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class RemoveWaIdsRequest extends TeaModel {
    /**
     * <p>The business channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The platform to which the Wuying administrator belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>AliyunConsole</p>
     */
    @NameInMap("Platform")
    public String platform;

    /**
     * <p>The list of IDs of the Wuying administrators to remove.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("WaIds")
    public java.util.List<Long> waIds;

    public static RemoveWaIdsRequest build(java.util.Map<String, ?> map) throws Exception {
        RemoveWaIdsRequest self = new RemoveWaIdsRequest();
        return TeaModel.build(map, self);
    }

    public RemoveWaIdsRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public RemoveWaIdsRequest setPlatform(String platform) {
        this.platform = platform;
        return this;
    }
    public String getPlatform() {
        return this.platform;
    }

    public RemoveWaIdsRequest setWaIds(java.util.List<Long> waIds) {
        this.waIds = waIds;
        return this;
    }
    public java.util.List<Long> getWaIds() {
        return this.waIds;
    }

}
