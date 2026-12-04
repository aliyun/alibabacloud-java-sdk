// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetIfSupportMultiAzResponseBody extends TeaModel {
    /**
     * <p>Indicates whether multi-zone projects can be created. A value of true indicates that the tenant and region associated with the current call support this feature, and false indicates that they do not.</p>
     */
    @NameInMap("data")
    public Boolean data;

    /**
     * <p>The error code returned when the call fails. The example indicates an internal server error.</p>
     * 
     * <strong>example:</strong>
     * <p>INTERNAL_SERVER_ERROR</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the call fails. The example indicates an internal server error.</p>
     * 
     * <strong>example:</strong>
     * <p>Internal Server Error</p>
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
     * <p>The request ID of the API call. You can use this ID to query request logs and troubleshoot exceptions.</p>
     * 
     * <strong>example:</strong>
     * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetIfSupportMultiAzResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetIfSupportMultiAzResponseBody self = new GetIfSupportMultiAzResponseBody();
        return TeaModel.build(map, self);
    }

    public GetIfSupportMultiAzResponseBody setData(Boolean data) {
        this.data = data;
        return this;
    }
    public Boolean getData() {
        return this.data;
    }

    public GetIfSupportMultiAzResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetIfSupportMultiAzResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetIfSupportMultiAzResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetIfSupportMultiAzResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
