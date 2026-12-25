// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class OutboundQueryRecordListRequest extends TeaModel {
    /**
     * <p>The call status filter. Valid values:</p>
     * <ul>
     * <li>1: Waiting for answer.</li>
     * <li>2: Connecting.</li>
     * <li>3: Call completed.</li>
     * <li>4: No answer.</li>
     * <li>5: Rejected.</li>
     * <li>6: Call failed.</li>
     * <li>7: Canceled by agent.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("CallStatus")
    public Integer callStatus;

    /**
     * <p>The end time of the outbound call, which is the record creation time. Format: yyyy-MM-dd HH:mm:ss.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-18 23:59:59</p>
     */
    @NameInMap("CallTimeEnd")
    public String callTimeEnd;

    /**
     * <p>The start time of the outbound call, which is the record creation time. Format: yyyy-MM-dd HH:mm:ss.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-18 00:00:00</p>
     */
    @NameInMap("CallTimeStart")
    public String callTimeStart;

    /**
     * <p>The caller name for exact search.</p>
     * 
     * <strong>example:</strong>
     * <p>Li Si</p>
     */
    @NameInMap("CallerName")
    public String callerName;

    /**
     * <p>The customer name for fuzzy search.</p>
     * 
     * <strong>example:</strong>
     * <p>Example Technology Co., Ltd</p>
     */
    @NameInMap("CustomerName")
    public String customerName;

    /**
     * <p>The language code for display.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Language")
    public String language;

    /**
     * <p>The lead name for fuzzy search.</p>
     * 
     * <strong>example:</strong>
     * <p>Cloud server purchase intention</p>
     */
    @NameInMap("LeadName")
    public String leadName;

    /**
     * <p>The page number, starting from 1.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNum")
    public Integer pageNum;

    /**
     * <p>The number of entries per page. Valid values: 1 to 100. Default value: 50.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The last four digits of the phone number.</p>
     * 
     * <strong>example:</strong>
     * <p>8000</p>
     */
    @NameInMap("PhoneLast4")
    public String phoneLast4;

    /**
     * <p>The field by which to sort. Valid value: callStartTime.</p>
     * 
     * <strong>example:</strong>
     * <p>callStartTime</p>
     */
    @NameInMap("SortField")
    public String sortField;

    /**
     * <p>The sort order. Valid values:</p>
     * <ul>
     * <li>asc: Ascending order.</li>
     * <li>desc: Descending order.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>desc</p>
     */
    @NameInMap("SortOrder")
    public String sortOrder;

    /**
     * <p>The UID of the partner to view. This parameter takes effect only when called by a primary account and must match the partner to which the caller belongs. Otherwise, the query is performed based on the caller&quot;s own identity.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("ViewPartnerUid")
    public Long viewPartnerUid;

    /**
     * <p>The UID of the RAM user to view. This parameter takes effect only when called by a RAM user and must match the caller&quot;s own UID. Otherwise, the query is performed based on the caller&quot;s own identity.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("ViewRamUid")
    public Long viewRamUid;

    public static OutboundQueryRecordListRequest build(java.util.Map<String, ?> map) throws Exception {
        OutboundQueryRecordListRequest self = new OutboundQueryRecordListRequest();
        return TeaModel.build(map, self);
    }

    public OutboundQueryRecordListRequest setCallStatus(Integer callStatus) {
        this.callStatus = callStatus;
        return this;
    }
    public Integer getCallStatus() {
        return this.callStatus;
    }

    public OutboundQueryRecordListRequest setCallTimeEnd(String callTimeEnd) {
        this.callTimeEnd = callTimeEnd;
        return this;
    }
    public String getCallTimeEnd() {
        return this.callTimeEnd;
    }

    public OutboundQueryRecordListRequest setCallTimeStart(String callTimeStart) {
        this.callTimeStart = callTimeStart;
        return this;
    }
    public String getCallTimeStart() {
        return this.callTimeStart;
    }

    public OutboundQueryRecordListRequest setCallerName(String callerName) {
        this.callerName = callerName;
        return this;
    }
    public String getCallerName() {
        return this.callerName;
    }

    public OutboundQueryRecordListRequest setCustomerName(String customerName) {
        this.customerName = customerName;
        return this;
    }
    public String getCustomerName() {
        return this.customerName;
    }

    public OutboundQueryRecordListRequest setLanguage(String language) {
        this.language = language;
        return this;
    }
    public String getLanguage() {
        return this.language;
    }

    public OutboundQueryRecordListRequest setLeadName(String leadName) {
        this.leadName = leadName;
        return this;
    }
    public String getLeadName() {
        return this.leadName;
    }

    public OutboundQueryRecordListRequest setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
        return this;
    }
    public Integer getPageNum() {
        return this.pageNum;
    }

    public OutboundQueryRecordListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public OutboundQueryRecordListRequest setPhoneLast4(String phoneLast4) {
        this.phoneLast4 = phoneLast4;
        return this;
    }
    public String getPhoneLast4() {
        return this.phoneLast4;
    }

    public OutboundQueryRecordListRequest setSortField(String sortField) {
        this.sortField = sortField;
        return this;
    }
    public String getSortField() {
        return this.sortField;
    }

    public OutboundQueryRecordListRequest setSortOrder(String sortOrder) {
        this.sortOrder = sortOrder;
        return this;
    }
    public String getSortOrder() {
        return this.sortOrder;
    }

    public OutboundQueryRecordListRequest setViewPartnerUid(Long viewPartnerUid) {
        this.viewPartnerUid = viewPartnerUid;
        return this;
    }
    public Long getViewPartnerUid() {
        return this.viewPartnerUid;
    }

    public OutboundQueryRecordListRequest setViewRamUid(Long viewRamUid) {
        this.viewRamUid = viewRamUid;
        return this;
    }
    public Long getViewRamUid() {
        return this.viewRamUid;
    }

}
