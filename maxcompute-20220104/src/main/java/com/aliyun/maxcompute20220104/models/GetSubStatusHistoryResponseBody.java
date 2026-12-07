// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetSubStatusHistoryResponseBody extends TeaModel {
    /**
     * <p>The list of sub-status history records of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;code&quot;:1010,&quot;description&quot;:&quot;Waiting&quot;}]</p>
     */
    @NameInMap("data")
    public Object data;

    /**
     * <p>The error code. This parameter is empty if the request succeeds.</p>
     * 
     * <strong>example:</strong>
     * <p>NO_PERMISSION</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message. This parameter is empty if the request succeeds.</p>
     * 
     * <strong>example:</strong>
     * <p>Access denied.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code in the response body. This parameter is empty if the query succeeds.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique identifier of the request, which can be used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>4C10A9B2-301D-4D8F-A772-7EC99C000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetSubStatusHistoryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSubStatusHistoryResponseBody self = new GetSubStatusHistoryResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSubStatusHistoryResponseBody setData(Object data) {
        this.data = data;
        return this;
    }
    public Object getData() {
        return this.data;
    }

    public GetSubStatusHistoryResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetSubStatusHistoryResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetSubStatusHistoryResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetSubStatusHistoryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
