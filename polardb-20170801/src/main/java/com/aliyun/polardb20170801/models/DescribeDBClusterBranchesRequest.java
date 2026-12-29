// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class DescribeDBClusterBranchesRequest extends TeaModel {
    /**
     * <p>The ID of the PolarDB for MySQL cluster.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pc-bp1example</p>
     */
    @NameInMap("DBClusterId")
    public String DBClusterId;

    /**
     * <p>This parameter takes effect only when StatusOnly is set to false. Default value: 1. Minimum value: 1. If StatusOnly is set to true, this parameter is ignored and validated by the backend based on the query mode.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>This parameter takes effect only when StatusOnly is set to false. Default value: 30. Valid values: 1 to 100. If StatusOnly is set to true, this parameter is ignored and validated by the backend based on the query mode.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>Specifies whether to query only the persistent control status. Default value: true. If you set this parameter to true, the kernel branch list is not queried. If you explicitly set this parameter to false, the branch list and pagination information are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("StatusOnly")
    public Boolean statusOnly;

    public static DescribeDBClusterBranchesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeDBClusterBranchesRequest self = new DescribeDBClusterBranchesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeDBClusterBranchesRequest setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public DescribeDBClusterBranchesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeDBClusterBranchesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeDBClusterBranchesRequest setStatusOnly(Boolean statusOnly) {
        this.statusOnly = statusOnly;
        return this;
    }
    public Boolean getStatusOnly() {
        return this.statusOnly;
    }

}
