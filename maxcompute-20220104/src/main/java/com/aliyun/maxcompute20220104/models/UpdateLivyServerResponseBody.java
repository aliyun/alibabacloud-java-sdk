// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateLivyServerResponseBody extends TeaModel {
    /**
     * <p>Returns ok if the update request is processed successfully.</p>
     * 
     * <strong>example:</strong>
     * <p>ok</p>
     */
    @NameInMap("data")
    public String data;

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

    public static UpdateLivyServerResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateLivyServerResponseBody self = new UpdateLivyServerResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateLivyServerResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public UpdateLivyServerResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public UpdateLivyServerResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public UpdateLivyServerResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public UpdateLivyServerResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
