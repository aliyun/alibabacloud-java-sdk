// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class QueryRCSUpRecordsRequest extends TeaModel {
    /**
     * <p>The page number, starting from 1.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Long currentPage;

    /**
     * <p>The unique ID of the replied 5G message. This field may not be present for upstream messages.</p>
     * 
     * <strong>example:</strong>
     * <p>8f3a1c2e-5b7d-4e9a-9c1f-2d3e4f5a6b7c</p>
     */
    @NameInMap("InReplyToRcsId")
    public String inReplyToRcsId;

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
     * <p>The phone number. Exact match is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>13900001234</p>
     */
    @NameInMap("PhoneNumber")
    public String phoneNumber;

    /**
     * <p>The end time of the time range during which upstream messages are sent. The time range is a closed interval. The end time cannot be earlier than the start time. The maximum time span for a single request is 31 days.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-24 23:59:59</p>
     */
    @NameInMap("SendTimeEnd")
    public String sendTimeEnd;

    /**
     * <p>The start time of the time range during which upstream messages are sent. The time range is a closed interval. Specify the time in the yyyy-MM-dd HH:mm:ss format. You can query records from up to six months ago.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-01 00:00:00</p>
     */
    @NameInMap("SendTimeStart")
    public String sendTimeStart;

    /**
     * <p>The chatbot signature.</p>
     * 
     * <strong>example:</strong>
     * <p>[Test signature]</p>
     */
    @NameInMap("SignName")
    public String signName;

    /**
     * <p>The template code corresponding to the InReplyToRcsId of the upstream record, if applicable.</p>
     * 
     * <strong>example:</strong>
     * <p>SMS_123456789</p>
     */
    @NameInMap("TemplateCode")
    public String templateCode;

    /**
     * <p>The upstream type. Valid values: INPUT (user-initiated input), REPLY (quick reply by the user), and ACTION (user click interaction).</p>
     * 
     * <strong>example:</strong>
     * <p>INPUT</p>
     */
    @NameInMap("UpType")
    public String upType;

    public static QueryRCSUpRecordsRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryRCSUpRecordsRequest self = new QueryRCSUpRecordsRequest();
        return TeaModel.build(map, self);
    }

    public QueryRCSUpRecordsRequest setCurrentPage(Long currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Long getCurrentPage() {
        return this.currentPage;
    }

    public QueryRCSUpRecordsRequest setInReplyToRcsId(String inReplyToRcsId) {
        this.inReplyToRcsId = inReplyToRcsId;
        return this;
    }
    public String getInReplyToRcsId() {
        return this.inReplyToRcsId;
    }

    public QueryRCSUpRecordsRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public QueryRCSUpRecordsRequest setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        return this;
    }
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public QueryRCSUpRecordsRequest setSendTimeEnd(String sendTimeEnd) {
        this.sendTimeEnd = sendTimeEnd;
        return this;
    }
    public String getSendTimeEnd() {
        return this.sendTimeEnd;
    }

    public QueryRCSUpRecordsRequest setSendTimeStart(String sendTimeStart) {
        this.sendTimeStart = sendTimeStart;
        return this;
    }
    public String getSendTimeStart() {
        return this.sendTimeStart;
    }

    public QueryRCSUpRecordsRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

    public QueryRCSUpRecordsRequest setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
        return this;
    }
    public String getTemplateCode() {
        return this.templateCode;
    }

    public QueryRCSUpRecordsRequest setUpType(String upType) {
        this.upType = upType;
        return this;
    }
    public String getUpType() {
        return this.upType;
    }

}
