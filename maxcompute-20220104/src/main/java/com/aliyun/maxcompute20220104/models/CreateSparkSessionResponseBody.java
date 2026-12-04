// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CreateSparkSessionResponseBody extends TeaModel {
    /**
     * <p>The ticket for the asynchronous creation request.</p>
     */
    @NameInMap("data")
    public CreateSparkSessionResponseBodyData data;

    /**
     * <p>The error code returned when the API request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>Bad Request</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the API request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>Invalid request parameter.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code of the API request.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique identifier of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>688003E1-D1B4-5468-957E-2FFB3AC8D79B</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static CreateSparkSessionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateSparkSessionResponseBody self = new CreateSparkSessionResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateSparkSessionResponseBody setData(CreateSparkSessionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateSparkSessionResponseBodyData getData() {
        return this.data;
    }

    public CreateSparkSessionResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public CreateSparkSessionResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public CreateSparkSessionResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public CreateSparkSessionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class CreateSparkSessionResponseBodyData extends TeaModel {
        /**
         * <p>The ticket ID of the creation request. Pass this value when you call GetSparkSession.</p>
         * 
         * <strong>example:</strong>
         * <p>3f82546c-fc23-49cb-97b9-001d69cc5218</p>
         */
        @NameInMap("ticketId")
        public String ticketId;

        public static CreateSparkSessionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateSparkSessionResponseBodyData self = new CreateSparkSessionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateSparkSessionResponseBodyData setTicketId(String ticketId) {
            this.ticketId = ticketId;
            return this;
        }
        public String getTicketId() {
            return this.ticketId;
        }

    }

}
