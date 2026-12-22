// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class RemovePdnsUdpIpSegmentRequest extends TeaModel {
    /**
     * <p>The IP address of the enterprise recursive gateway for public DNS.</p>
     * 
     * <strong>example:</strong>
     * <p>39.165.97.159</p>
     */
    @NameInMap("Ip")
    public String ip;

    /**
     * <p>Specifies the language of the request and response. Valid values: zh: Chinese. en: English. Default value: zh.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    public static RemovePdnsUdpIpSegmentRequest build(java.util.Map<String, ?> map) throws Exception {
        RemovePdnsUdpIpSegmentRequest self = new RemovePdnsUdpIpSegmentRequest();
        return TeaModel.build(map, self);
    }

    public RemovePdnsUdpIpSegmentRequest setIp(String ip) {
        this.ip = ip;
        return this;
    }
    public String getIp() {
        return this.ip;
    }

    public RemovePdnsUdpIpSegmentRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

}
