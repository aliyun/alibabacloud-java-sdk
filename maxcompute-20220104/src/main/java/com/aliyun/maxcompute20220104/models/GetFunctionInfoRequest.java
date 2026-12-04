// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetFunctionInfoRequest extends TeaModel {
    /**
     * <p>The name of the target schema.</p>
     * 
     * <strong>example:</strong>
     * <p>example_schema</p>
     */
    @NameInMap("schemaName")
    public String schemaName;

    public static GetFunctionInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        GetFunctionInfoRequest self = new GetFunctionInfoRequest();
        return TeaModel.build(map, self);
    }

    public GetFunctionInfoRequest setSchemaName(String schemaName) {
        this.schemaName = schemaName;
        return this;
    }
    public String getSchemaName() {
        return this.schemaName;
    }

}
