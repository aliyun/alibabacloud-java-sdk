// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CloneDataSourceRequest extends TeaModel {
    /**
     * <p>The name of the new data source. The name can contain letters, digits, and underscores (_), must start with a letter, and can be up to 60 characters in length. The name must be unique within the workspace and environment of the source data source.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>demo_holo_datasource</p>
     */
    @NameInMap("CloneDataSourceName")
    public String cloneDataSourceName;

    /**
     * <p>The ID of the data source to clone. Call the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListDataSources">ListDataSources</a> operation and select the data source ID for the corresponding environment from <code>PagingInfo.DataSources[].DataSource[].Id</code>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1603612</p>
     */
    @NameInMap("Id")
    public Long id;

    public static CloneDataSourceRequest build(java.util.Map<String, ?> map) throws Exception {
        CloneDataSourceRequest self = new CloneDataSourceRequest();
        return TeaModel.build(map, self);
    }

    public CloneDataSourceRequest setCloneDataSourceName(String cloneDataSourceName) {
        this.cloneDataSourceName = cloneDataSourceName;
        return this;
    }
    public String getCloneDataSourceName() {
        return this.cloneDataSourceName;
    }

    public CloneDataSourceRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

}
