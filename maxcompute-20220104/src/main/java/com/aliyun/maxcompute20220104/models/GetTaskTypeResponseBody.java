// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetTaskTypeResponseBody extends TeaModel {
    /**
     * <p>The task type of the job.</p>
     * 
     * <strong>example:</strong>
     * <p>SQL</p>
     */
    @NameInMap("data")
    public String data;

    /**
     * <p>The error code. This field is empty when the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>NO_PERMISSION</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message. This field is empty when the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Access denied.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The status code in the response body. This field is empty when the query is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique identifier of the request. You can use this ID to troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>4C10A9B2-301D-4D8F-A772-7EC99C000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetTaskTypeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetTaskTypeResponseBody self = new GetTaskTypeResponseBody();
        return TeaModel.build(map, self);
    }

    public GetTaskTypeResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public GetTaskTypeResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetTaskTypeResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetTaskTypeResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetTaskTypeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
