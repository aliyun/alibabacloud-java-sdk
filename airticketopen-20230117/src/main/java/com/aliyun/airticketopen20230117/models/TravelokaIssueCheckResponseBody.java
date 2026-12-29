// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaIssueCheckResponseBody extends TeaModel {
    @NameInMap("Data")
    public TravelokaIssueCheckResponseBodyData data;

    /**
     * <strong>example:</strong>
     * <p>CreateOrderFailed</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <strong>example:</strong>
     * <p>创建订单失败</p>
     */
    @NameInMap("ErrorMsg")
    public String errorMsg;

    /**
     * <strong>example:</strong>
     * <p>260E4F99-983D-1919-834C-5C42E98E5B2B</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    @NameInMap("TracerId")
    public String tracerId;

    public static TravelokaIssueCheckResponseBody build(java.util.Map<String, ?> map) throws Exception {
        TravelokaIssueCheckResponseBody self = new TravelokaIssueCheckResponseBody();
        return TeaModel.build(map, self);
    }

    public TravelokaIssueCheckResponseBody setData(TravelokaIssueCheckResponseBodyData data) {
        this.data = data;
        return this;
    }
    public TravelokaIssueCheckResponseBodyData getData() {
        return this.data;
    }

    public TravelokaIssueCheckResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public TravelokaIssueCheckResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public TravelokaIssueCheckResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public TravelokaIssueCheckResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public TravelokaIssueCheckResponseBody setTracerId(String tracerId) {
        this.tracerId = tracerId;
        return this;
    }
    public String getTracerId() {
        return this.tracerId;
    }

    public static class TravelokaIssueCheckResponseBodyDataBooking extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>ON123456</p>
         */
        @NameInMap("issuanceId")
        public String issuanceId;

        /**
         * <strong>example:</strong>
         * <p>PENDING</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <strong>example:</strong>
         * <p>U1</p>
         */
        @NameInMap("uniqueId")
        public String uniqueId;

        public static TravelokaIssueCheckResponseBodyDataBooking build(java.util.Map<String, ?> map) throws Exception {
            TravelokaIssueCheckResponseBodyDataBooking self = new TravelokaIssueCheckResponseBodyDataBooking();
            return TeaModel.build(map, self);
        }

        public TravelokaIssueCheckResponseBodyDataBooking setIssuanceId(String issuanceId) {
            this.issuanceId = issuanceId;
            return this;
        }
        public String getIssuanceId() {
            return this.issuanceId;
        }

        public TravelokaIssueCheckResponseBodyDataBooking setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public TravelokaIssueCheckResponseBodyDataBooking setUniqueId(String uniqueId) {
            this.uniqueId = uniqueId;
            return this;
        }
        public String getUniqueId() {
            return this.uniqueId;
        }

    }

    public static class TravelokaIssueCheckResponseBodyData extends TeaModel {
        @NameInMap("TracerId")
        public String tracerId;

        @NameInMap("booking")
        public TravelokaIssueCheckResponseBodyDataBooking booking;

        /**
         * <strong>example:</strong>
         * <p>ISSUED</p>
         */
        @NameInMap("status")
        public String status;

        public static TravelokaIssueCheckResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            TravelokaIssueCheckResponseBodyData self = new TravelokaIssueCheckResponseBodyData();
            return TeaModel.build(map, self);
        }

        public TravelokaIssueCheckResponseBodyData setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaIssueCheckResponseBodyData setBooking(TravelokaIssueCheckResponseBodyDataBooking booking) {
            this.booking = booking;
            return this;
        }
        public TravelokaIssueCheckResponseBodyDataBooking getBooking() {
            return this.booking;
        }

        public TravelokaIssueCheckResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
