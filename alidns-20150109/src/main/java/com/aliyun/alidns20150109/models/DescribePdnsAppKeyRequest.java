// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribePdnsAppKeyRequest extends TeaModel {
    /**
     * <p>The identifier of the Public DNS AppKey to query or manage.</p>
     * 
     * <strong>example:</strong>
     * <p>123456_789012</p>
     */
    @NameInMap("AppKeyId")
    public String appKeyId;

    /**
     * <p>The verification code used to query the AppKey secret details.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("AuthCode")
    public String authCode;

    /**
     * <p>Specifies the language for the request and response. Valid values: zh for Chinese, en for English. Default value: zh.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    public static DescribePdnsAppKeyRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribePdnsAppKeyRequest self = new DescribePdnsAppKeyRequest();
        return TeaModel.build(map, self);
    }

    public DescribePdnsAppKeyRequest setAppKeyId(String appKeyId) {
        this.appKeyId = appKeyId;
        return this;
    }
    public String getAppKeyId() {
        return this.appKeyId;
    }

    public DescribePdnsAppKeyRequest setAuthCode(String authCode) {
        this.authCode = authCode;
        return this;
    }
    public String getAuthCode() {
        return this.authCode;
    }

    public DescribePdnsAppKeyRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

}
