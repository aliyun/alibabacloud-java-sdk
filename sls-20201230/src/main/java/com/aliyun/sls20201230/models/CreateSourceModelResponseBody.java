// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CreateSourceModelResponseBody extends TeaModel {
    /**
     * <p>The status of the call result. If the request is accepted, the value is fixed to success. Modeling is an asynchronous process. A return value of success only indicates that the task has been submitted. To check whether the model is ready, call GetSourceModelStatus.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("status")
    public String status;

    public static CreateSourceModelResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateSourceModelResponseBody self = new CreateSourceModelResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateSourceModelResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
