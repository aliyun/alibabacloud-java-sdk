// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20180501.models;

import com.aliyun.tea.*;

public class SendMessageWithTemplateRequest extends TeaModel {
    /**
     * <p>The channel ID.</p>
     * 
     * <strong>example:</strong>
     * <p>5739</p>
     */
    @NameInMap("ChannelId")
    public String channelId;

    /**
     * <p>The sender identifier. Specify the name of the text message signature. You can log on to the <a href="https://sms-intl.console.aliyun.com/overview">Short Message Service console</a>, choose <strong>Send to Chinese Mainland</strong> &gt; <strong>Signatures</strong>, and view the signature name in the signature list.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Alicloud321</p>
     */
    @NameInMap("From")
    public String from;

    /**
     * <p>The extension code for upstream text messages.</p>
     * 
     * <strong>example:</strong>
     * <p>90999</p>
     */
    @NameInMap("SmsUpExtendCode")
    public String smsUpExtendCode;

    /**
     * <p>The code of the text message template. You can log on to the <a href="https://sms-intl.console.aliyun.com/overview">Short Message Service console</a>, choose <strong>Send to Chinese Mainland</strong> &gt; <strong>Message Templates</strong>, and view the template code in the template list.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SMS_****</p>
     */
    @NameInMap("TemplateCode")
    public String templateCode;

    /**
     * <p>The actual values of the variables in the text message template. This parameter is required if the template contains variables.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;code&quot;:&quot;1234&quot;,&quot;product&quot;:&quot;ytx&quot;}</p>
     */
    @NameInMap("TemplateParam")
    public String templateParam;

    /**
     * <p>The phone number of the recipient. Format: country code + phone number. Example: 861503871****.</p>
     * <p>For more information about country codes, see <a href="https://www.alibabacloud.com/help/zh/short-message-service/latest/dialing-codes">Dialing codes</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>861503871****</p>
     */
    @NameInMap("To")
    public String to;

    /**
     * <p>The validity period of the text message.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ValidityPeriod")
    public Long validityPeriod;

    public static SendMessageWithTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        SendMessageWithTemplateRequest self = new SendMessageWithTemplateRequest();
        return TeaModel.build(map, self);
    }

    public SendMessageWithTemplateRequest setChannelId(String channelId) {
        this.channelId = channelId;
        return this;
    }
    public String getChannelId() {
        return this.channelId;
    }

    public SendMessageWithTemplateRequest setFrom(String from) {
        this.from = from;
        return this;
    }
    public String getFrom() {
        return this.from;
    }

    public SendMessageWithTemplateRequest setSmsUpExtendCode(String smsUpExtendCode) {
        this.smsUpExtendCode = smsUpExtendCode;
        return this;
    }
    public String getSmsUpExtendCode() {
        return this.smsUpExtendCode;
    }

    public SendMessageWithTemplateRequest setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
        return this;
    }
    public String getTemplateCode() {
        return this.templateCode;
    }

    public SendMessageWithTemplateRequest setTemplateParam(String templateParam) {
        this.templateParam = templateParam;
        return this;
    }
    public String getTemplateParam() {
        return this.templateParam;
    }

    public SendMessageWithTemplateRequest setTo(String to) {
        this.to = to;
        return this;
    }
    public String getTo() {
        return this.to;
    }

    public SendMessageWithTemplateRequest setValidityPeriod(Long validityPeriod) {
        this.validityPeriod = validityPeriod;
        return this;
    }
    public Long getValidityPeriod() {
        return this.validityPeriod;
    }

}
