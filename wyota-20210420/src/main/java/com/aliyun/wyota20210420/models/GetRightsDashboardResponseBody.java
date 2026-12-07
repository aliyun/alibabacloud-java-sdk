// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class GetRightsDashboardResponseBody extends TeaModel {
    /**
     * <p>The status code that indicates the business processing result. If the call fails, you can use this code along with the error message for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>PARAM_ERROR</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The privilege information.</p>
     */
    @NameInMap("Data")
    public GetRightsDashboardResponseBodyData data;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>400</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The error message returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>parameter error</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID used to locate the call.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call is successful. true indicates success, and false indicates failure.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetRightsDashboardResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetRightsDashboardResponseBody self = new GetRightsDashboardResponseBody();
        return TeaModel.build(map, self);
    }

    public GetRightsDashboardResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetRightsDashboardResponseBody setData(GetRightsDashboardResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetRightsDashboardResponseBodyData getData() {
        return this.data;
    }

    public GetRightsDashboardResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetRightsDashboardResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetRightsDashboardResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetRightsDashboardResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetRightsDashboardResponseBodyData extends TeaModel {
        /**
         * <p>The number of privileges that failed to activate.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ActivateFailedCount")
        public Integer activateFailedCount;

        /**
         * <p>The number of privileges nearing expiration.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("NearExpireCount")
        public Integer nearExpireCount;

        /**
         * <p>The number of privileges pending activation.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("WaitActivateCount")
        public Integer waitActivateCount;

        public static GetRightsDashboardResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetRightsDashboardResponseBodyData self = new GetRightsDashboardResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetRightsDashboardResponseBodyData setActivateFailedCount(Integer activateFailedCount) {
            this.activateFailedCount = activateFailedCount;
            return this;
        }
        public Integer getActivateFailedCount() {
            return this.activateFailedCount;
        }

        public GetRightsDashboardResponseBodyData setNearExpireCount(Integer nearExpireCount) {
            this.nearExpireCount = nearExpireCount;
            return this;
        }
        public Integer getNearExpireCount() {
            return this.nearExpireCount;
        }

        public GetRightsDashboardResponseBodyData setWaitActivateCount(Integer waitActivateCount) {
            this.waitActivateCount = waitActivateCount;
            return this;
        }
        public Integer getWaitActivateCount() {
            return this.waitActivateCount;
        }

    }

}
