// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CreateContextModelResponseBody extends TeaModel {
    /**
     * <p>The call result status. If the creation is successful, <code>success</code> is returned. If the call fails, the error is indicated by the HTTP status code and <code>errorCode</code>, and this field is not returned.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("status")
    public String status;

    public static CreateContextModelResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateContextModelResponseBody self = new CreateContextModelResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateContextModelResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
