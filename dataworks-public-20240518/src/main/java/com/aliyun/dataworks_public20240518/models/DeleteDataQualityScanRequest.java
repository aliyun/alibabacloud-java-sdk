// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class DeleteDataQualityScanRequest extends TeaModel {
    /**
     * <p>The deprecated parameter. No configuration is required.</p>
     * 
     * <strong>example:</strong>
     * <p>null</p>
     */
    @NameInMap("Description")
    @Deprecated
    public String description;

    /**
     * <p>The ID of the data quality monitoring.</p>
     * 
     * <strong>example:</strong>
     * <p>123123</p>
     */
    @NameInMap("Id")
    public Long id;

    public static DeleteDataQualityScanRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteDataQualityScanRequest self = new DeleteDataQualityScanRequest();
        return TeaModel.build(map, self);
    }

    @Deprecated
    public DeleteDataQualityScanRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public DeleteDataQualityScanRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

}
