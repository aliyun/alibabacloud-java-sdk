// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class UpsertSourceModelResponseBody extends TeaModel {
    /**
     * <p>The status of the operation. If the write operation succeeds, success is returned. A single model supports up to 50,000 elements, and a single request supports up to 2,000 elements. If the limit is exceeded, no elements are written in the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("status")
    public String status;

    public static UpsertSourceModelResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpsertSourceModelResponseBody self = new UpsertSourceModelResponseBody();
        return TeaModel.build(map, self);
    }

    public UpsertSourceModelResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
