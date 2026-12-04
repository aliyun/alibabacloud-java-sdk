// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoMvDetailRequest extends TeaModel {
    /**
     * <p>The schema to which the view belongs. Default value: default. This parameter is not used for filtering because the current detail query matches by project and name.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("schema")
    public String schema;

    public static GetAutoMvDetailRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAutoMvDetailRequest self = new GetAutoMvDetailRequest();
        return TeaModel.build(map, self);
    }

    public GetAutoMvDetailRequest setSchema(String schema) {
        this.schema = schema;
        return this;
    }
    public String getSchema() {
        return this.schema;
    }

}
