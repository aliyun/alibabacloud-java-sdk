// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class SendRCSReplyRequest extends TeaModel {
    /**
     * <p>The target RcsID to reply to. You can only specify the rcs_id of the user&quot;s upstream message. Do not specify the ID of a downstream message.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>100000096034031_1552101_03304904325170151776946304855</p>
     */
    @NameInMap("InReplyToRcsID")
    public String inReplyToRcsID;

    /**
     * <p>The external transaction ID extension field. This field is included in the receipt message.</p>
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
     * <p>The name of the SMS signature.</p>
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
     * <p>The template parameters in JSON format. Example: {&quot;username&quot;:&quot;Alice&quot;,&quot;account&quot;:&quot;1001112&quot;}.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;username&quot;:&quot;Alice&quot;,&quot;account&quot;:&quot;1001112&quot;}</p>
     */
    @NameInMap("TemplateParam")
    public String templateParam;

    public static SendRCSReplyRequest build(java.util.Map<String, ?> map) throws Exception {
        SendRCSReplyRequest self = new SendRCSReplyRequest();
        return TeaModel.build(map, self);
    }

    public SendRCSReplyRequest setInReplyToRcsID(String inReplyToRcsID) {
        this.inReplyToRcsID = inReplyToRcsID;
        return this;
    }
    public String getInReplyToRcsID() {
        return this.inReplyToRcsID;
    }

    public SendRCSReplyRequest setOutId(String outId) {
        this.outId = outId;
        return this;
    }
    public String getOutId() {
        return this.outId;
    }

    public SendRCSReplyRequest setPhoneNumbers(String phoneNumbers) {
        this.phoneNumbers = phoneNumbers;
        return this;
    }
    public String getPhoneNumbers() {
        return this.phoneNumbers;
    }

    public SendRCSReplyRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

    public SendRCSReplyRequest setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
        return this;
    }
    public String getTemplateCode() {
        return this.templateCode;
    }

    public SendRCSReplyRequest setTemplateParam(String templateParam) {
        this.templateParam = templateParam;
        return this;
    }
    public String getTemplateParam() {
        return this.templateParam;
    }

}
