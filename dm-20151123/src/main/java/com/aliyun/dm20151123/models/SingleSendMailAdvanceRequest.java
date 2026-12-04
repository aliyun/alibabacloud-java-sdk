// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class SingleSendMailAdvanceRequest extends TeaModel {
    /**
     * <p>The sender address configured in the console.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test***@example.net</p>
     */
    @NameInMap("AccountName")
    public String accountName;

    /**
     * <p>The address type. Valid values:</p>
     * <ul>
     * <li>0: random account</li>
     * <li>1: sender address</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("AddressType")
    public Integer addressType;

    /**
     * <p>Supported only by the new SDK version. OpenAPI and signature mechanisms are not supported. For more information, see <a href="https://help.aliyun.com/document_detail/2937843.html">How do I send emails with attachments by using the SDK?</a>.</p>
     */
    @NameInMap("Attachments")
    public java.util.List<SingleSendMailAdvanceRequestAttachments> attachments;

    /**
     * <ul>
     * <li>The list of blind carbon copy (BCC) recipients for the email.</li>
     * <li>The system sends a copy with the same content as the main email to each BCC address. The BCC information is invisible to all recipients, including ToAddress and BccAddress.</li>
     * <li>To protect the privacy of BCC recipients, email tracking features are disabled by default for emails sent to BCC recipients. This means that the system does not record behavioral data such as open rates and click-through rates for BCC emails. However, the billing for the sending volume, sending details, and sending status statistics are the same as those for normal emails.</li>
     * <li>You can specify up to two BCC recipients for each sending task.</li>
     * </ul>
     * <p>Note: The SingleSendMail operation does not have a Cc field. If you need to use CC, use the SMTP sending method.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="mailto:1@example.com">1@example.com</a>,<a href="mailto:2@example.com">2@example.com</a></p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("BccAddress")
    public String bccAddress;

    /**
     * <p>Specifies whether to enable the data tracking feature. Valid values:</p>
     * <ul>
     * <li>1: Enables the data tracking feature.</li>
     * <li>0: Disables the data tracking feature. This is the default value.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("ClickTrace")
    public String clickTrace;

    /**
     * <p>Specifies whether to enable domain-level authentication. Valid values:</p>
     * <ul>
     * <li>true</li>
     * <li>false</li>
     * </ul>
     * <p>This parameter is used only for domain-level authentication. Ignore this parameter for sender address-level authentication.</p>
     * <ol>
     * <li><p>Create the <a href="mailto:domain-auth-created-by-system@example.com">domain-auth-created-by-system@example.com</a> address in the console. Keep the prefix before @ fixed and use your own domain name as the suffix.</p>
     * </li>
     * <li></li>
     * </ol>
     * <p><strong>API scenario</strong></p>
     * <p>Set AccountName to the custom sender address of the domain name. The recipient sees the custom sender address as the sender.</p>
     * <p><strong>SMTP scenario</strong></p>
     * <p>a. Call the ModifyPWByDomain operation to set the domain name password.</p>
     * <p>b. Use the domain name and the set password for authentication. Pass the custom address, such as <a href="mailto:user@example.com">user@example.com</a>, as the actual sender mailfrom. The recipient sees <a href="mailto:user@example.com">user@example.com</a> as the sender.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("DomainAuth")
    public Boolean domainAuth;

    /**
     * <p>The sender alias. The alias must be less than 15 characters in length.</p>
     * <p>For example, if the sender alias is set to &quot;Jane&quot; and the sender address is test***@example.net, the recipient sees the sender address as &quot;Jane&quot; test***@example.net.</p>
     * 
     * <strong>example:</strong>
     * <p>Jane</p>
     */
    @NameInMap("FromAlias")
    public String fromAlias;

    /**
     * <p>The email header settings.</p>
     * <p>Both standard and non-standard fields must comply with the syntax requirements for headers in the standard. You can pass up to 10 headers through the headers field when sending emails by calling API operations. Headers that exceed the limit are ignored. SMTP has no limit.</p>
     * <ol>
     * <li><p>Standard fields: Message-ID, List-Unsubscribe, and List-Unsubscribe-Post. Standard fields overwrite the original values in the email header.</p>
     * </li>
     * <li><p>Non-standard fields: case-insensitive.
     * a. Fields that start with X-User-: not pushed to EventBridge (EB) or Message Service (MNS). This is required only for API operations. SMTP allows any custom fields.
     * b. Fields that start with X-User-Notify-: pushed to EB and MNS. Supported by both API operations and SMTP.</p>
     * </li>
     * </ol>
     * <p>When pushed to EB or MNS, the header field contains these fields.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *       &quot;Message-ID&quot;: &quot;<a href="mailto:d52ce63e-a0d5-4f95-b6a9-e1256a44f5fb@example.net">d52ce63e-a0d5-4f95-b6a9-e1256a44f5fb@example.net</a>&quot;,
     *       &quot;X-User-UID1&quot;: &quot;UID-1-000001&quot;,
     *       &quot;X-User-UID2&quot;: &quot;UID-2-000001&quot;,
     *       &quot;X-User-Notify-UID1&quot;: &quot;UID-3-000001&quot;,
     *       &quot;X-User-Notify-UID2&quot;: &quot;UID-4-000001&quot;</p>
     * <p>}</p>
     */
    @NameInMap("Headers")
    public String headers;

    /**
     * <p>The HTML body of the email.
     * Note:</p>
     * <ol>
     * <li>If TemplateId is specified, this parameter is optional. If both are specified, the template body is used.</li>
     * <li>If TemplateId is not specified, you must specify either HtmlBody or TextBody based on the email content type.</li>
     * </ol>
     * <ul>
     * <li>The size limit for URL parameters is approximately 80 KB.</li>
     * <li>The size limit for body parameters in the new SDK version is approximately 8 MB. This applies to Java SDK 1.4.0 and later, Python 3 SDK 1.4.0 and later, and PHP SDK 1.4.0 and later.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>body</p>
     */
    @NameInMap("HtmlBody")
    public String htmlBody;

    /**
     * <p>The ID of the independent IP address pool. Users who have purchased independent IP addresses can use this parameter to specify the outbound IP address for the current email sending task. For more information, see <a href="https://help.aliyun.com/document_detail/2932088.html">Independent IP addresses</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>e4xxxxxe-4xx0-4xx3-8xxa-74cxxxxx1cef</p>
     */
    @NameInMap("IpPoolId")
    public String ipPoolId;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The reply-to address.</p>
     * 
     * <strong>example:</strong>
     * <p>test2***@example.net</p>
     */
    @NameInMap("ReplyAddress")
    public String replyAddress;

    /**
     * <p>The alias of the reply-to address.</p>
     * 
     * <strong>example:</strong>
     * <p>Jane</p>
     */
    @NameInMap("ReplyAddressAlias")
    public String replyAddressAlias;

    /**
     * <p>Specifies whether to enable the reply-to address configured in the console. The reply-to address must be verified. Valid values: true and false.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ReplyToAddress")
    public Boolean replyToAddress;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The subject of the email. The subject can be up to 256 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>Subject</p>
     */
    @NameInMap("Subject")
    public String subject;

    /**
     * <p>The tag created in the DirectMail console to classify sent email batches. You can use tags to query the sending status of each email batch. If the email tracking feature is enabled, a tag is required for sending emails. The tag must be 1 to 128 characters in length and can contain letters, digits, underscores (_), and hyphens (-).</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("TagName")
    public String tagName;

    /**
     * <p>The template information for sending emails.</p>
     * <p>When a template is used for sending, the values of Subject, HtmlBody, and TextBody are ignored.</p>
     */
    @NameInMap("Template")
    public SingleSendMailAdvanceRequestTemplate template;

    /**
     * <p>The text body of the email.</p>
     * <p>Note:</p>
     * <ol>
     * <li>If TemplateId is specified, this parameter is optional. If both are specified, the template body is used.</li>
     * <li>If TemplateId is not specified, you must specify either HtmlBody or TextBody based on the email content type.</li>
     * </ol>
     * <ul>
     * <li>The size limit for URL parameters is approximately 80 KB.</li>
     * <li>The size limit for body parameters in the new SDK version is approximately 8 MB. This applies to Java SDK 1.4.0 and later, Python 3 SDK 1.4.0 and later, and PHP SDK 1.4.0 and later.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>body</p>
     */
    @NameInMap("TextBody")
    public String textBody;

    /**
     * <p>The recipient addresses. You can separate multiple email addresses with commas (,). A maximum of 100 addresses are supported, including email groups.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test1***@example.net</p>
     */
    @NameInMap("ToAddress")
    public String toAddress;

    /**
     * <p>The filtering level. For more information, see <a href="https://help.aliyun.com/document_detail/2689048.html">Unsubscribe link generation and filtering mechanism</a>. Valid values:</p>
     * <ul>
     * <li>disabled: no filtering</li>
     * <li>default: uses the default policy. Batch addresses are filtered at the sender address level.</li>
     * <li>mailfrom: filtered at the sender address level</li>
     * <li>mailfrom_domain: filtered at the sender domain name level</li>
     * <li>edm_id: filtered at the account level</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>mailfrom_domain</p>
     */
    @NameInMap("UnSubscribeFilterLevel")
    public String unSubscribeFilterLevel;

    /**
     * <p>The type of the unsubscribe link. Valid values:</p>
     * <ul>
     * <li>disabled: does not generate an unsubscribe link</li>
     * <li>default: uses the default policy. An unsubscribe link is generated when a batch sender address sends emails to specific domain names, such as those containing the keywords &quot;gmail&quot;, &quot;yahoo&quot;, &quot;google&quot;, &quot;aol.com&quot;, &quot;hotmail&quot;, &quot;outlook&quot;, and &quot;ymail.com&quot;. For more information, see <a href="https://help.aliyun.com/document_detail/2689048.html">Unsubscribe link generation and filtering mechanism</a>. The display language is automatically identified based on the recipient&quot;s browser settings.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("UnSubscribeLinkType")
    public String unSubscribeLinkType;

    public static SingleSendMailAdvanceRequest build(java.util.Map<String, ?> map) throws Exception {
        SingleSendMailAdvanceRequest self = new SingleSendMailAdvanceRequest();
        return TeaModel.build(map, self);
    }

    public SingleSendMailAdvanceRequest setAccountName(String accountName) {
        this.accountName = accountName;
        return this;
    }
    public String getAccountName() {
        return this.accountName;
    }

    public SingleSendMailAdvanceRequest setAddressType(Integer addressType) {
        this.addressType = addressType;
        return this;
    }
    public Integer getAddressType() {
        return this.addressType;
    }

    public SingleSendMailAdvanceRequest setAttachments(java.util.List<SingleSendMailAdvanceRequestAttachments> attachments) {
        this.attachments = attachments;
        return this;
    }
    public java.util.List<SingleSendMailAdvanceRequestAttachments> getAttachments() {
        return this.attachments;
    }

    public SingleSendMailAdvanceRequest setBccAddress(String bccAddress) {
        this.bccAddress = bccAddress;
        return this;
    }
    public String getBccAddress() {
        return this.bccAddress;
    }

    public SingleSendMailAdvanceRequest setClickTrace(String clickTrace) {
        this.clickTrace = clickTrace;
        return this;
    }
    public String getClickTrace() {
        return this.clickTrace;
    }

    public SingleSendMailAdvanceRequest setDomainAuth(Boolean domainAuth) {
        this.domainAuth = domainAuth;
        return this;
    }
    public Boolean getDomainAuth() {
        return this.domainAuth;
    }

    public SingleSendMailAdvanceRequest setFromAlias(String fromAlias) {
        this.fromAlias = fromAlias;
        return this;
    }
    public String getFromAlias() {
        return this.fromAlias;
    }

    public SingleSendMailAdvanceRequest setHeaders(String headers) {
        this.headers = headers;
        return this;
    }
    public String getHeaders() {
        return this.headers;
    }

    public SingleSendMailAdvanceRequest setHtmlBody(String htmlBody) {
        this.htmlBody = htmlBody;
        return this;
    }
    public String getHtmlBody() {
        return this.htmlBody;
    }

    public SingleSendMailAdvanceRequest setIpPoolId(String ipPoolId) {
        this.ipPoolId = ipPoolId;
        return this;
    }
    public String getIpPoolId() {
        return this.ipPoolId;
    }

    public SingleSendMailAdvanceRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public SingleSendMailAdvanceRequest setReplyAddress(String replyAddress) {
        this.replyAddress = replyAddress;
        return this;
    }
    public String getReplyAddress() {
        return this.replyAddress;
    }

    public SingleSendMailAdvanceRequest setReplyAddressAlias(String replyAddressAlias) {
        this.replyAddressAlias = replyAddressAlias;
        return this;
    }
    public String getReplyAddressAlias() {
        return this.replyAddressAlias;
    }

    public SingleSendMailAdvanceRequest setReplyToAddress(Boolean replyToAddress) {
        this.replyToAddress = replyToAddress;
        return this;
    }
    public Boolean getReplyToAddress() {
        return this.replyToAddress;
    }

    public SingleSendMailAdvanceRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public SingleSendMailAdvanceRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public SingleSendMailAdvanceRequest setSubject(String subject) {
        this.subject = subject;
        return this;
    }
    public String getSubject() {
        return this.subject;
    }

    public SingleSendMailAdvanceRequest setTagName(String tagName) {
        this.tagName = tagName;
        return this;
    }
    public String getTagName() {
        return this.tagName;
    }

    public SingleSendMailAdvanceRequest setTemplate(SingleSendMailAdvanceRequestTemplate template) {
        this.template = template;
        return this;
    }
    public SingleSendMailAdvanceRequestTemplate getTemplate() {
        return this.template;
    }

    public SingleSendMailAdvanceRequest setTextBody(String textBody) {
        this.textBody = textBody;
        return this;
    }
    public String getTextBody() {
        return this.textBody;
    }

    public SingleSendMailAdvanceRequest setToAddress(String toAddress) {
        this.toAddress = toAddress;
        return this;
    }
    public String getToAddress() {
        return this.toAddress;
    }

    public SingleSendMailAdvanceRequest setUnSubscribeFilterLevel(String unSubscribeFilterLevel) {
        this.unSubscribeFilterLevel = unSubscribeFilterLevel;
        return this;
    }
    public String getUnSubscribeFilterLevel() {
        return this.unSubscribeFilterLevel;
    }

    public SingleSendMailAdvanceRequest setUnSubscribeLinkType(String unSubscribeLinkType) {
        this.unSubscribeLinkType = unSubscribeLinkType;
        return this;
    }
    public String getUnSubscribeLinkType() {
        return this.unSubscribeLinkType;
    }

    public static class SingleSendMailAdvanceRequestAttachments extends TeaModel {
        /**
         * <p>Supported only by the new SDK version. OpenAPI and signature mechanisms are not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>test.txt</p>
         */
        @NameInMap("AttachmentName")
        public String attachmentName;

        /**
         * <p>Supported only by the new SDK version. OpenAPI and signature mechanisms are not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>C:\Users\Downloads\test.txt</p>
         */
        @NameInMap("AttachmentUrl")
        public java.io.InputStream attachmentUrlObject;

        public static SingleSendMailAdvanceRequestAttachments build(java.util.Map<String, ?> map) throws Exception {
            SingleSendMailAdvanceRequestAttachments self = new SingleSendMailAdvanceRequestAttachments();
            return TeaModel.build(map, self);
        }

        public SingleSendMailAdvanceRequestAttachments setAttachmentName(String attachmentName) {
            this.attachmentName = attachmentName;
            return this;
        }
        public String getAttachmentName() {
            return this.attachmentName;
        }

        public SingleSendMailAdvanceRequestAttachments setAttachmentUrlObject(java.io.InputStream attachmentUrlObject) {
            this.attachmentUrlObject = attachmentUrlObject;
            return this;
        }
        public java.io.InputStream getAttachmentUrlObject() {
            return this.attachmentUrlObject;
        }

    }

    public static class SingleSendMailAdvanceRequestTemplate extends TeaModel {
        /**
         * <p>The template variables and values.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;name&quot;:&quot;Tom&quot;,&quot;age&quot;:&quot;22&quot;}</p>
         */
        @NameInMap("TemplateData")
        public java.util.Map<String, String> templateData;

        /**
         * <p>The template ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("TemplateId")
        public String templateId;

        public static SingleSendMailAdvanceRequestTemplate build(java.util.Map<String, ?> map) throws Exception {
            SingleSendMailAdvanceRequestTemplate self = new SingleSendMailAdvanceRequestTemplate();
            return TeaModel.build(map, self);
        }

        public SingleSendMailAdvanceRequestTemplate setTemplateData(java.util.Map<String, String> templateData) {
            this.templateData = templateData;
            return this;
        }
        public java.util.Map<String, String> getTemplateData() {
            return this.templateData;
        }

        public SingleSendMailAdvanceRequestTemplate setTemplateId(String templateId) {
            this.templateId = templateId;
            return this;
        }
        public String getTemplateId() {
            return this.templateId;
        }

    }

}
