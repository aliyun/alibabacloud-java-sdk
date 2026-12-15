// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class GetCnameTokenResponseBody extends TeaModel {
    /**
     * <p>The expiration time of the verification token. The value is a UNIX timestamp in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1796961600</p>
     */
    @NameInMap("expireTime")
    public Long expireTime;

    /**
     * <p>The full TXT host record name that must be added to the DNS provider. The fixed format is <code>_dnsauth.&lt;cname&gt;</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>_dnsauth.logs.example.com</p>
     */
    @NameInMap("hostRecord")
    public String hostRecord;

    /**
     * <p>The system-generated domain name ownership verification token, which is used as the DNS TXT record value.</p>
     * 
     * <strong>example:</strong>
     * <p>76e45690f2f9a6d2bee909c7c8b19121</p>
     */
    @NameInMap("token")
    public String token;

    public static GetCnameTokenResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetCnameTokenResponseBody self = new GetCnameTokenResponseBody();
        return TeaModel.build(map, self);
    }

    public GetCnameTokenResponseBody setExpireTime(Long expireTime) {
        this.expireTime = expireTime;
        return this;
    }
    public Long getExpireTime() {
        return this.expireTime;
    }

    public GetCnameTokenResponseBody setHostRecord(String hostRecord) {
        this.hostRecord = hostRecord;
        return this;
    }
    public String getHostRecord() {
        return this.hostRecord;
    }

    public GetCnameTokenResponseBody setToken(String token) {
        this.token = token;
        return this;
    }
    public String getToken() {
        return this.token;
    }

}
