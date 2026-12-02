// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class QueryRCSMobileCapableRequest extends TeaModel {
    /**
     * <p>The list of mobile phone numbers to query. Only 11-digit mobile phone numbers without country codes are supported. Separate multiple mobile phone numbers with commas (,). You can specify up to 100 mobile phone numbers.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>18868100001,18868100002,18868100003</p>
     */
    @NameInMap("PhoneNumbers")
    public String phoneNumbers;

    /**
     * <p>The name of the text message signature.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud 5G Message</p>
     */
    @NameInMap("SignName")
    public String signName;

    /**
     * <p>The template code.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>RCS_SMS_10001052</p>
     */
    @NameInMap("TemplateCode")
    public String templateCode;

    public static QueryRCSMobileCapableRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryRCSMobileCapableRequest self = new QueryRCSMobileCapableRequest();
        return TeaModel.build(map, self);
    }

    public QueryRCSMobileCapableRequest setPhoneNumbers(String phoneNumbers) {
        this.phoneNumbers = phoneNumbers;
        return this;
    }
    public String getPhoneNumbers() {
        return this.phoneNumbers;
    }

    public QueryRCSMobileCapableRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

    public QueryRCSMobileCapableRequest setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
        return this;
    }
    public String getTemplateCode() {
        return this.templateCode;
    }

}
