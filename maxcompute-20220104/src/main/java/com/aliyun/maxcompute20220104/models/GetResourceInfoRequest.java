// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetResourceInfoRequest extends TeaModel {
    /**
     * <p>The name of the schema.</p>
     * 
     * <strong>example:</strong>
     * <p>example_schema</p>
     */
    @NameInMap("schemaName")
    public String schemaName;

    public static GetResourceInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        GetResourceInfoRequest self = new GetResourceInfoRequest();
        return TeaModel.build(map, self);
    }

    public GetResourceInfoRequest setSchemaName(String schemaName) {
        this.schemaName = schemaName;
        return this;
    }
    public String getSchemaName() {
        return this.schemaName;
    }

}
