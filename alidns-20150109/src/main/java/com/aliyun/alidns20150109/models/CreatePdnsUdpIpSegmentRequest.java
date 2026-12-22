// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class CreatePdnsUdpIpSegmentRequest extends TeaModel {
    /**
     * <p>The IP address of the Public DNS enterprise recursive gateway.</p>
     * 
     * <strong>example:</strong>
     * <p>39.165.97.159</p>
     */
    @NameInMap("Ip")
    public String ip;

    /**
     * <p>The client IP validation token. The service uses this token to look up the cached client IP address. If a cache miss occurs, the client IP address in the request is used.</p>
     * 
     * <strong>example:</strong>
     * <p>test_token</p>
     */
    @NameInMap("IpToken")
    public String ipToken;

    /**
     * <p>Specifies the language for the response.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The name of the IP address range.</p>
     * 
     * <strong>example:</strong>
     * <p>ali</p>
     */
    @NameInMap("Name")
    public String name;

    public static CreatePdnsUdpIpSegmentRequest build(java.util.Map<String, ?> map) throws Exception {
        CreatePdnsUdpIpSegmentRequest self = new CreatePdnsUdpIpSegmentRequest();
        return TeaModel.build(map, self);
    }

    public CreatePdnsUdpIpSegmentRequest setIp(String ip) {
        this.ip = ip;
        return this;
    }
    public String getIp() {
        return this.ip;
    }

    public CreatePdnsUdpIpSegmentRequest setIpToken(String ipToken) {
        this.ipToken = ipToken;
        return this;
    }
    public String getIpToken() {
        return this.ipToken;
    }

    public CreatePdnsUdpIpSegmentRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public CreatePdnsUdpIpSegmentRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

}
