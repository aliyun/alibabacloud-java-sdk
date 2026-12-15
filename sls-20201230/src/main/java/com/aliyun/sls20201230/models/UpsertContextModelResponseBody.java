// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class UpsertContextModelResponseBody extends TeaModel {
    /**
     * <p>The status of the call result. If the write operation is successful, success is returned. A single model can contain up to 50,000 elements, and a single request can include up to 2,000 elements. If either limit is exceeded, no elements are written in the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("status")
    public String status;

    public static UpsertContextModelResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpsertContextModelResponseBody self = new UpsertContextModelResponseBody();
        return TeaModel.build(map, self);
    }

    public UpsertContextModelResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
