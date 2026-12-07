// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class DeleteDisasterRecoveryResponseBody extends TeaModel {
    /**
     * <p>The returned data. The value is success if the request is processed successfully. This value is also returned if the project passes the tenant ownership check but has no disaster recovery configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("data")
    public String data;

    /**
     * <p>The error code returned when the request fails. For example, if you request to disable disaster recovery while it is being initialized, ILLEGAL_REQUEST is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>ILLEGAL_REQUEST</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>Can&quot;t delete project disaster recovery when it is initialing</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code of the request. The value is 200 if the request is successful, or 400 if disaster recovery is being initialized.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique identifier of the request. You can provide this value for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static DeleteDisasterRecoveryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteDisasterRecoveryResponseBody self = new DeleteDisasterRecoveryResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteDisasterRecoveryResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public DeleteDisasterRecoveryResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public DeleteDisasterRecoveryResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public DeleteDisasterRecoveryResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public DeleteDisasterRecoveryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
