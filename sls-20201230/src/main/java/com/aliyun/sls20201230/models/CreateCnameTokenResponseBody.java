// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CreateCnameTokenResponseBody extends TeaModel {
    /**
     * <p>The expiration time of the verification token. The value is a UNIX timestamp in seconds. By default, the token expires 72 hours after it is created.</p>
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
     * <p>The system-generated domain ownership verification token, which is used as the DNS TXT record value.</p>
     * 
     * <strong>example:</strong>
     * <p>76e45690f2f9a6d2bee909c7c8b19121</p>
     */
    @NameInMap("token")
    public String token;

    public static CreateCnameTokenResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateCnameTokenResponseBody self = new CreateCnameTokenResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateCnameTokenResponseBody setExpireTime(Long expireTime) {
        this.expireTime = expireTime;
        return this;
    }
    public Long getExpireTime() {
        return this.expireTime;
    }

    public CreateCnameTokenResponseBody setHostRecord(String hostRecord) {
        this.hostRecord = hostRecord;
        return this;
    }
    public String getHostRecord() {
        return this.hostRecord;
    }

    public CreateCnameTokenResponseBody setToken(String token) {
        this.token = token;
        return this;
    }
    public String getToken() {
        return this.token;
    }

}
