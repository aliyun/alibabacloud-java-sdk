// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class TestDataSourceConnectivityRequest extends TeaModel {
    /**
     * <p>The ID of the data source to be tested. Call <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListDataSources">ListDataSources</a> and select the data source ID for the corresponding environment from PagingInfo.DataSources[].DataSource[].Id.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>144544</p>
     */
    @NameInMap("DataSourceId")
    public Long dataSourceId;

    /**
     * <p>The ID of the DataWorks workspace where the connectivity test is performed.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    /**
     * <p>The ID of the resource group on which the connectivity test is performed. Select a resource group available to the workspace specified by ProjectId.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Serverless_res_group_524257424564736_6831777003XXXXX</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    public static TestDataSourceConnectivityRequest build(java.util.Map<String, ?> map) throws Exception {
        TestDataSourceConnectivityRequest self = new TestDataSourceConnectivityRequest();
        return TeaModel.build(map, self);
    }

    public TestDataSourceConnectivityRequest setDataSourceId(Long dataSourceId) {
        this.dataSourceId = dataSourceId;
        return this;
    }
    public Long getDataSourceId() {
        return this.dataSourceId;
    }

    public TestDataSourceConnectivityRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public TestDataSourceConnectivityRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

}
