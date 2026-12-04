// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class RemoveMyFocusResourceResponseBody extends TeaModel {
    /**
     * <p>The result returned after the unwatch request is successfully processed.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("data")
    public String data;

    /**
     * <p>The error code returned when the call fails. The example indicates an internal server error.</p>
     * 
     * <strong>example:</strong>
     * <p>INTERNAL_SERVER_ERROR</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the call fails. The example indicates that a database operation failed.</p>
     * 
     * <strong>example:</strong>
     * <p>Database operation failed</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code of the error response. The example indicates that the server encountered an unexpected exception.</p>
     * 
     * <strong>example:</strong>
     * <p>500</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The ID of the request. You can use this ID to query request logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static RemoveMyFocusResourceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RemoveMyFocusResourceResponseBody self = new RemoveMyFocusResourceResponseBody();
        return TeaModel.build(map, self);
    }

    public RemoveMyFocusResourceResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public RemoveMyFocusResourceResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public RemoveMyFocusResourceResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public RemoveMyFocusResourceResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public RemoveMyFocusResourceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
