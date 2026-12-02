// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class SendBatchCardSmsRequest extends TeaModel {
    /**
     * <p>The code of the card message template. On the <strong>Card Message</strong> <a href="https://dysms.console.aliyun.com/domestic/card">Template Management</a> page in the console, select a card message template code that has <strong>passed the review</strong>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>CARD_SMS_3**5</p>
     */
    @NameInMap("CardTemplateCode")
    public String cardTemplateCode;

    /**
     * <p>The actual values of the variables in the card message template. This parameter is required when the <strong>CardTemplateCode</strong> card message template contains variables.</p>
     * <blockquote>
     * <p>If the JSON contains line breaks, process them according to the standard JSON protocol.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;customurl&quot;:&quot;<a href="http://www.alibaba.com%22,%22dyncParams%22:%22%7B%22a%22:%22hello%22,%22b%22:%22world%22%7D%22%7D%5D">http://www.alibaba.com&quot;,&quot;dyncParams&quot;:&quot;{&quot;a&quot;:&quot;hello&quot;,&quot;b&quot;:&quot;world&quot;}&quot;}]</a></p>
     */
    @NameInMap("CardTemplateParamJson")
    public String cardTemplateParamJson;

    /**
     * <p>The code of the fallback digital message template. This parameter is required when <strong>FallbackType</strong> is set to <strong>DIGITALSMS</strong> for fallback to digital messages.</p>
     * <p>You can view the digital message template list on the <strong>Domestic Digital Message</strong> <a href="https://dysms.console.aliyun.com/domestic/digit">Template Management</a> page in the console.</p>
     * <blockquote>
     * <p>The template must be added and approved.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>DIGITAL_SMS_23408****</p>
     */
    @NameInMap("DigitalTemplateCode")
    public String digitalTemplateCode;

    /**
     * <p>The actual values of the variables in the digital message template. This parameter is required when the <strong>DigitalTemplateCode</strong> fallback digital message template contains variables.</p>
     * <blockquote>
     * <p>If the JSON contains line breaks, process them according to the standard JSON protocol.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;a&quot;:1,&quot;b&quot;:2},{&quot;a&quot;:9,&quot;b&quot;:8}]</p>
     */
    @NameInMap("DigitalTemplateParamJson")
    public String digitalTemplateParamJson;

    /**
     * <p>The fallback type. Valid values:</p>
     * <ul>
     * <li><strong>SMS</strong>: Falls back to text messages for phone numbers that do not support card messages.</li>
     * <li><strong>DIGITALSMS</strong>: Falls back to digital messages for phone numbers that do not support card messages.</li>
     * <li><strong>NONE</strong>: No fallback is required.</li>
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
     * <p>16545681783595370</p>
     */
    @NameInMap("OutId")
    public String outId;

    /**
     * <p>The phone numbers to receive the messages.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;1390000****&quot;,&quot;1370000****&quot;]</p>
     */
    @NameInMap("PhoneNumberJson")
    public String phoneNumberJson;

    /**
     * <p>The signature names for the messages.
     * You can call the <a href="https://help.aliyun.com/document_detail/419282.html">QuerySmsSignList</a> operation to query signatures applied for under the current account, or view the signature list in the <a href="https://dysms.console.aliyun.com/domestic/text/sign">SMS Service console</a>.</p>
     * <blockquote>
     * <p>The signatures must be added and approved. The number of signatures must be the same as the number of phone numbers, and they must correspond one-to-one.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;Alibaba Cloud&quot;,&quot;Alibaba&quot;]</p>
     */
    @NameInMap("SignNameJson")
    public String signNameJson;

    /**
     * <p>The code of the fallback text message template. This parameter is required when <strong>FallbackType</strong> is set to <strong>SMS</strong> for fallback to text messages.</p>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/419288.html">QuerySmsTemplateList</a> operation to query templates applied for under the current account, or view the template list in the <a href="https://dysms.console.aliyun.com/domestic/text/template">SMS Service console</a>.</p>
     * <blockquote>
     * <p>The template must be added and approved.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>SMS_23425****</p>
     */
    @NameInMap("SmsTemplateCode")
    public String smsTemplateCode;

    /**
     * <p>The actual values of the variables in the text message template. This parameter is required when the <strong>SmsTemplateCode</strong> fallback text message template contains variables.</p>
     * <blockquote>
     * <p>If the JSON contains line breaks, process them according to the standard JSON protocol.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;a&quot;:1,&quot;b&quot;:2},{&quot;a&quot;:9,&quot;b&quot;:8}]</p>
     */
    @NameInMap("SmsTemplateParamJson")
    public String smsTemplateParamJson;

    /**
     * <p>The upstream message extension code.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;6&quot;,&quot;6&quot;]</p>
     */
    @NameInMap("SmsUpExtendCodeJson")
    public String smsUpExtendCodeJson;

    /**
     * <p>The code of the custom content template.</p>
     * <p>The custom content is sent to the terminal in the format of the selected text message template plus the card parsing link. Log on to the <a href="https://dysms.console.aliyun.com/overview">SMS Service console</a>, select <strong>Domestic Messages</strong> or <strong>International/Hong Kong, Macao, and Taiwan Messages</strong>, and view the <strong>Template CODE</strong> on the <strong>Template Management</strong> page.</p>
     * <blockquote>
     * <ul>
     * <li>The template must be added and approved. When sending international/Hong Kong, Macao, and Taiwan messages, use the corresponding international message template.</li>
     * <li>For example, if the selected text message template content is: You have a message to view, and the card parsing link is: <code>1*.cn/2**d</code>, the final delivered content is: <code>You have a message to view 1*.cn/2**d</code>. Test and control the character count before sending.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>SMS_20375****</p>
     */
    @NameInMap("TemplateCode")
    public String templateCode;

    /**
     * <p>The actual values of the variables in the custom content template. This parameter is required when the <strong>TemplateCode</strong> contains a message template with variables.</p>
     * <blockquote>
     * <ul>
     * <li>If the JSON contains line breaks, process them according to the standard JSON protocol.</li>
     * <li>The number of template variable values must be the same as the number of phone numbers and signatures, and they must correspond one-to-one. This indicates that the message with the corresponding signature is sent to the specified phone number, and the variables in the message template are replaced with the corresponding values.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;name&quot;:&quot;TemplateParamJson&quot;},{&quot;name&quot;:&quot;TemplateParamJson&quot;}]</p>
     */
    @NameInMap("TemplateParamJson")
    public String templateParamJson;

    public static SendBatchCardSmsRequest build(java.util.Map<String, ?> map) throws Exception {
        SendBatchCardSmsRequest self = new SendBatchCardSmsRequest();
        return TeaModel.build(map, self);
    }

    public SendBatchCardSmsRequest setCardTemplateCode(String cardTemplateCode) {
        this.cardTemplateCode = cardTemplateCode;
        return this;
    }
    public String getCardTemplateCode() {
        return this.cardTemplateCode;
    }

    public SendBatchCardSmsRequest setCardTemplateParamJson(String cardTemplateParamJson) {
        this.cardTemplateParamJson = cardTemplateParamJson;
        return this;
    }
    public String getCardTemplateParamJson() {
        return this.cardTemplateParamJson;
    }

    public SendBatchCardSmsRequest setDigitalTemplateCode(String digitalTemplateCode) {
        this.digitalTemplateCode = digitalTemplateCode;
        return this;
    }
    public String getDigitalTemplateCode() {
        return this.digitalTemplateCode;
    }

    public SendBatchCardSmsRequest setDigitalTemplateParamJson(String digitalTemplateParamJson) {
        this.digitalTemplateParamJson = digitalTemplateParamJson;
        return this;
    }
    public String getDigitalTemplateParamJson() {
        return this.digitalTemplateParamJson;
    }

    public SendBatchCardSmsRequest setFallbackType(String fallbackType) {
        this.fallbackType = fallbackType;
        return this;
    }
    public String getFallbackType() {
        return this.fallbackType;
    }

    public SendBatchCardSmsRequest setOutId(String outId) {
        this.outId = outId;
        return this;
    }
    public String getOutId() {
        return this.outId;
    }

    public SendBatchCardSmsRequest setPhoneNumberJson(String phoneNumberJson) {
        this.phoneNumberJson = phoneNumberJson;
        return this;
    }
    public String getPhoneNumberJson() {
        return this.phoneNumberJson;
    }

    public SendBatchCardSmsRequest setSignNameJson(String signNameJson) {
        this.signNameJson = signNameJson;
        return this;
    }
    public String getSignNameJson() {
        return this.signNameJson;
    }

    public SendBatchCardSmsRequest setSmsTemplateCode(String smsTemplateCode) {
        this.smsTemplateCode = smsTemplateCode;
        return this;
    }
    public String getSmsTemplateCode() {
        return this.smsTemplateCode;
    }

    public SendBatchCardSmsRequest setSmsTemplateParamJson(String smsTemplateParamJson) {
        this.smsTemplateParamJson = smsTemplateParamJson;
        return this;
    }
    public String getSmsTemplateParamJson() {
        return this.smsTemplateParamJson;
    }

    public SendBatchCardSmsRequest setSmsUpExtendCodeJson(String smsUpExtendCodeJson) {
        this.smsUpExtendCodeJson = smsUpExtendCodeJson;
        return this;
    }
    public String getSmsUpExtendCodeJson() {
        return this.smsUpExtendCodeJson;
    }

    public SendBatchCardSmsRequest setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
        return this;
    }
    public String getTemplateCode() {
        return this.templateCode;
    }

    public SendBatchCardSmsRequest setTemplateParamJson(String templateParamJson) {
        this.templateParamJson = templateParamJson;
        return this;
    }
    public String getTemplateParamJson() {
        return this.templateParamJson;
    }

}
