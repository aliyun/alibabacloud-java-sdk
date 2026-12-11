// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class VisitListResponseBody extends TeaModel {
    /**
     * <p>The details of the access denial. This parameter is returned when the RAM user does not have the required permissions.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The status code of the response. A value of 200 indicates success.</p>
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
     * <p>[]</p>
     */
    @NameInMap("Data")
    public java.util.List<VisitListResponseBodyData> data;

    /**
     * <p>The HTTP status code returned by the API.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result message.</p>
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
     * <p>SUCCESS</p>
     */
    @NameInMap("Msg")
    public String msg;

    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNo")
    public Integer pageNo;

    /**
     * <p>The page size.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>RequestId</p>
     * 
     * <strong>example:</strong>
     * <p>01A017C1-5A89-56EB-B652-E7FA2EF6164A</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("Total")
    public Integer total;

    public static VisitListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        VisitListResponseBody self = new VisitListResponseBody();
        return TeaModel.build(map, self);
    }

    public VisitListResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public VisitListResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public VisitListResponseBody setData(java.util.List<VisitListResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<VisitListResponseBodyData> getData() {
        return this.data;
    }

    public VisitListResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public VisitListResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public VisitListResponseBody setMsg(String msg) {
        this.msg = msg;
        return this;
    }
    public String getMsg() {
        return this.msg;
    }

    public VisitListResponseBody setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }
    public Integer getPageNo() {
        return this.pageNo;
    }

    public VisitListResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public VisitListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public VisitListResponseBody setTotal(Integer total) {
        this.total = total;
        return this;
    }
    public Integer getTotal() {
        return this.total;
    }

    public static class VisitListResponseBodyData extends TeaModel {
        /**
         * <p>The check-in time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01 10:00:00</p>
         */
        @NameInMap("CheckInTime")
        public String checkInTime;

        /**
         * <p>The RAM UID of the visitor.</p>
         * 
         * <strong>example:</strong>
         * <p>234332212221</p>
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
         * <p>The customer account.</p>
         * 
         * <strong>example:</strong>
         * <p>test_123</p>
         */
        @NameInMap("CustomerAccount")
        public String customerAccount;

        /**
         * <p>The customer name.</p>
         * 
         * <strong>example:</strong>
         * <p>XXXX Co., Ltd</p>
         */
        @NameInMap("CustomerName")
        public String customerName;

        /**
         * <p>The customer UID.</p>
         * 
         * <strong>example:</strong>
         * <p>1271202085096245</p>
         */
        @NameInMap("CustomerUid")
        public Long customerUid;

        /**
         * <p>The ID of the note associated with this visit.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        @NameInMap("EvolveId")
        public Long evolveId;

        /**
         * <p>The time when the note is recorded.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01 10:00:00</p>
         */
        @NameInMap("EvolveTime")
        public String evolveTime;

        /**
         * <p>The partner UID.</p>
         * 
         * <strong>example:</strong>
         * <p>1112332432</p>
         */
        @NameInMap("PartnerUid")
        public Long partnerUid;

        /**
         * <p>The status of the visit note.</p>
         * <ul>
         * <li>2: No note recorded.</li>
         * <li>3: Note recorded.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The visit address.</p>
         * 
         * <strong>example:</strong>
         * <p>XXX, Chaoyang District, Beijing</p>
         */
        @NameInMap("VisitAddress")
        public String visitAddress;

        /**
         * <p>The visit date.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01</p>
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
         * <p>The visit title.</p>
         * 
         * <strong>example:</strong>
         * <p>Routine visit</p>
         */
        @NameInMap("VisitTitle")
        public String visitTitle;

        /**
         * <p>The visit scenario.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("VisitType")
        public Integer visitType;

        public static VisitListResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            VisitListResponseBodyData self = new VisitListResponseBodyData();
            return TeaModel.build(map, self);
        }

        public VisitListResponseBodyData setCheckInTime(String checkInTime) {
            this.checkInTime = checkInTime;
            return this;
        }
        public String getCheckInTime() {
            return this.checkInTime;
        }

        public VisitListResponseBodyData setCreatorId(Long creatorId) {
            this.creatorId = creatorId;
            return this;
        }
        public Long getCreatorId() {
            return this.creatorId;
        }

        public VisitListResponseBodyData setCreatorName(String creatorName) {
            this.creatorName = creatorName;
            return this;
        }
        public String getCreatorName() {
            return this.creatorName;
        }

        public VisitListResponseBodyData setCustomerAccount(String customerAccount) {
            this.customerAccount = customerAccount;
            return this;
        }
        public String getCustomerAccount() {
            return this.customerAccount;
        }

        public VisitListResponseBodyData setCustomerName(String customerName) {
            this.customerName = customerName;
            return this;
        }
        public String getCustomerName() {
            return this.customerName;
        }

        public VisitListResponseBodyData setCustomerUid(Long customerUid) {
            this.customerUid = customerUid;
            return this;
        }
        public Long getCustomerUid() {
            return this.customerUid;
        }

        public VisitListResponseBodyData setEvolveId(Long evolveId) {
            this.evolveId = evolveId;
            return this;
        }
        public Long getEvolveId() {
            return this.evolveId;
        }

        public VisitListResponseBodyData setEvolveTime(String evolveTime) {
            this.evolveTime = evolveTime;
            return this;
        }
        public String getEvolveTime() {
            return this.evolveTime;
        }

        public VisitListResponseBodyData setPartnerUid(Long partnerUid) {
            this.partnerUid = partnerUid;
            return this;
        }
        public Long getPartnerUid() {
            return this.partnerUid;
        }

        public VisitListResponseBodyData setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public VisitListResponseBodyData setVisitAddress(String visitAddress) {
            this.visitAddress = visitAddress;
            return this;
        }
        public String getVisitAddress() {
            return this.visitAddress;
        }

        public VisitListResponseBodyData setVisitDate(String visitDate) {
            this.visitDate = visitDate;
            return this;
        }
        public String getVisitDate() {
            return this.visitDate;
        }

        public VisitListResponseBodyData setVisitId(Long visitId) {
            this.visitId = visitId;
            return this;
        }
        public Long getVisitId() {
            return this.visitId;
        }

        public VisitListResponseBodyData setVisitTitle(String visitTitle) {
            this.visitTitle = visitTitle;
            return this;
        }
        public String getVisitTitle() {
            return this.visitTitle;
        }

        public VisitListResponseBodyData setVisitType(Integer visitType) {
            this.visitType = visitType;
            return this;
        }
        public Integer getVisitType() {
            return this.visitType;
        }

    }

}
