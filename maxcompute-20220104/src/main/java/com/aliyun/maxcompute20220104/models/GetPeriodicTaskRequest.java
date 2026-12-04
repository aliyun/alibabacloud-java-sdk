// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetPeriodicTaskRequest extends TeaModel {
    @NameInMap("schema")
    public String schema;

    public static GetPeriodicTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        GetPeriodicTaskRequest self = new GetPeriodicTaskRequest();
        return TeaModel.build(map, self);
    }

    public GetPeriodicTaskRequest setSchema(String schema) {
        this.schema = schema;
        return this;
    }
    public String getSchema() {
        return this.schema;
    }

}
