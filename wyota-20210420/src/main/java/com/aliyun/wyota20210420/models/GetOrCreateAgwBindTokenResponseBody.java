// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class GetOrCreateAgwBindTokenResponseBody extends TeaModel {
    /**
     * <p>The status code that indicates the business processing result. If the call fails, you can use this code along with the error message for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>PARAM_ERROR</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The gateway binding credential for the terminal group.</p>
     */
    @NameInMap("Data")
    public GetOrCreateAgwBindTokenResponseBodyData data;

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
     * <p>Indicates whether the call was successful. A value of true indicates success, and a value of false indicates failure.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetOrCreateAgwBindTokenResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetOrCreateAgwBindTokenResponseBody self = new GetOrCreateAgwBindTokenResponseBody();
        return TeaModel.build(map, self);
    }

    public GetOrCreateAgwBindTokenResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetOrCreateAgwBindTokenResponseBody setData(GetOrCreateAgwBindTokenResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetOrCreateAgwBindTokenResponseBodyData getData() {
        return this.data;
    }

    public GetOrCreateAgwBindTokenResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetOrCreateAgwBindTokenResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetOrCreateAgwBindTokenResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetOrCreateAgwBindTokenResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetOrCreateAgwBindTokenResponseBodyData extends TeaModel {
        /**
         * <p>The expiration time of the credential.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-31 18:30:45:123</p>
         */
        @NameInMap("ExpireTime")
        public String expireTime;

        /**
         * <p>The binding credential.</p>
         * 
         * <strong>example:</strong>
         * <p>AB12CD</p>
         */
        @NameInMap("Ticket")
        public String ticket;

        public static GetOrCreateAgwBindTokenResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetOrCreateAgwBindTokenResponseBodyData self = new GetOrCreateAgwBindTokenResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetOrCreateAgwBindTokenResponseBodyData setExpireTime(String expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public String getExpireTime() {
            return this.expireTime;
        }

        public GetOrCreateAgwBindTokenResponseBodyData setTicket(String ticket) {
            this.ticket = ticket;
            return this;
        }
        public String getTicket() {
            return this.ticket;
        }

    }

}
