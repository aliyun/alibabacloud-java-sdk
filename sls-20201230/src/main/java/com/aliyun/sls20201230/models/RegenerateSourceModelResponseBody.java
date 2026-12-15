// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class RegenerateSourceModelResponseBody extends TeaModel {
    /**
     * <p>The status of the operation. If the request is accepted, success is returned. Regeneration is an asynchronous process. A success response only indicates that the task has been submitted. To check whether the model is ready, call GetSourceModelStatus.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("status")
    public String status;

    public static RegenerateSourceModelResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RegenerateSourceModelResponseBody self = new RegenerateSourceModelResponseBody();
        return TeaModel.build(map, self);
    }

    public RegenerateSourceModelResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
