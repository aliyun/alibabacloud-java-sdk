// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dyplsapi20170525.models;

import com.aliyun.tea.*;

public class UnlockSecretNoResponseBody extends TeaModel {
    /**
     * <p>The request status code.</p>
     * <ul>
     * <li>OK: The request succeeded.</li>
     * <li>For other error codes, see <a href="https://help.aliyun.com/document_detail/109196.html">Error codes</a>.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The description of the status code.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>2D1AEB96-96D0-454E-B0DC-AE2A8DF08020</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UnlockSecretNoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UnlockSecretNoResponseBody self = new UnlockSecretNoResponseBody();
        return TeaModel.build(map, self);
    }

    public UnlockSecretNoResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UnlockSecretNoResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UnlockSecretNoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
