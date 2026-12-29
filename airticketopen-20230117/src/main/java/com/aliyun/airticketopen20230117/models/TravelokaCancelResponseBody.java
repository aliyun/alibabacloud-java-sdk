// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaCancelResponseBody extends TeaModel {
    @NameInMap("Data")
    public TravelokaCancelResponseBodyData data;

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

    public static TravelokaCancelResponseBody build(java.util.Map<String, ?> map) throws Exception {
        TravelokaCancelResponseBody self = new TravelokaCancelResponseBody();
        return TeaModel.build(map, self);
    }

    public TravelokaCancelResponseBody setData(TravelokaCancelResponseBodyData data) {
        this.data = data;
        return this;
    }
    public TravelokaCancelResponseBodyData getData() {
        return this.data;
    }

    public TravelokaCancelResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public TravelokaCancelResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public TravelokaCancelResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public TravelokaCancelResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public TravelokaCancelResponseBody setTracerId(String tracerId) {
        this.tracerId = tracerId;
        return this;
    }
    public String getTracerId() {
        return this.tracerId;
    }

    public static class TravelokaCancelResponseBodyData extends TeaModel {
        @NameInMap("TracerId")
        public String tracerId;

        @NameInMap("failedRoomBookingIds")
        public java.util.List<String> failedRoomBookingIds;

        /**
         * <strong>example:</strong>
         * <p>ON123456</p>
         */
        @NameInMap("issuanceId")
        public String issuanceId;

        /**
         * <strong>example:</strong>
         * <p>OK</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <strong>example:</strong>
         * <p>U1</p>
         */
        @NameInMap("uniqueId")
        public String uniqueId;

        public static TravelokaCancelResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            TravelokaCancelResponseBodyData self = new TravelokaCancelResponseBodyData();
            return TeaModel.build(map, self);
        }

        public TravelokaCancelResponseBodyData setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaCancelResponseBodyData setFailedRoomBookingIds(java.util.List<String> failedRoomBookingIds) {
            this.failedRoomBookingIds = failedRoomBookingIds;
            return this;
        }
        public java.util.List<String> getFailedRoomBookingIds() {
            return this.failedRoomBookingIds;
        }

        public TravelokaCancelResponseBodyData setIssuanceId(String issuanceId) {
            this.issuanceId = issuanceId;
            return this;
        }
        public String getIssuanceId() {
            return this.issuanceId;
        }

        public TravelokaCancelResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public TravelokaCancelResponseBodyData setUniqueId(String uniqueId) {
            this.uniqueId = uniqueId;
            return this;
        }
        public String getUniqueId() {
            return this.uniqueId;
        }

    }

}
