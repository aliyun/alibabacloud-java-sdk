// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CreateMaterializedViewRequest extends TeaModel {
    /**
     * <p>The JSON request body. name is the name of the new view, and id is the recommendation identifier. You can specify lifeCycle in days, refreshIntervalMin in minutes, or refreshCron as a cron expression.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;name&quot;:&quot;mv_sales_daily&quot;,&quot;id&quot;:&quot;a7b1d9e0f43c25a8&quot;,&quot;lifeCycle&quot;:&quot;30&quot;,&quot;refreshIntervalMin&quot;:&quot;60&quot;}</p>
     */
    @NameInMap("body")
    public String body;

    /**
     * <p>The name of the schema to which the materialized view belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("schema")
    public String schema;

    public static CreateMaterializedViewRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateMaterializedViewRequest self = new CreateMaterializedViewRequest();
        return TeaModel.build(map, self);
    }

    public CreateMaterializedViewRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

    public CreateMaterializedViewRequest setSchema(String schema) {
        this.schema = schema;
        return this;
    }
    public String getSchema() {
        return this.schema;
    }

}
