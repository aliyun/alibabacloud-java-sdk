// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class QueryRCSSendRecordsRequest extends TeaModel {
    /**
     * <p>The ID of the sending receipt (business serial number).</p>
     * 
     * <strong>example:</strong>
     * <p>1000000001</p>
     */
    @NameInMap("BizId")
    public Long bizId;

    /**
     * <p>The page number. Pages start from 1.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Long currentPage;

    /**
     * <p>The number of entries per page. Valid values: 1 to 50.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Long pageSize;

    /**
     * <p>The plaintext mobile phone number of the recipient. Exact match is used.</p>
     * 
     * <strong>example:</strong>
     * <p>13900001234</p>
     */
    @NameInMap("PhoneNumber")
    public String phoneNumber;

    /**
     * <p>The unique ID of the 5G message (RcsId). Exact match is used.</p>
     * 
     * <strong>example:</strong>
     * <p>8f3a1c2e-5b7d-4e9a-9c1f-2d3e4f5a6b7c</p>
     */
    @NameInMap("RcsId")
    public String rcsId;

    /**
     * <p>The read status. Valid values: UNKNOWN (unknown) and READ (read).</p>
     * 
     * <strong>example:</strong>
     * <p>READ</p>
     */
    @NameInMap("ReadStatus")
    public String readStatus;

    /**
     * <p>The sending status. Valid values: SENDING, SEND_SUCCESS, and SEND_FAILED.</p>
     * 
     * <strong>example:</strong>
     * <p>SEND_SUCCESS</p>
     */
    @NameInMap("SendStatus")
    public String sendStatus;

    /**
     * <p>The end time of the sending time range (inclusive). The end time cannot be earlier than the start time. A single request can span a maximum of 31 days.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-24 23:59:59</p>
     */
    @NameInMap("SendTimeEnd")
    public String sendTimeEnd;

    /**
     * <p>The start time of the sending time range (inclusive). The format is yyyy-MM-dd HH:mm:ss. You can query data from up to six months ago.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-01 00:00:00</p>
     */
    @NameInMap("SendTimeStart")
    public String sendTimeStart;

    /**
     * <p>The type of the sent message. Valid values: INPUT (proactive sending) and REPLY (reply message).</p>
     * 
     * <strong>example:</strong>
     * <p>INPUT</p>
     */
    @NameInMap("SendType")
    public String sendType;

    /**
     * <p>The name of the signature.</p>
     * 
     * <strong>example:</strong>
     * <p>[Test Signature]</p>
     */
    @NameInMap("SignName")
    public String signName;

    /**
     * <p>The code of the 5G template.</p>
     * 
     * <strong>example:</strong>
     * <p>SMS_123456789</p>
     */
    @NameInMap("TemplateCode")
    public String templateCode;

    /**
     * <p>The format of the template. Valid values: PLAIN_TEXT (plain text) and RCS (rich media).</p>
     * 
     * <strong>example:</strong>
     * <p>PLAIN_TEXT</p>
     */
    @NameInMap("TemplateFormat")
    public String templateFormat;

    public static QueryRCSSendRecordsRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryRCSSendRecordsRequest self = new QueryRCSSendRecordsRequest();
        return TeaModel.build(map, self);
    }

    public QueryRCSSendRecordsRequest setBizId(Long bizId) {
        this.bizId = bizId;
        return this;
    }
    public Long getBizId() {
        return this.bizId;
    }

    public QueryRCSSendRecordsRequest setCurrentPage(Long currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Long getCurrentPage() {
        return this.currentPage;
    }

    public QueryRCSSendRecordsRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public QueryRCSSendRecordsRequest setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        return this;
    }
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public QueryRCSSendRecordsRequest setRcsId(String rcsId) {
        this.rcsId = rcsId;
        return this;
    }
    public String getRcsId() {
        return this.rcsId;
    }

    public QueryRCSSendRecordsRequest setReadStatus(String readStatus) {
        this.readStatus = readStatus;
        return this;
    }
    public String getReadStatus() {
        return this.readStatus;
    }

    public QueryRCSSendRecordsRequest setSendStatus(String sendStatus) {
        this.sendStatus = sendStatus;
        return this;
    }
    public String getSendStatus() {
        return this.sendStatus;
    }

    public QueryRCSSendRecordsRequest setSendTimeEnd(String sendTimeEnd) {
        this.sendTimeEnd = sendTimeEnd;
        return this;
    }
    public String getSendTimeEnd() {
        return this.sendTimeEnd;
    }

    public QueryRCSSendRecordsRequest setSendTimeStart(String sendTimeStart) {
        this.sendTimeStart = sendTimeStart;
        return this;
    }
    public String getSendTimeStart() {
        return this.sendTimeStart;
    }

    public QueryRCSSendRecordsRequest setSendType(String sendType) {
        this.sendType = sendType;
        return this;
    }
    public String getSendType() {
        return this.sendType;
    }

    public QueryRCSSendRecordsRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

    public QueryRCSSendRecordsRequest setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
        return this;
    }
    public String getTemplateCode() {
        return this.templateCode;
    }

    public QueryRCSSendRecordsRequest setTemplateFormat(String templateFormat) {
        this.templateFormat = templateFormat;
        return this;
    }
    public String getTemplateFormat() {
        return this.templateFormat;
    }

}
