// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class BatchSendMailRequest extends TeaModel {
    /**
     * <p>The sender address configured in the console.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="mailto:test@example.com">test@example.com</a></p>
     */
    @NameInMap("AccountName")
    public String accountName;

    /**
     * <p>Valid values:</p>
     * <ul>
     * <li>0: Random account.</li>
     * <li>1: Sender address.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("AddressType")
    public Integer addressType;

    /**
     * <p>Specifies whether to enable data tracking. Valid values:</p>
     * <ul>
     * <li>1: Enabled.</li>
     * <li>0: Disabled. This is the default value.</li>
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
     * <li><p>true: Enables domain-level authentication.</p>
     * </li>
     * <li><p>false: Disables domain-level authentication.</p>
     * </li>
     * </ul>
     * <p>This parameter is used only for domain-level authentication. Ignore this parameter for sender address-level authentication.</p>
     * <ol>
     * <li><p>Create the address <a href="mailto:domain-auth-created-by-system@example.com">domain-auth-created-by-system@example.com</a> in the console. Keep the prefix before @ fixed and use your own domain name as the suffix.</p>
     * </li>
     * <li></li>
     * </ol>
     * <p><strong>API scenario</strong></p>
     * <p>If AccountName is set to the domain name, the recipient sees <a href="mailto:domain-auth-created-by-system@example.com">domain-auth-created-by-system@example.com</a> as the sender.</p>
     * <p>If AccountName is set to a custom sender address of the domain name, the recipient sees the custom sender address as the sender.</p>
     * <p><strong>SMTP scenario</strong></p>
     * <p>a. Call the ModifyPWByDomain operation to set the domain name password.</p>
     * <p>b. Use the domain name and the set password for authentication. Pass a custom address, such as <a href="mailto:user@example.com">user@example.com</a>, as the actual sender in the mailfrom parameter. The recipient sees <a href="mailto:user@example.com">user@example.com</a> as the sender.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("DomainAuth")
    public Boolean domainAuth;

    /**
     * <p>The email header settings.</p>
     * <p>Both standard and non-standard fields must comply with the syntax requirements for headers in the standard. For API email sending, you can pass up to 10 headers through the headers field. Headers that exceed the limit are ignored. SMTP has no limit.</p>
     * <ol>
     * <li>Standard fields</li>
     * </ol>
     * <p>Message-ID, List-Unsubscribe, and List-Unsubscribe-Post.</p>
     * <p>Standard fields overwrite the original values in the email header.</p>
     * <ol start="2">
     * <li>Non-standard fields</li>
     * </ol>
     * <p>Case-insensitive.</p>
     * <p>a. Starts with X-User-: Not pushed to EventBridge (EB) or Message Service (MNS). This is required only for the API. SMTP allows any custom prefix.</p>
     * <p>b. Starts with X-User-Notify-: Pushed to EB and MNS. Supported by both the API and SMTP.</p>
     * <p>When pushed to EB or MNS, the header field includes these fields.</p>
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
     * <p>The ID of the independent IP address pool. Users who have purchased independent IP addresses can use this parameter to specify the outbound IP address for this email sending.</p>
     * 
     * <strong>example:</strong>
     * <p>e4xxxxxe-4xx0-4xx3-8xxa-74cxxxxx1cef</p>
     */
    @NameInMap("IpPoolId")
    public String ipPoolId;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The recipient list. The number of recipients cannot exceed 100. This parameter and ReceiversName are mutually exclusive. If both Receivers and ReceiversName are specified, ReceiversName takes precedence. Example: [{&quot;To&quot;:[&quot;<a href="mailto:Jackie@example.com">Jackie@example.com</a>&quot;],&quot;TemplateData&quot;:{&quot;UserName&quot;:&quot;Jackie&quot;}},{&quot;To&quot;:[&quot;<a href="mailto:Tom@example.com">Tom@example.com</a>&quot;],&quot;TemplateData&quot;:{&quot;UserName&quot;:&quot;Tom&quot;}}]</p>
     */
    @NameInMap("Receivers")
    public java.util.List<BatchSendMailRequestReceivers> receivers;

    /**
     * <p>The name of the pre-created recipient list to which recipients have been uploaded.</p>
     * <p>Note:</p>
     * <p>The number of recipients in the list must not exceed the remaining daily quota. Otherwise, the email sending fails.</p>
     * <p>The recipient list must not be deleted for at least 10 minutes after the task is triggered. Otherwise, the email sending may fail.</p>
     * 
     * <strong>example:</strong>
     * <p>test2</p>
     */
    @NameInMap("ReceiversName")
    public String receiversName;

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
     * <p>Xiaohong</p>
     */
    @NameInMap("ReplyAddressAlias")
    public String replyAddressAlias;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The name of the email tag.</p>
     * 
     * <strong>example:</strong>
     * <p>test3</p>
     */
    @NameInMap("TagName")
    public String tagName;

    /**
     * <p>The custom email content. You can directly specify the content to send without creating a template in advance. This parameter and TemplateName are mutually exclusive. If both TemplateContent and TemplateName are specified, TemplateName takes precedence.</p>
     */
    @NameInMap("TemplateContent")
    public BatchSendMailRequestTemplateContent templateContent;

    /**
     * <p>The name of the pre-created and approved template.</p>
     * 
     * <strong>example:</strong>
     * <p>test1</p>
     */
    @NameInMap("TemplateName")
    public String templateName;

    /**
     * <p>The filtering level. For more information, see <a href="https://help.aliyun.com/document_detail/2689048.html">Unsubscribe link generation and filtering mechanism</a>. Valid values:</p>
     * <ul>
     * <li>disabled: Does not filter.</li>
     * <li>default: Uses the default policy. Bulk addresses are filtered at the sender address level.</li>
     * <li>mailfrom: Filtered at the sender address level.</li>
     * <li>mailfrom_domain: Filtered at the sender domain name level.</li>
     * <li>edm_id: Filtered at the account level.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>mailfrom_domain</p>
     */
    @NameInMap("UnSubscribeFilterLevel")
    public String unSubscribeFilterLevel;

    /**
     * <p>The type of the generated unsubscribe link. For more information, see <a href="https://help.aliyun.com/document_detail/2689048.html">Unsubscribe link generation and filtering mechanism</a>. Valid values:</p>
     * <ul>
     * <li>disabled: Does not generate an unsubscribe link.</li>
     * <li>default: Uses the default policy. An unsubscribe link is generated when a bulk sender address sends emails to specific domain names, such as those containing the keywords &quot;gmail&quot;, &quot;yahoo&quot;, &quot;google&quot;, &quot;aol.com&quot;, &quot;hotmail&quot;, &quot;outlook&quot;, and &quot;ymail.com&quot;. The display language is automatically identified based on the recipient&quot;s browser settings.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("UnSubscribeLinkType")
    public String unSubscribeLinkType;

    public static BatchSendMailRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchSendMailRequest self = new BatchSendMailRequest();
        return TeaModel.build(map, self);
    }

    public BatchSendMailRequest setAccountName(String accountName) {
        this.accountName = accountName;
        return this;
    }
    public String getAccountName() {
        return this.accountName;
    }

    public BatchSendMailRequest setAddressType(Integer addressType) {
        this.addressType = addressType;
        return this;
    }
    public Integer getAddressType() {
        return this.addressType;
    }

    public BatchSendMailRequest setClickTrace(String clickTrace) {
        this.clickTrace = clickTrace;
        return this;
    }
    public String getClickTrace() {
        return this.clickTrace;
    }

    public BatchSendMailRequest setDomainAuth(Boolean domainAuth) {
        this.domainAuth = domainAuth;
        return this;
    }
    public Boolean getDomainAuth() {
        return this.domainAuth;
    }

    public BatchSendMailRequest setHeaders(String headers) {
        this.headers = headers;
        return this;
    }
    public String getHeaders() {
        return this.headers;
    }

    public BatchSendMailRequest setIpPoolId(String ipPoolId) {
        this.ipPoolId = ipPoolId;
        return this;
    }
    public String getIpPoolId() {
        return this.ipPoolId;
    }

    public BatchSendMailRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public BatchSendMailRequest setReceivers(java.util.List<BatchSendMailRequestReceivers> receivers) {
        this.receivers = receivers;
        return this;
    }
    public java.util.List<BatchSendMailRequestReceivers> getReceivers() {
        return this.receivers;
    }

    public BatchSendMailRequest setReceiversName(String receiversName) {
        this.receiversName = receiversName;
        return this;
    }
    public String getReceiversName() {
        return this.receiversName;
    }

    public BatchSendMailRequest setReplyAddress(String replyAddress) {
        this.replyAddress = replyAddress;
        return this;
    }
    public String getReplyAddress() {
        return this.replyAddress;
    }

    public BatchSendMailRequest setReplyAddressAlias(String replyAddressAlias) {
        this.replyAddressAlias = replyAddressAlias;
        return this;
    }
    public String getReplyAddressAlias() {
        return this.replyAddressAlias;
    }

    public BatchSendMailRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public BatchSendMailRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public BatchSendMailRequest setTagName(String tagName) {
        this.tagName = tagName;
        return this;
    }
    public String getTagName() {
        return this.tagName;
    }

    public BatchSendMailRequest setTemplateContent(BatchSendMailRequestTemplateContent templateContent) {
        this.templateContent = templateContent;
        return this;
    }
    public BatchSendMailRequestTemplateContent getTemplateContent() {
        return this.templateContent;
    }

    public BatchSendMailRequest setTemplateName(String templateName) {
        this.templateName = templateName;
        return this;
    }
    public String getTemplateName() {
        return this.templateName;
    }

    public BatchSendMailRequest setUnSubscribeFilterLevel(String unSubscribeFilterLevel) {
        this.unSubscribeFilterLevel = unSubscribeFilterLevel;
        return this;
    }
    public String getUnSubscribeFilterLevel() {
        return this.unSubscribeFilterLevel;
    }

    public BatchSendMailRequest setUnSubscribeLinkType(String unSubscribeLinkType) {
        this.unSubscribeLinkType = unSubscribeLinkType;
        return this;
    }
    public String getUnSubscribeLinkType() {
        return this.unSubscribeLinkType;
    }

    public static class BatchSendMailRequestReceivers extends TeaModel {
        /**
         * <p>The email template parameters, which are of the JSON map data type.</p>
         */
        @NameInMap("TemplateData")
        public java.util.Map<String, String> templateData;

        /**
         * <p>The recipient list, which is an array.</p>
         */
        @NameInMap("To")
        public java.util.List<String> to;

        public static BatchSendMailRequestReceivers build(java.util.Map<String, ?> map) throws Exception {
            BatchSendMailRequestReceivers self = new BatchSendMailRequestReceivers();
            return TeaModel.build(map, self);
        }

        public BatchSendMailRequestReceivers setTemplateData(java.util.Map<String, String> templateData) {
            this.templateData = templateData;
            return this;
        }
        public java.util.Map<String, String> getTemplateData() {
            return this.templateData;
        }

        public BatchSendMailRequestReceivers setTo(java.util.List<String> to) {
            this.to = to;
            return this;
        }
        public java.util.List<String> getTo() {
            return this.to;
        }

    }

    public static class BatchSendMailRequestTemplateContent extends TeaModel {
        /**
         * <p>The display name of the sender.</p>
         * 
         * <strong>example:</strong>
         * <p>Jackie</p>
         */
        @NameInMap("Alias")
        public String alias;

        /**
         * <p>The HTML body of the email. Note: HtmlBody and TextBody are for different types of email content. You must specify one of them. The new SDK limits the Body parameter to approximately 8 MB (Java 1.4.0 and later, Python 3 1.4.0 and later, PHP 1.4.0 and later).</p>
         * 
         * <strong>example:</strong>
         * <h1>10% off storewide, today only</h1>
         */
        @NameInMap("HtmlBody")
        public String htmlBody;

        /**
         * <p>The subject of the email.</p>
         * 
         * <strong>example:</strong>
         * <p>Black Friday, exclusive discounts are here</p>
         */
        @NameInMap("Subject")
        public String subject;

        /**
         * <p>The text body of the email. Note: HtmlBody and TextBody are for different types of email content. You must specify one of them. The new SDK limits the Body parameter to approximately 8 MB (Java 1.4.0 and later, Python 3 1.4.0 and later, PHP 1.4.0 and later).</p>
         * 
         * <strong>example:</strong>
         * <p>10% off storewide, today only</p>
         */
        @NameInMap("TextBody")
        public String textBody;

        public static BatchSendMailRequestTemplateContent build(java.util.Map<String, ?> map) throws Exception {
            BatchSendMailRequestTemplateContent self = new BatchSendMailRequestTemplateContent();
            return TeaModel.build(map, self);
        }

        public BatchSendMailRequestTemplateContent setAlias(String alias) {
            this.alias = alias;
            return this;
        }
        public String getAlias() {
            return this.alias;
        }

        public BatchSendMailRequestTemplateContent setHtmlBody(String htmlBody) {
            this.htmlBody = htmlBody;
            return this;
        }
        public String getHtmlBody() {
            return this.htmlBody;
        }

        public BatchSendMailRequestTemplateContent setSubject(String subject) {
            this.subject = subject;
            return this;
        }
        public String getSubject() {
            return this.subject;
        }

        public BatchSendMailRequestTemplateContent setTextBody(String textBody) {
            this.textBody = textBody;
            return this;
        }
        public String getTextBody() {
            return this.textBody;
        }

    }

}
