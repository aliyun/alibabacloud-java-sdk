// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetExistUserResourceRegionResponseBody extends TeaModel {
    /**
     * <p>The list of region IDs that have matching resources. An empty list is returned if no matching resources are found.</p>
     */
    @NameInMap("data")
    public java.util.List<String> data;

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
     * <p>The request ID of the API call. You can use this ID to query request logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetExistUserResourceRegionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetExistUserResourceRegionResponseBody self = new GetExistUserResourceRegionResponseBody();
        return TeaModel.build(map, self);
    }

    public GetExistUserResourceRegionResponseBody setData(java.util.List<String> data) {
        this.data = data;
        return this;
    }
    public java.util.List<String> getData() {
        return this.data;
    }

    public GetExistUserResourceRegionResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetExistUserResourceRegionResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetExistUserResourceRegionResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetExistUserResourceRegionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
