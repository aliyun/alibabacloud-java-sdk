// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CreateDisasterRecoveryResponseBody extends TeaModel {
    /**
     * <p>The zone-disaster recovery configuration ID of the project returned after the creation succeeds. The data type is long.</p>
     * 
     * <strong>example:</strong>
     * <p>12345</p>
     */
    @NameInMap("data")
    public Long data;

    /**
     * <p>The error code returned when the request fails. For example, ILLEGAL_ARGUMENT is returned when the region of the project cannot be determined.</p>
     * 
     * <strong>example:</strong>
     * <p>ILLEGAL_ARGUMENT</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>region parameter is required for project disaster recovery</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code of the request. The value is 200 if the creation succeeds.</p>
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

    public static CreateDisasterRecoveryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateDisasterRecoveryResponseBody self = new CreateDisasterRecoveryResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateDisasterRecoveryResponseBody setData(Long data) {
        this.data = data;
        return this;
    }
    public Long getData() {
        return this.data;
    }

    public CreateDisasterRecoveryResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public CreateDisasterRecoveryResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public CreateDisasterRecoveryResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public CreateDisasterRecoveryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
