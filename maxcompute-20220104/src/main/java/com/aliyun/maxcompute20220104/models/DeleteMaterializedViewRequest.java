// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class DeleteMaterializedViewRequest extends TeaModel {
    /**
     * <p>The name of the schema to which the materialized view belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("schema")
    public String schema;

    public static DeleteMaterializedViewRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteMaterializedViewRequest self = new DeleteMaterializedViewRequest();
        return TeaModel.build(map, self);
    }

    public DeleteMaterializedViewRequest setSchema(String schema) {
        this.schema = schema;
        return this;
    }
    public String getSchema() {
        return this.schema;
    }

}
