// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class PreviewTableRequest extends TeaModel {
    /**
     * <p>The maximum number of rows to return for the preview. Default value: 10. The value cannot exceed the upper limit configured on the server.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxItem")
    public Integer maxItem;

    /**
     * <p>The name of the target schema.</p>
     * 
     * <strong>example:</strong>
     * <p>example_schema</p>
     */
    @NameInMap("schemaName")
    public String schemaName;

    public static PreviewTableRequest build(java.util.Map<String, ?> map) throws Exception {
        PreviewTableRequest self = new PreviewTableRequest();
        return TeaModel.build(map, self);
    }

    public PreviewTableRequest setMaxItem(Integer maxItem) {
        this.maxItem = maxItem;
        return this;
    }
    public Integer getMaxItem() {
        return this.maxItem;
    }

    public PreviewTableRequest setSchemaName(String schemaName) {
        this.schemaName = schemaName;
        return this;
    }
    public String getSchemaName() {
        return this.schemaName;
    }

}
