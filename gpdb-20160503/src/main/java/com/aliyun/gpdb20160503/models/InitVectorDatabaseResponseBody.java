// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class InitVectorDatabaseResponseBody extends TeaModel {
    /**
     * <p>The details of the error message.</p>
     * 
     * <strong>example:</strong>
     * <p>failed to connect database, detailMsg: getConnection fail::SQL State: 28P01, Error Code: 0, Error Message: FATAL: password</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>ABB39CC3-4488-4857-905D-2E4A051D0521</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The execution status of the API operation. Valid values:</p>
     * <ul>
     * <li><strong>success</strong>: The execution succeeded.</li>
     * <li><strong>fail</strong>: The execution failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Status")
    public String status;

    public static InitVectorDatabaseResponseBody build(java.util.Map<String, ?> map) throws Exception {
        InitVectorDatabaseResponseBody self = new InitVectorDatabaseResponseBody();
        return TeaModel.build(map, self);
    }

    public InitVectorDatabaseResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public InitVectorDatabaseResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public InitVectorDatabaseResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
