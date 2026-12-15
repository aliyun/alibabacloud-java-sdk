// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class OutboundQueryRecordListResponseBody extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    @NameInMap("Data")
    public OutboundQueryRecordListResponseBodyData data;

    /**
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("Msg")
    public String msg;

    /**
     * <strong>example:</strong>
     * <p>A1B2C3D4-0006</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static OutboundQueryRecordListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        OutboundQueryRecordListResponseBody self = new OutboundQueryRecordListResponseBody();
        return TeaModel.build(map, self);
    }

    public OutboundQueryRecordListResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public OutboundQueryRecordListResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public OutboundQueryRecordListResponseBody setData(OutboundQueryRecordListResponseBodyData data) {
        this.data = data;
        return this;
    }
    public OutboundQueryRecordListResponseBodyData getData() {
        return this.data;
    }

    public OutboundQueryRecordListResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public OutboundQueryRecordListResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public OutboundQueryRecordListResponseBody setMsg(String msg) {
        this.msg = msg;
        return this;
    }
    public String getMsg() {
        return this.msg;
    }

    public OutboundQueryRecordListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class OutboundQueryRecordListResponseBodyDataData extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>客户表示近期有采购意向……</p>
         */
        @NameInMap("AsrText")
        public String asrText;

        /**
         * <strong>example:</strong>
         * <p>[&quot;伙伴：您好，请问是示例科技有限公司吗？&quot;,&quot;客户：是的，请讲。&quot;]</p>
         */
        @NameInMap("AsrTextShow")
        public String asrTextShow;

        /**
         * <strong>example:</strong>
         * <p>340</p>
         */
        @NameInMap("CallDuration")
        public Long callDuration;

        /**
         * <strong>example:</strong>
         * <p>2026-11-18 10:26:10</p>
         */
        @NameInMap("CallEndTime")
        public String callEndTime;

        /**
         * <strong>example:</strong>
         * <p>2026-11-18 10:20:30</p>
         */
        @NameInMap("CallStartTime")
        public String callStartTime;

        /**
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("CallStatus")
        public Integer callStatus;

        /**
         * <strong>example:</strong>
         * <p>通话完成</p>
         */
        @NameInMap("CallStatusName")
        public String callStatusName;

        /**
         * <strong>example:</strong>
         * <p>李四</p>
         */
        @NameInMap("CallerName")
        public String callerName;

        /**
         * <strong>example:</strong>
         * <p>张*</p>
         */
        @NameInMap("ContactName")
        public String contactName;

        /**
         * <strong>example:</strong>
         * <p>****8000</p>
         */
        @NameInMap("ContactPhone")
        public String contactPhone;

        /**
         * <strong>example:</strong>
         * <p>cti-20261118-0001</p>
         */
        @NameInMap("CtiId")
        public String ctiId;

        /**
         * <strong>example:</strong>
         * <p>****有限公司</p>
         */
        @NameInMap("CustomerAccountName")
        public String customerAccountName;

        /**
         * <strong>example:</strong>
         * <p>示例科技有限公司</p>
         */
        @NameInMap("CustomerName")
        public String customerName;

        /**
         * <strong>example:</strong>
         * <p>****7890</p>
         */
        @NameInMap("CustomerUid")
        public String customerUid;

        /**
         * <strong>example:</strong>
         * <p>2026-11-18 10:20:30</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        @NameInMap("HasAsrText")
        public Boolean hasAsrText;

        @NameInMap("HasRecording")
        public Boolean hasRecording;

        /**
         * <strong>example:</strong>
         * <p>云服务器采购意向，数据库升级需求</p>
         */
        @NameInMap("LeadName")
        public String leadName;

        /**
         * <strong>example:</strong>
         * <p><a href="https://oss.example.com/record/cti-20261118-0001.wav?sign=xxx">https://oss.example.com/record/cti-20261118-0001.wav?sign=xxx</a></p>
         */
        @NameInMap("RecordingUrl")
        public String recordingUrl;

        /**
         * <strong>example:</strong>
         * <p>客户有云服务器采购意向，约定下周进一步沟通。</p>
         */
        @NameInMap("Summary")
        public String summary;

        public static OutboundQueryRecordListResponseBodyDataData build(java.util.Map<String, ?> map) throws Exception {
            OutboundQueryRecordListResponseBodyDataData self = new OutboundQueryRecordListResponseBodyDataData();
            return TeaModel.build(map, self);
        }

        public OutboundQueryRecordListResponseBodyDataData setAsrText(String asrText) {
            this.asrText = asrText;
            return this;
        }
        public String getAsrText() {
            return this.asrText;
        }

        public OutboundQueryRecordListResponseBodyDataData setAsrTextShow(String asrTextShow) {
            this.asrTextShow = asrTextShow;
            return this;
        }
        public String getAsrTextShow() {
            return this.asrTextShow;
        }

        public OutboundQueryRecordListResponseBodyDataData setCallDuration(Long callDuration) {
            this.callDuration = callDuration;
            return this;
        }
        public Long getCallDuration() {
            return this.callDuration;
        }

        public OutboundQueryRecordListResponseBodyDataData setCallEndTime(String callEndTime) {
            this.callEndTime = callEndTime;
            return this;
        }
        public String getCallEndTime() {
            return this.callEndTime;
        }

        public OutboundQueryRecordListResponseBodyDataData setCallStartTime(String callStartTime) {
            this.callStartTime = callStartTime;
            return this;
        }
        public String getCallStartTime() {
            return this.callStartTime;
        }

        public OutboundQueryRecordListResponseBodyDataData setCallStatus(Integer callStatus) {
            this.callStatus = callStatus;
            return this;
        }
        public Integer getCallStatus() {
            return this.callStatus;
        }

        public OutboundQueryRecordListResponseBodyDataData setCallStatusName(String callStatusName) {
            this.callStatusName = callStatusName;
            return this;
        }
        public String getCallStatusName() {
            return this.callStatusName;
        }

        public OutboundQueryRecordListResponseBodyDataData setCallerName(String callerName) {
            this.callerName = callerName;
            return this;
        }
        public String getCallerName() {
            return this.callerName;
        }

        public OutboundQueryRecordListResponseBodyDataData setContactName(String contactName) {
            this.contactName = contactName;
            return this;
        }
        public String getContactName() {
            return this.contactName;
        }

        public OutboundQueryRecordListResponseBodyDataData setContactPhone(String contactPhone) {
            this.contactPhone = contactPhone;
            return this;
        }
        public String getContactPhone() {
            return this.contactPhone;
        }

        public OutboundQueryRecordListResponseBodyDataData setCtiId(String ctiId) {
            this.ctiId = ctiId;
            return this;
        }
        public String getCtiId() {
            return this.ctiId;
        }

        public OutboundQueryRecordListResponseBodyDataData setCustomerAccountName(String customerAccountName) {
            this.customerAccountName = customerAccountName;
            return this;
        }
        public String getCustomerAccountName() {
            return this.customerAccountName;
        }

        public OutboundQueryRecordListResponseBodyDataData setCustomerName(String customerName) {
            this.customerName = customerName;
            return this;
        }
        public String getCustomerName() {
            return this.customerName;
        }

        public OutboundQueryRecordListResponseBodyDataData setCustomerUid(String customerUid) {
            this.customerUid = customerUid;
            return this;
        }
        public String getCustomerUid() {
            return this.customerUid;
        }

        public OutboundQueryRecordListResponseBodyDataData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public OutboundQueryRecordListResponseBodyDataData setHasAsrText(Boolean hasAsrText) {
            this.hasAsrText = hasAsrText;
            return this;
        }
        public Boolean getHasAsrText() {
            return this.hasAsrText;
        }

        public OutboundQueryRecordListResponseBodyDataData setHasRecording(Boolean hasRecording) {
            this.hasRecording = hasRecording;
            return this;
        }
        public Boolean getHasRecording() {
            return this.hasRecording;
        }

        public OutboundQueryRecordListResponseBodyDataData setLeadName(String leadName) {
            this.leadName = leadName;
            return this;
        }
        public String getLeadName() {
            return this.leadName;
        }

        public OutboundQueryRecordListResponseBodyDataData setRecordingUrl(String recordingUrl) {
            this.recordingUrl = recordingUrl;
            return this;
        }
        public String getRecordingUrl() {
            return this.recordingUrl;
        }

        public OutboundQueryRecordListResponseBodyDataData setSummary(String summary) {
            this.summary = summary;
            return this;
        }
        public String getSummary() {
            return this.summary;
        }

    }

    public static class OutboundQueryRecordListResponseBodyDataPageInfo extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Page")
        public Integer page;

        /**
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Total")
        public Integer total;

        public static OutboundQueryRecordListResponseBodyDataPageInfo build(java.util.Map<String, ?> map) throws Exception {
            OutboundQueryRecordListResponseBodyDataPageInfo self = new OutboundQueryRecordListResponseBodyDataPageInfo();
            return TeaModel.build(map, self);
        }

        public OutboundQueryRecordListResponseBodyDataPageInfo setPage(Integer page) {
            this.page = page;
            return this;
        }
        public Integer getPage() {
            return this.page;
        }

        public OutboundQueryRecordListResponseBodyDataPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public OutboundQueryRecordListResponseBodyDataPageInfo setTotal(Integer total) {
            this.total = total;
            return this;
        }
        public Integer getTotal() {
            return this.total;
        }

    }

    public static class OutboundQueryRecordListResponseBodyData extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("AccessDeniedDetail")
        public String accessDeniedDetail;

        /**
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("Code")
        public String code;

        @NameInMap("Data")
        public java.util.List<OutboundQueryRecordListResponseBodyDataData> data;

        /**
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("HttpStatusCode")
        public Integer httpStatusCode;

        /**
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("Message")
        public String message;

        /**
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("Msg")
        public String msg;

        @NameInMap("PageInfo")
        public OutboundQueryRecordListResponseBodyDataPageInfo pageInfo;

        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNo")
        public Integer pageNo;

        /**
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <strong>example:</strong>
         * <p>A1B2C3D4-0006</p>
         */
        @NameInMap("RequestId")
        public String requestId;

        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Total")
        public Integer total;

        public static OutboundQueryRecordListResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            OutboundQueryRecordListResponseBodyData self = new OutboundQueryRecordListResponseBodyData();
            return TeaModel.build(map, self);
        }

        public OutboundQueryRecordListResponseBodyData setAccessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }
        public String getAccessDeniedDetail() {
            return this.accessDeniedDetail;
        }

        public OutboundQueryRecordListResponseBodyData setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public OutboundQueryRecordListResponseBodyData setData(java.util.List<OutboundQueryRecordListResponseBodyDataData> data) {
            this.data = data;
            return this;
        }
        public java.util.List<OutboundQueryRecordListResponseBodyDataData> getData() {
            return this.data;
        }

        public OutboundQueryRecordListResponseBodyData setHttpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }
        public Integer getHttpStatusCode() {
            return this.httpStatusCode;
        }

        public OutboundQueryRecordListResponseBodyData setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public OutboundQueryRecordListResponseBodyData setMsg(String msg) {
            this.msg = msg;
            return this;
        }
        public String getMsg() {
            return this.msg;
        }

        public OutboundQueryRecordListResponseBodyData setPageInfo(OutboundQueryRecordListResponseBodyDataPageInfo pageInfo) {
            this.pageInfo = pageInfo;
            return this;
        }
        public OutboundQueryRecordListResponseBodyDataPageInfo getPageInfo() {
            return this.pageInfo;
        }

        public OutboundQueryRecordListResponseBodyData setPageNo(Integer pageNo) {
            this.pageNo = pageNo;
            return this;
        }
        public Integer getPageNo() {
            return this.pageNo;
        }

        public OutboundQueryRecordListResponseBodyData setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public OutboundQueryRecordListResponseBodyData setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

        public OutboundQueryRecordListResponseBodyData setTotal(Integer total) {
            this.total = total;
            return this;
        }
        public Integer getTotal() {
            return this.total;
        }

    }

}
