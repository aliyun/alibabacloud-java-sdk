// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetDiagnosisCountResponseBody extends TeaModel {
    /**
     * <p>The number of diagnostic scenario records that match the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>12</p>
     */
    @NameInMap("data")
    public Long data;

    /**
     * <p>The error code. This parameter is empty if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>NO_PERMISSION</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message. This parameter is empty if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Access denied.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code in the response body. This parameter is empty if the query is successful.</p>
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

    public static GetDiagnosisCountResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetDiagnosisCountResponseBody self = new GetDiagnosisCountResponseBody();
        return TeaModel.build(map, self);
    }

    public GetDiagnosisCountResponseBody setData(Long data) {
        this.data = data;
        return this;
    }
    public Long getData() {
        return this.data;
    }

    public GetDiagnosisCountResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetDiagnosisCountResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetDiagnosisCountResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetDiagnosisCountResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
