// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class SendCardSmsRequest extends TeaModel {
    /**
     * <p>The card short message objects.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SendCardSms</p>
     */
    @NameInMap("CardObjects")
    public java.util.List<SendCardSmsRequestCardObjects> cardObjects;

    /**
     * <p>The card short message template code. Select an approved card short message template code on the <a href="https://dysms.console.aliyun.com/domestic/card">Template management</a> page under <strong>Card SMS</strong> in the console.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>CARD_SMS_70</p>
     */
    @NameInMap("CardTemplateCode")
    public String cardTemplateCode;

    /**
     * <p>The template code for the fallback digital short message. This parameter is required when <strong>FallbackType</strong> is set to <strong>DIGITALSMS</strong> for falling back to a digital short message.</p>
     * <p>You can view the digital short message template list on the <a href="https://dysms.console.aliyun.com/domestic/digit">Template management</a> page under <strong>Digital SMS</strong> in the console.</p>
     * <blockquote>
     * <p>The template must have been added and passed the review.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>DIGITAL_SMS_31359****</p>
     */
    @NameInMap("DigitalTemplateCode")
    public String digitalTemplateCode;

    /**
     * <p>The actual values of the template variables in the fallback digital short message template. This parameter is required when the digital short message template specified by <strong>DigitalTemplateCode</strong> contains variables.</p>
     * <blockquote>
     * <p>If the JSON string needs to contain line breaks, follow the standard JSON protocol.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>{&quot;msg&quot;,&quot;xxxd&quot;}</p>
     */
    @NameInMap("DigitalTemplateParam")
    public String digitalTemplateParam;

    /**
     * <p>The fallback type. Valid values:</p>
     * <ul>
     * <li><strong>SMS</strong>: falls back to a text short message for phone numbers that do not support card short messages.</li>
     * <li><strong>DIGITALSMS</strong>: falls back to a digital short message for phone numbers that do not support card short messages.</li>
     * <li><strong>NONE</strong>: no fallback.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SMS</p>
     */
    @NameInMap("FallbackType")
    public String fallbackType;

    /**
     * <p>The ID reserved for the caller.</p>
     * 
     * <strong>example:</strong>
     * <p>38d76c9b-4a9a-4c89-afae-61fd8e0e****</p>
     */
    @NameInMap("OutId")
    public String outId;

    /**
     * <p>The SMS signature name. You can call the <a href="https://help.aliyun.com/document_detail/419282.html">QuerySmsSignList</a> operation to query the signatures that are created for the current account or view the signature list in the <a href="https://dysms.console.aliyun.com/domestic/text/sign">SMS console</a>.</p>
     * <blockquote>
     * <p>The signature must have passed the review.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>China Telecom.</p>
     */
    @NameInMap("SignName")
    public String signName;

    /**
     * <p>The template code for the fallback text short message. This parameter is required when <strong>FallbackType</strong> is set to <strong>SMS</strong> for falling back to a text short message.</p>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/419288.html">QuerySmsTemplateList</a> operation to query the templates that are created for the current account or view the template list in the <a href="https://dysms.console.aliyun.com/domestic/text/template">SMS console</a>.</p>
     * <blockquote>
     * <p>The template must have been added and passed the review.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>SMS_48068****</p>
     */
    @NameInMap("SmsTemplateCode")
    public String smsTemplateCode;

    /**
     * <p>The actual values of the template variables in the fallback text short message template. This parameter is required when the text short message template specified by <strong>SmsTemplateCode</strong> contains variables.</p>
     * <blockquote>
     * <p>If the JSON string needs to contain line breaks, follow the standard JSON protocol.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>{&quot;jifen&quot;:&quot;points&quot;}</p>
     */
    @NameInMap("SmsTemplateParam")
    public String smsTemplateParam;

    /**
     * <p>The uplink short message extension code. Uplink short messages are messages sent to a telecommunications service provider to subscribe to a service, complete a query, or handle a business. Uplink short messages are charged based on the standard SMS rates of the carrier.</p>
     * <blockquote>
     * <p>Ignore this field if you do not have the preceding requirements.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SmsUpExtendCode")
    public String smsUpExtendCode;

    /**
     * <p>The template code for custom message content.</p>
     * <p>Custom content is delivered to the terminal in the format of the selected text short message template plus the card parsing link. Log on to the <a href="https://dysms.console.aliyun.com/overview">SMS console</a>, select <strong>Domestic Messages</strong> or <strong>International/Hong Kong, Macao, and Taiwan Messages</strong>, and view the <strong>Template CODE</strong> on the <strong>Template Management</strong> tab.</p>
     * <blockquote>
     * <ul>
     * <li>The template code must have been added and passed the review. When sending international/Hong Kong, Macao, and Taiwan messages, use the corresponding international/Hong Kong, Macao, and Taiwan SMS template.</li>
     * <li>Example: If the selected text short message template content is &quot;You have a message to check&quot; and the card parsing link is <code>1*.cn/2**d</code>, the final delivered content is <code>You have a message to check 1*.cn/2**d</code>. Test and control the character count before sending.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>SMS_2322****</p>
     */
    @NameInMap("TemplateCode")
    public String templateCode;

    /**
     * <p>The actual values of the template variables in the custom message content template. This parameter is required when the SMS template specified by <strong>TemplateCode</strong> contains variables.</p>
     * <blockquote>
     * <p>If the JSON string needs to contain line breaks, follow the standard JSON protocol.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>{
     *       &quot;code&quot;: &quot;1111&quot;
     * }</p>
     */
    @NameInMap("TemplateParam")
    public String templateParam;

    public static SendCardSmsRequest build(java.util.Map<String, ?> map) throws Exception {
        SendCardSmsRequest self = new SendCardSmsRequest();
        return TeaModel.build(map, self);
    }

    public SendCardSmsRequest setCardObjects(java.util.List<SendCardSmsRequestCardObjects> cardObjects) {
        this.cardObjects = cardObjects;
        return this;
    }
    public java.util.List<SendCardSmsRequestCardObjects> getCardObjects() {
        return this.cardObjects;
    }

    public SendCardSmsRequest setCardTemplateCode(String cardTemplateCode) {
        this.cardTemplateCode = cardTemplateCode;
        return this;
    }
    public String getCardTemplateCode() {
        return this.cardTemplateCode;
    }

    public SendCardSmsRequest setDigitalTemplateCode(String digitalTemplateCode) {
        this.digitalTemplateCode = digitalTemplateCode;
        return this;
    }
    public String getDigitalTemplateCode() {
        return this.digitalTemplateCode;
    }

    public SendCardSmsRequest setDigitalTemplateParam(String digitalTemplateParam) {
        this.digitalTemplateParam = digitalTemplateParam;
        return this;
    }
    public String getDigitalTemplateParam() {
        return this.digitalTemplateParam;
    }

    public SendCardSmsRequest setFallbackType(String fallbackType) {
        this.fallbackType = fallbackType;
        return this;
    }
    public String getFallbackType() {
        return this.fallbackType;
    }

    public SendCardSmsRequest setOutId(String outId) {
        this.outId = outId;
        return this;
    }
    public String getOutId() {
        return this.outId;
    }

    public SendCardSmsRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

    public SendCardSmsRequest setSmsTemplateCode(String smsTemplateCode) {
        this.smsTemplateCode = smsTemplateCode;
        return this;
    }
    public String getSmsTemplateCode() {
        return this.smsTemplateCode;
    }

    public SendCardSmsRequest setSmsTemplateParam(String smsTemplateParam) {
        this.smsTemplateParam = smsTemplateParam;
        return this;
    }
    public String getSmsTemplateParam() {
        return this.smsTemplateParam;
    }

    public SendCardSmsRequest setSmsUpExtendCode(String smsUpExtendCode) {
        this.smsUpExtendCode = smsUpExtendCode;
        return this;
    }
    public String getSmsUpExtendCode() {
        return this.smsUpExtendCode;
    }

    public SendCardSmsRequest setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
        return this;
    }
    public String getTemplateCode() {
        return this.templateCode;
    }

    public SendCardSmsRequest setTemplateParam(String templateParam) {
        this.templateParam = templateParam;
        return this;
    }
    public String getTemplateParam() {
        return this.templateParam;
    }

    public static class SendCardSmsRequestCardObjects extends TeaModel {
        /**
         * <p>The redirect URL when rendering fails.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://alibaba.com">https://alibaba.com</a></p>
         */
        @NameInMap("customUrl")
        public String customUrl;

        /**
         * <p>The dynamic parameters. Dynamic parameter variables do not require ${}.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;param3&quot;:&quot;John3&quot;,&quot;param1&quot;:&quot;John&quot;,&quot;param2&quot;:&quot;John2&quot;}</p>
         */
        @NameInMap("dyncParams")
        public String dyncParams;

        /**
         * <p>The phone number that receives the card short message.</p>
         * 
         * <strong>example:</strong>
         * <p>1390000****</p>
         */
        @NameInMap("mobile")
        public String mobile;

        public static SendCardSmsRequestCardObjects build(java.util.Map<String, ?> map) throws Exception {
            SendCardSmsRequestCardObjects self = new SendCardSmsRequestCardObjects();
            return TeaModel.build(map, self);
        }

        public SendCardSmsRequestCardObjects setCustomUrl(String customUrl) {
            this.customUrl = customUrl;
            return this;
        }
        public String getCustomUrl() {
            return this.customUrl;
        }

        public SendCardSmsRequestCardObjects setDyncParams(String dyncParams) {
            this.dyncParams = dyncParams;
            return this;
        }
        public String getDyncParams() {
            return this.dyncParams;
        }

        public SendCardSmsRequestCardObjects setMobile(String mobile) {
            this.mobile = mobile;
            return this;
        }
        public String getMobile() {
            return this.mobile;
        }

    }

}
