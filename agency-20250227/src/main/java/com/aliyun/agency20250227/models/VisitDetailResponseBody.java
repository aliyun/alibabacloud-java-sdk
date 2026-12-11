// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class VisitDetailResponseBody extends TeaModel {
    /**
     * <p>The details of the access denial. This parameter is returned by the POP API when the RAM user does not have the required permissions.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The returned data.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("Data")
    public VisitDetailResponseBodyData data;

    /**
     * <p>The HTTP status code returned by the POP API.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The prompt message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The prompt message. This parameter is the same as Message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Msg")
    public String msg;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>56379CD4-4405-56CD-B6F7-3ED9C60E8E1D</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static VisitDetailResponseBody build(java.util.Map<String, ?> map) throws Exception {
        VisitDetailResponseBody self = new VisitDetailResponseBody();
        return TeaModel.build(map, self);
    }

    public VisitDetailResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public VisitDetailResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public VisitDetailResponseBody setData(VisitDetailResponseBodyData data) {
        this.data = data;
        return this;
    }
    public VisitDetailResponseBodyData getData() {
        return this.data;
    }

    public VisitDetailResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public VisitDetailResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public VisitDetailResponseBody setMsg(String msg) {
        this.msg = msg;
        return this;
    }
    public String getMsg() {
        return this.msg;
    }

    public VisitDetailResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class VisitDetailResponseBodyDataNoteList extends TeaModel {
        /**
         * <p>The business progress.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        @NameInMap("BizProgress")
        public String bizProgress;

        /**
         * <p>The contact.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        @NameInMap("Contacts")
        public String contacts;

        /**
         * <p>The ID of the note.</p>
         * 
         * <strong>example:</strong>
         * <p>4211963</p>
         */
        @NameInMap("NoteId")
        public String noteId;

        /**
         * <p>The time when the note was created.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-01 11:00:01</p>
         */
        @NameInMap("NoteTime")
        public String noteTime;

        /**
         * <p>The phone number.</p>
         * 
         * <strong>example:</strong>
         * <p>18518886666</p>
         */
        @NameInMap("PhoneNumber")
        public String phoneNumber;

        /**
         * <p>The plan for the next step.</p>
         * 
         * <strong>example:</strong>
         * <p>Conduct a POC test</p>
         */
        @NameInMap("PushPlan")
        public String pushPlan;

        public static VisitDetailResponseBodyDataNoteList build(java.util.Map<String, ?> map) throws Exception {
            VisitDetailResponseBodyDataNoteList self = new VisitDetailResponseBodyDataNoteList();
            return TeaModel.build(map, self);
        }

        public VisitDetailResponseBodyDataNoteList setBizProgress(String bizProgress) {
            this.bizProgress = bizProgress;
            return this;
        }
        public String getBizProgress() {
            return this.bizProgress;
        }

        public VisitDetailResponseBodyDataNoteList setContacts(String contacts) {
            this.contacts = contacts;
            return this;
        }
        public String getContacts() {
            return this.contacts;
        }

        public VisitDetailResponseBodyDataNoteList setNoteId(String noteId) {
            this.noteId = noteId;
            return this;
        }
        public String getNoteId() {
            return this.noteId;
        }

        public VisitDetailResponseBodyDataNoteList setNoteTime(String noteTime) {
            this.noteTime = noteTime;
            return this;
        }
        public String getNoteTime() {
            return this.noteTime;
        }

        public VisitDetailResponseBodyDataNoteList setPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }
        public String getPhoneNumber() {
            return this.phoneNumber;
        }

        public VisitDetailResponseBodyDataNoteList setPushPlan(String pushPlan) {
            this.pushPlan = pushPlan;
            return this;
        }
        public String getPushPlan() {
            return this.pushPlan;
        }

    }

    public static class VisitDetailResponseBodyData extends TeaModel {
        /**
         * <p>The check-in time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-01 10:00:01</p>
         */
        @NameInMap("CheckInTime")
        public String checkInTime;

        /**
         * <p>The RAM UID of the visitor.</p>
         * 
         * <strong>example:</strong>
         * <p>1210309446492139</p>
         */
        @NameInMap("CreatorId")
        public Long creatorId;

        /**
         * <p>The name of the visitor.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        @NameInMap("CreatorName")
        public String creatorName;

        /**
         * <p>The account of the customer.</p>
         * 
         * <strong>example:</strong>
         * <p>test_123</p>
         */
        @NameInMap("CustomerAccount")
        public String customerAccount;

        /**
         * <p>The name of the customer.</p>
         * 
         * <strong>example:</strong>
         * <p>XXXX Co., Ltd</p>
         */
        @NameInMap("CustomerName")
        public String customerName;

        /**
         * <p>The UID of the customer.</p>
         * 
         * <strong>example:</strong>
         * <p>1271202085096245</p>
         */
        @NameInMap("CustomerUid")
        public Long customerUid;

        /**
         * <p>The list of visit notes. This list is retrieved from the Devata visit basic service and is empty if the query fails.</p>
         */
        @NameInMap("NoteList")
        public java.util.List<VisitDetailResponseBodyDataNoteList> noteList;

        /**
         * <p>The UID of the primary account of the partner to which the customer belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>1112332432</p>
         */
        @NameInMap("PartnerUid")
        public Long partnerUid;

        /**
         * <p>The status of the visit note. Valid values:</p>
         * <ul>
         * <li>2: Pending recording.</li>
         * <li>3: Recorded.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The address of the visit.</p>
         * 
         * <strong>example:</strong>
         * <p>XXXX, Chaoyang District, Beijing</p>
         */
        @NameInMap("VisitAddress")
        public String visitAddress;

        /**
         * <p>The date of the visit.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-01</p>
         */
        @NameInMap("VisitDate")
        public String visitDate;

        /**
         * <p>The visit ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1234</p>
         */
        @NameInMap("VisitId")
        public Long visitId;

        /**
         * <p>The title of the visit.</p>
         * 
         * <strong>example:</strong>
         * <p>Routine visit</p>
         */
        @NameInMap("VisitTitle")
        public String visitTitle;

        public static VisitDetailResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            VisitDetailResponseBodyData self = new VisitDetailResponseBodyData();
            return TeaModel.build(map, self);
        }

        public VisitDetailResponseBodyData setCheckInTime(String checkInTime) {
            this.checkInTime = checkInTime;
            return this;
        }
        public String getCheckInTime() {
            return this.checkInTime;
        }

        public VisitDetailResponseBodyData setCreatorId(Long creatorId) {
            this.creatorId = creatorId;
            return this;
        }
        public Long getCreatorId() {
            return this.creatorId;
        }

        public VisitDetailResponseBodyData setCreatorName(String creatorName) {
            this.creatorName = creatorName;
            return this;
        }
        public String getCreatorName() {
            return this.creatorName;
        }

        public VisitDetailResponseBodyData setCustomerAccount(String customerAccount) {
            this.customerAccount = customerAccount;
            return this;
        }
        public String getCustomerAccount() {
            return this.customerAccount;
        }

        public VisitDetailResponseBodyData setCustomerName(String customerName) {
            this.customerName = customerName;
            return this;
        }
        public String getCustomerName() {
            return this.customerName;
        }

        public VisitDetailResponseBodyData setCustomerUid(Long customerUid) {
            this.customerUid = customerUid;
            return this;
        }
        public Long getCustomerUid() {
            return this.customerUid;
        }

        public VisitDetailResponseBodyData setNoteList(java.util.List<VisitDetailResponseBodyDataNoteList> noteList) {
            this.noteList = noteList;
            return this;
        }
        public java.util.List<VisitDetailResponseBodyDataNoteList> getNoteList() {
            return this.noteList;
        }

        public VisitDetailResponseBodyData setPartnerUid(Long partnerUid) {
            this.partnerUid = partnerUid;
            return this;
        }
        public Long getPartnerUid() {
            return this.partnerUid;
        }

        public VisitDetailResponseBodyData setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public VisitDetailResponseBodyData setVisitAddress(String visitAddress) {
            this.visitAddress = visitAddress;
            return this;
        }
        public String getVisitAddress() {
            return this.visitAddress;
        }

        public VisitDetailResponseBodyData setVisitDate(String visitDate) {
            this.visitDate = visitDate;
            return this;
        }
        public String getVisitDate() {
            return this.visitDate;
        }

        public VisitDetailResponseBodyData setVisitId(Long visitId) {
            this.visitId = visitId;
            return this;
        }
        public Long getVisitId() {
            return this.visitId;
        }

        public VisitDetailResponseBodyData setVisitTitle(String visitTitle) {
            this.visitTitle = visitTitle;
            return this;
        }
        public String getVisitTitle() {
            return this.visitTitle;
        }

    }

}
