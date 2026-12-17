// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class OutboundQueryRecordListResponseBody extends TeaModel {
    /**
     * <p>The detailed information about access denial returned when the RAM user does not have the required permissions in the POP API response.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The return code. A value of 200 indicates success.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The paginated result of outbound call records.</p>
     */
    @NameInMap("Data")
    public OutboundQueryRecordListResponseBodyData data;

    /**
     * <p>The HTTP status code used in the response of the POP API.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The message. This is a compatibility field.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The message.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("Msg")
    public String msg;

    /**
     * <p>The request ID.</p>
     * 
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
         * <p>The content of the ASR transcript.</p>
         * 
         * <strong>example:</strong>
         * <p>The customer expressed a purchase intention recently..</p>
         */
        @NameInMap("AsrText")
        public String asrText;

        /**
         * <p>The display content of the ASR transcript. It is a JSON array string concatenated sentence by sentence according to the speaker, such as [&quot;Partner: xxx&quot;, &quot;Customer: yyy&quot;].</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;Partner: Hello, is this Example Technology Co., Ltd.?&quot;, &quot;Customer: Yes, please go ahead.&quot;]</p>
         */
        @NameInMap("AsrTextShow")
        public String asrTextShow;

        /**
         * <p>The duration of the call, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>340</p>
         */
        @NameInMap("CallDuration")
        public Long callDuration;

        /**
         * <p>The end time of the call. Format: yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-18 10:26:10</p>
         */
        @NameInMap("CallEndTime")
        public String callEndTime;

        /**
         * <p>The start time of the call. Format: yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-18 10:20:30</p>
         */
        @NameInMap("CallStartTime")
        public String callStartTime;

        /**
         * <p>The call status. Valid values:</p>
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
         * <p>The Chinese name of the call status.</p>
         * 
         * <strong>example:</strong>
         * <p>通话完成</p>
         */
        @NameInMap("CallStatusName")
        public String callStatusName;

        /**
         * <p>The name of the caller.</p>
         * 
         * <strong>example:</strong>
         * <p>Li Si</p>
         */
        @NameInMap("CallerName")
        public String callerName;

        /**
         * <p>The name of the contact. The name is masked by retaining the first character and replacing the remaining characters with asterisks (*).</p>
         * 
         * <strong>example:</strong>
         * <p>Z*</p>
         */
        @NameInMap("ContactName")
        public String contactName;

        /**
         * <p>The contact phone number. The phone number is masked by retaining only the last four digits.</p>
         * 
         * <strong>example:</strong>
         * <p>****8000</p>
         */
        @NameInMap("ContactPhone")
        public String contactPhone;

        /**
         * <p>The unique identifier of the CTI call.</p>
         * 
         * <strong>example:</strong>
         * <p>cti-20261118-0001</p>
         */
        @NameInMap("CtiId")
        public String ctiId;

        /**
         * <p>The name of the customer account. The name is masked by retaining only the last four characters.</p>
         * 
         * <strong>example:</strong>
         * <p>**** Co., Ltd</p>
         */
        @NameInMap("CustomerAccountName")
        public String customerAccountName;

        /**
         * <p>The name of the customer.</p>
         * 
         * <strong>example:</strong>
         * <p>Example Technology Co., Ltd</p>
         */
        @NameInMap("CustomerName")
        public String customerName;

        /**
         * <p>The UID of the customer. The UID is masked by retaining only the last four digits.</p>
         * 
         * <strong>example:</strong>
         * <p>****7890</p>
         */
        @NameInMap("CustomerUid")
        public String customerUid;

        /**
         * <p>The time when the record was created. Format: yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-18 10:20:30</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>Indicates whether an ASR transcript is available.</p>
         */
        @NameInMap("HasAsrText")
        public Boolean hasAsrText;

        /**
         * <p>Indicates whether a recording is available.</p>
         */
        @NameInMap("HasRecording")
        public Boolean hasRecording;

        /**
         * <p>The name of the lead.</p>
         * 
         * <strong>example:</strong>
         * <p>Cloud server purchase intention, database upgrade requirement</p>
         */
        @NameInMap("LeadName")
        public String leadName;

        /**
         * <p>The signed URL for recording playback. The URL is valid for 2 hours.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://oss.example.com/record/cti-20261118-0001.wav?sign=xxx">https://oss.example.com/record/cti-20261118-0001.wav?sign=xxx</a></p>
         */
        @NameInMap("RecordingUrl")
        public String recordingUrl;

        /**
         * <p>The summary of the call.</p>
         * 
         * <strong>example:</strong>
         * <p>The customer has an intention to purchase cloud servers and agreed to further communicate next week</p>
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
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Page")
        public Integer page;

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of entries.</p>
         * 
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
         * <p>The detailed information about access denial returned when the RAM user does not have the required permissions in the POP API response.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("AccessDeniedDetail")
        public String accessDeniedDetail;

        /**
         * <p>The return code. A value of 200 indicates success.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>The list of outbound call records.</p>
         */
        @NameInMap("Data")
        public java.util.List<OutboundQueryRecordListResponseBodyDataData> data;

        /**
         * <p>The HTTP status code used in the response of the POP API.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("HttpStatusCode")
        public Integer httpStatusCode;

        /**
         * <p>The message. This is a compatibility field.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("Message")
        public String message;

        /**
         * <p>The message.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("Msg")
        public String msg;

        /**
         * <p>The pagination information compatible with the legacy fenxiao-service API.</p>
         */
        @NameInMap("PageInfo")
        public OutboundQueryRecordListResponseBodyDataPageInfo pageInfo;

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNo")
        public Integer pageNo;

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>A1B2C3D4-0006</p>
         */
        @NameInMap("RequestId")
        public String requestId;

        /**
         * <p>The total number of records.</p>
         * 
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
