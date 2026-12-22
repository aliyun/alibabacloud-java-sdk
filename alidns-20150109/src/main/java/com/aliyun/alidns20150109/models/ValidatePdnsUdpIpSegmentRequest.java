// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class ValidatePdnsUdpIpSegmentRequest extends TeaModel {
    /**
     * <p>The IP address of the Public DNS enterprise recursive gateway.</p>
     * 
     * <strong>example:</strong>
     * <p>39.165.97.159</p>
     */
    @NameInMap("Ip")
    public String ip;

    /**
     * <p>The client IP validation token. The service uses this token to look up cached client IP addresses. If no match is found, the client IP address in the request is used.</p>
     * 
     * <strong>example:</strong>
     * <p>test_token</p>
     */
    @NameInMap("IpToken")
    public String ipToken;

    /**
     * <p>Specifies the language of the request and response messages. Valid values: zh for Chinese and en for English. Default value: zh.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    public static ValidatePdnsUdpIpSegmentRequest build(java.util.Map<String, ?> map) throws Exception {
        ValidatePdnsUdpIpSegmentRequest self = new ValidatePdnsUdpIpSegmentRequest();
        return TeaModel.build(map, self);
    }

    public ValidatePdnsUdpIpSegmentRequest setIp(String ip) {
        this.ip = ip;
        return this;
    }
    public String getIp() {
        return this.ip;
    }

    public ValidatePdnsUdpIpSegmentRequest setIpToken(String ipToken) {
        this.ipToken = ipToken;
        return this;
    }
    public String getIpToken() {
        return this.ipToken;
    }

    public ValidatePdnsUdpIpSegmentRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

}
