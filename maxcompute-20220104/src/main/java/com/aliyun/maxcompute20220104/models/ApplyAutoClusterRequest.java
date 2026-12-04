// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ApplyAutoClusterRequest extends TeaModel {
    /**
     * <p>The date of the analysis batch used to find the suggestions to be applied. The format is yyyyMMdd.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20251123</p>
     */
    @NameInMap("date")
    public String date;

    /**
     * <p>The name of the schema to which the table belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>sales</p>
     */
    @NameInMap("schema")
    public String schema;

    public static ApplyAutoClusterRequest build(java.util.Map<String, ?> map) throws Exception {
        ApplyAutoClusterRequest self = new ApplyAutoClusterRequest();
        return TeaModel.build(map, self);
    }

    public ApplyAutoClusterRequest setDate(String date) {
        this.date = date;
        return this;
    }
    public String getDate() {
        return this.date;
    }

    public ApplyAutoClusterRequest setSchema(String schema) {
        this.schema = schema;
        return this;
    }
    public String getSchema() {
        return this.schema;
    }

}
