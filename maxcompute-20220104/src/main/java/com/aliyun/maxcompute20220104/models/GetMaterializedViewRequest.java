// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMaterializedViewRequest extends TeaModel {
    /**
     * <p>The name of the schema to which the materialized view belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("schema")
    public String schema;

    public static GetMaterializedViewRequest build(java.util.Map<String, ?> map) throws Exception {
        GetMaterializedViewRequest self = new GetMaterializedViewRequest();
        return TeaModel.build(map, self);
    }

    public GetMaterializedViewRequest setSchema(String schema) {
        this.schema = schema;
        return this;
    }
    public String getSchema() {
        return this.schema;
    }

}
