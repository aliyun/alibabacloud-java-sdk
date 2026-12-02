// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class GetCardSmsLinkRequest extends TeaModel {
    /**
     * <p>The encoding type of the short link for the card message. Valid values:</p>
     * <ul>
     * <li>1: mass messaging</li>
     * <li>2: personalized messaging</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("CardCodeType")
    public Integer cardCodeType;

    /**
     * <p>The type of the short link for the card message. Valid values:</p>
     * <ul>
     * <li>1: standard generated short code</li>
     * <li>2: custom generated short code</li>
     * </ul>
     * <blockquote>
     * <p>If <strong>CardLinkType</strong> is not specified, the default value is the standard generated short code. To generate a custom short code, contact Alibaba Cloud operations personnel for registration.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CardLinkType")
    public Integer cardLinkType;

    /**
     * <p>The code of the card message template. Select an approved card message template code on the <a href="https://dysms.console.aliyun.com/domestic/card">Card Messages &gt; Template Management</a> page in the console.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>CARD_SMS_****</p>
     */
    @NameInMap("CardTemplateCode")
    public String cardTemplateCode;

    /**
     * <p>The dynamic parameters of the card message.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;customUrl&quot;:&quot;<a href="https://alibaba.com%22,%22dyncParams">https://alibaba.com&quot;,&quot;dyncParams</a>&quot;: &quot;{&quot;dynamicParamKey&quot;:&quot;dynamicParamValue&quot;}&quot;},{&quot;customUrl&quot;:&quot;<a href="https://alibaba.com%22,%22dyncParams">https://alibaba.com&quot;,&quot;dyncParams</a>&quot;: &quot;{&quot;dynamicParamKey&quot;:&quot;dynamicParamValue&quot;}&quot;}]</p>
     */
    @NameInMap("CardTemplateParamJson")
    public String cardTemplateParamJson;

    /**
     * <p>The custom short code. The length must be 4 to 8 characters and can contain only digits and letters.</p>
     * <blockquote>
     * <p>This parameter is required when the generation type is custom generated short code.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>abCde</p>
     */
    @NameInMap("CustomShortCodeJson")
    public String customShortCodeJson;

    /**
     * <p>The short link domain name assigned to the sending account, which must be registered in advance.</p>
     * <blockquote>
     * <ul>
     * <li>When <strong>CardLinkType</strong> is set to <strong>2</strong>, the <strong>Domain</strong> parameter is required.</li>
     * <li>If the <strong>Domain</strong> parameter is not specified, the system default domain name is used. The length cannot exceed 100 characters.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>xxx.com</p>
     */
    @NameInMap("Domain")
    public String domain;

    /**
     * <p>The extended field for the external ID.</p>
     * 
     * <strong>example:</strong>
     * <p>BC20220608102511660860762****</p>
     */
    @NameInMap("OutId")
    public String outId;

    /**
     * <p>The mobile phone number, user ID, or internal system identifier.</p>
     * <blockquote>
     * <ul>
     * <li>A maximum of 10,000 mobile phone numbers are supported.</li>
     * <li>You can also use a custom identifier, which cannot exceed 60 characters in length.</li>
     * <li>For OPPO templates, you can apply for a maximum of 10 at a time.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[&quot;1390000****
     * &quot;,&quot;1370000****
     * &quot;]</p>
     */
    @NameInMap("PhoneNumberJson")
    public String phoneNumberJson;

    /**
     * <p>The name of the text message signature.
     * You can view the signature name in the <strong>Signature Name</strong> column on the <a href="https://dysms.console.aliyun.com/domestic/text/sign">Domestic Messages &gt; Signature Management</a> tab in the console. You can also call the <a href="https://www.alibabacloud.com/help/en/sms/developer-reference/api-dysmsapi-2017-05-25-querysmssignlist">QuerySmsSignList</a> operation to query the text message signature name.</p>
     * <blockquote>
     * <p>The signature must be added and approved. The number of signatures must be the same as the number of mobile phone numbers, and the signatures must correspond to the mobile phone numbers one by one.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;Alibaba Cloud&quot;, &quot;Alibaba Cloud 2&quot;]</p>
     */
    @NameInMap("SignNameJson")
    public String signNameJson;

    public static GetCardSmsLinkRequest build(java.util.Map<String, ?> map) throws Exception {
        GetCardSmsLinkRequest self = new GetCardSmsLinkRequest();
        return TeaModel.build(map, self);
    }

    public GetCardSmsLinkRequest setCardCodeType(Integer cardCodeType) {
        this.cardCodeType = cardCodeType;
        return this;
    }
    public Integer getCardCodeType() {
        return this.cardCodeType;
    }

    public GetCardSmsLinkRequest setCardLinkType(Integer cardLinkType) {
        this.cardLinkType = cardLinkType;
        return this;
    }
    public Integer getCardLinkType() {
        return this.cardLinkType;
    }

    public GetCardSmsLinkRequest setCardTemplateCode(String cardTemplateCode) {
        this.cardTemplateCode = cardTemplateCode;
        return this;
    }
    public String getCardTemplateCode() {
        return this.cardTemplateCode;
    }

    public GetCardSmsLinkRequest setCardTemplateParamJson(String cardTemplateParamJson) {
        this.cardTemplateParamJson = cardTemplateParamJson;
        return this;
    }
    public String getCardTemplateParamJson() {
        return this.cardTemplateParamJson;
    }

    public GetCardSmsLinkRequest setCustomShortCodeJson(String customShortCodeJson) {
        this.customShortCodeJson = customShortCodeJson;
        return this;
    }
    public String getCustomShortCodeJson() {
        return this.customShortCodeJson;
    }

    public GetCardSmsLinkRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public GetCardSmsLinkRequest setOutId(String outId) {
        this.outId = outId;
        return this;
    }
    public String getOutId() {
        return this.outId;
    }

    public GetCardSmsLinkRequest setPhoneNumberJson(String phoneNumberJson) {
        this.phoneNumberJson = phoneNumberJson;
        return this;
    }
    public String getPhoneNumberJson() {
        return this.phoneNumberJson;
    }

    public GetCardSmsLinkRequest setSignNameJson(String signNameJson) {
        this.signNameJson = signNameJson;
        return this;
    }
    public String getSignNameJson() {
        return this.signNameJson;
    }

}
