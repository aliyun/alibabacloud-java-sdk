// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class BatchGetDataSourceTablesShrinkRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>144544</p>
     */
    @NameInMap("DataSourceId")
    public Long dataSourceId;

    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Serverless_res_group_123456789012345_9876543210****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    @NameInMap("Tables")
    public String tablesShrink;

    public static BatchGetDataSourceTablesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchGetDataSourceTablesShrinkRequest self = new BatchGetDataSourceTablesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public BatchGetDataSourceTablesShrinkRequest setDataSourceId(Long dataSourceId) {
        this.dataSourceId = dataSourceId;
        return this;
    }
    public Long getDataSourceId() {
        return this.dataSourceId;
    }

    public BatchGetDataSourceTablesShrinkRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public BatchGetDataSourceTablesShrinkRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public BatchGetDataSourceTablesShrinkRequest setTablesShrink(String tablesShrink) {
        this.tablesShrink = tablesShrink;
        return this;
    }
    public String getTablesShrink() {
        return this.tablesShrink;
    }

}
