// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class UpdateSessionScanTaskResponseBody extends TeaModel {
    /**
     * <p>The business status code. A value of 200 indicates success. A backend error code, such as ERR.* or InvalidParameter.*, indicates failure.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The ID of the task definition, which is returned by the create or list task operation. The value is a positive integer in text format.</p>
     * 
     * <strong>example:</strong>
     * <p>1024</p>
     */
    @NameInMap("definitionId")
    public String definitionId;

    /**
     * <p>The error description. This parameter is empty if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request tracking ID.</p>
     * 
     * <strong>example:</strong>
     * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The current version of the task. When updating, pass the version number returned by the most recent query.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("version")
    public Integer version;

    public static UpdateSessionScanTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateSessionScanTaskResponseBody self = new UpdateSessionScanTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateSessionScanTaskResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateSessionScanTaskResponseBody setDefinitionId(String definitionId) {
        this.definitionId = definitionId;
        return this;
    }
    public String getDefinitionId() {
        return this.definitionId;
    }

    public UpdateSessionScanTaskResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateSessionScanTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateSessionScanTaskResponseBody setVersion(Integer version) {
        this.version = version;
        return this;
    }
    public Integer getVersion() {
        return this.version;
    }

}
