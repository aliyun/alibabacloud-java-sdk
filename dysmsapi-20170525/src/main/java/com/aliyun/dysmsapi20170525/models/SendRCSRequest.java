// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class SendRCSRequest extends TeaModel {
    /**
     * <p>The external transaction extension field, which is carried in the receipt message.</p>
     * 
     * <strong>example:</strong>
     * <p>12391244932857</p>
     */
    @NameInMap("OutId")
    public String outId;

    /**
     * <p>The 11-digit mobile phone number.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>13500001234</p>
     */
    @NameInMap("PhoneNumbers")
    public String phoneNumbers;

    /**
     * <p>The SMS signature name.</p>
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

    /**
     * <p>The template parameters in JSON format. Example: {&quot;username&quot;:&quot;Xiao Li&quot;,&quot;account&quot;:&quot;1001112&quot;}.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;username&quot;:&quot;Xiao Li&quot;,&quot;account&quot;:&quot;1001112&quot;}</p>
     */
    @NameInMap("TemplateParam")
    public String templateParam;

    public static SendRCSRequest build(java.util.Map<String, ?> map) throws Exception {
        SendRCSRequest self = new SendRCSRequest();
        return TeaModel.build(map, self);
    }

    public SendRCSRequest setOutId(String outId) {
        this.outId = outId;
        return this;
    }
    public String getOutId() {
        return this.outId;
    }

    public SendRCSRequest setPhoneNumbers(String phoneNumbers) {
        this.phoneNumbers = phoneNumbers;
        return this;
    }
    public String getPhoneNumbers() {
        return this.phoneNumbers;
    }

    public SendRCSRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

    public SendRCSRequest setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
        return this;
    }
    public String getTemplateCode() {
        return this.templateCode;
    }

    public SendRCSRequest setTemplateParam(String templateParam) {
        this.templateParam = templateParam;
        return this;
    }
    public String getTemplateParam() {
        return this.templateParam;
    }

}
