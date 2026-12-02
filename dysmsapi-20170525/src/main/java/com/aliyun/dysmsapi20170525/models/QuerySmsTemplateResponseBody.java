// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class QuerySmsTemplateResponseBody extends TeaModel {
    /**
     * <p>The request status code.</p>
     * <ul>
     * <li>A value of OK indicates that the request is successful.</li>
     * <li>For other error codes, see <a href="https://help.aliyun.com/document_detail/101346.html">Error codes</a>.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The time when the SMS template was created.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-06-03 10:02:34</p>
     */
    @NameInMap("CreateDate")
    public String createDate;

    /**
     * <p>The description of the status code.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The template review remark.</p>
     * <ul>
     * <li>If the review status is <strong>Approved</strong> or <strong>Under review</strong>, Reason returns &quot;No review remark&quot;.</li>
     * <li>If the review status is <strong>Rejected</strong>, Reason returns the specific cause of the rejection.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>No review remark</p>
     */
    @NameInMap("Reason")
    public String reason;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0A974B78-02BF-4C79-ADF3-90CFBA1B55B1</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The SMS template code.</p>
     * 
     * <strong>example:</strong>
     * <p>SMS_1525****</p>
     */
    @NameInMap("TemplateCode")
    public String templateCode;

    /**
     * <p>The SMS template content.</p>
     * 
     * <strong>example:</strong>
     * <p>Dear member! Alibaba Cloud SMS wishes you a Happy New Year!</p>
     */
    @NameInMap("TemplateContent")
    public String templateContent;

    /**
     * <p>The SMS template name.</p>
     * 
     * <strong>example:</strong>
     * <p>SMS notification</p>
     */
    @NameInMap("TemplateName")
    public String templateName;

    /**
     * <p>The template review status. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Under review.</li>
     * <li><strong>1</strong>: Approved.</li>
     * <li><strong>2</strong>: Rejected. The cause of the failure is returned. Refer to <a href="https://help.aliyun.com/document_detail/65990.html">Suggestions for handling SMS review failures</a>, call the <a href="https://help.aliyun.com/document_detail/419287.html">ModifySmsTemplate</a> API operation, or modify the SMS template on the <a href="https://dysms.console.aliyun.com/domestic/text/template">Template Management</a> page.</li>
     * <li><strong>10</strong>: Review canceled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("TemplateStatus")
    public Integer templateStatus;

    /**
     * <p>The SMS type. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Verification code.</li>
     * <li><strong>1</strong>: SMS notification.</li>
     * <li><strong>2</strong>: Promotional message.</li>
     * <li><strong>3</strong>: International and Hong Kong, Macao, and Taiwan message.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TemplateType")
    public Integer templateType;

    public static QuerySmsTemplateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QuerySmsTemplateResponseBody self = new QuerySmsTemplateResponseBody();
        return TeaModel.build(map, self);
    }

    public QuerySmsTemplateResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public QuerySmsTemplateResponseBody setCreateDate(String createDate) {
        this.createDate = createDate;
        return this;
    }
    public String getCreateDate() {
        return this.createDate;
    }

    public QuerySmsTemplateResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public QuerySmsTemplateResponseBody setReason(String reason) {
        this.reason = reason;
        return this;
    }
    public String getReason() {
        return this.reason;
    }

    public QuerySmsTemplateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public QuerySmsTemplateResponseBody setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
        return this;
    }
    public String getTemplateCode() {
        return this.templateCode;
    }

    public QuerySmsTemplateResponseBody setTemplateContent(String templateContent) {
        this.templateContent = templateContent;
        return this;
    }
    public String getTemplateContent() {
        return this.templateContent;
    }

    public QuerySmsTemplateResponseBody setTemplateName(String templateName) {
        this.templateName = templateName;
        return this;
    }
    public String getTemplateName() {
        return this.templateName;
    }

    public QuerySmsTemplateResponseBody setTemplateStatus(Integer templateStatus) {
        this.templateStatus = templateStatus;
        return this;
    }
    public Integer getTemplateStatus() {
        return this.templateStatus;
    }

    public QuerySmsTemplateResponseBody setTemplateType(Integer templateType) {
        this.templateType = templateType;
        return this;
    }
    public Integer getTemplateType() {
        return this.templateType;
    }

}
