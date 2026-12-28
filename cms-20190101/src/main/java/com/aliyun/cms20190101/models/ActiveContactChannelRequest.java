// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class ActiveContactChannelRequest extends TeaModel {
    /**
     * <p>The verification code used to activate the alert notification method.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ab12************************cd34</p>
     */
    @NameInMap("ActiveCode")
    public String activeCode;

    /**
     * <p>The site identifier included in the activation link. <code>OFFICIAL</code> indicates the Chinese site, <code>SIN</code> indicates the Singapore site, and <code>JP</code> indicates the Japan site.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>OFFICIAL</p>
     */
    @NameInMap("Channel")
    public String channel;

    @NameInMap("RegionId")
    public String regionId;

    public static ActiveContactChannelRequest build(java.util.Map<String, ?> map) throws Exception {
        ActiveContactChannelRequest self = new ActiveContactChannelRequest();
        return TeaModel.build(map, self);
    }

    public ActiveContactChannelRequest setActiveCode(String activeCode) {
        this.activeCode = activeCode;
        return this;
    }
    public String getActiveCode() {
        return this.activeCode;
    }

    public ActiveContactChannelRequest setChannel(String channel) {
        this.channel = channel;
        return this;
    }
    public String getChannel() {
        return this.channel;
    }

    public ActiveContactChannelRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
