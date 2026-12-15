// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class DescribeDBClusterBranchesResponseBody extends TeaModel {
    /**
     * <p>Indicates whether the branch feature is enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("BranchEnabled")
    public Boolean branchEnabled;

    /**
     * <p>Indicates whether the proxy connection pool is disabled due to the branch feature.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ConnectionPoolDisabled")
    public Boolean connectionPoolDisabled;

    /**
     * <p>The ID of the PolarDB for MySQL cluster.</p>
     * 
     * <strong>example:</strong>
     * <p>pc-bp1example</p>
     */
    @NameInMap("DBClusterId")
    public String DBClusterId;

    /**
     * <p>This field is returned only when StatusOnly is set to false. An empty array in list mode has a different meaning from the absence of this field in status mode.</p>
     */
    @NameInMap("Items")
    public java.util.List<DescribeDBClusterBranchesResponseBodyItems> items;

    /**
     * <p>This field is returned only in branch list mode. It is not returned in status query mode.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>This field is returned only in branch list mode. It is not returned in status query mode.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>F45FFACC-8A34-4D8C-8D98-4313C73D3529</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The status of the branch feature. Valid values: ON, OFF, and UNKNOWN. ON indicates that the feature is enabled. OFF indicates that the feature is disabled. UNKNOWN indicates that the control status cannot be determined. The backend status is retained, and UNKNOWN is not converted to OFF.</p>
     * 
     * <strong>example:</strong>
     * <p>ON</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>This field is returned only in branch list mode. It is not returned in status query mode.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static DescribeDBClusterBranchesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeDBClusterBranchesResponseBody self = new DescribeDBClusterBranchesResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeDBClusterBranchesResponseBody setBranchEnabled(Boolean branchEnabled) {
        this.branchEnabled = branchEnabled;
        return this;
    }
    public Boolean getBranchEnabled() {
        return this.branchEnabled;
    }

    public DescribeDBClusterBranchesResponseBody setConnectionPoolDisabled(Boolean connectionPoolDisabled) {
        this.connectionPoolDisabled = connectionPoolDisabled;
        return this;
    }
    public Boolean getConnectionPoolDisabled() {
        return this.connectionPoolDisabled;
    }

    public DescribeDBClusterBranchesResponseBody setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public DescribeDBClusterBranchesResponseBody setItems(java.util.List<DescribeDBClusterBranchesResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<DescribeDBClusterBranchesResponseBodyItems> getItems() {
        return this.items;
    }

    public DescribeDBClusterBranchesResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeDBClusterBranchesResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeDBClusterBranchesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeDBClusterBranchesResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DescribeDBClusterBranchesResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeDBClusterBranchesResponseBodyItems extends TeaModel {
        /**
         * <p>The branch name. The name and letter case returned by the backend are retained.</p>
         * 
         * <strong>example:</strong>
         * <p>dev</p>
         */
        @NameInMap("BranchName")
        public String branchName;

        public static DescribeDBClusterBranchesResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            DescribeDBClusterBranchesResponseBodyItems self = new DescribeDBClusterBranchesResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public DescribeDBClusterBranchesResponseBodyItems setBranchName(String branchName) {
            this.branchName = branchName;
            return this;
        }
        public String getBranchName() {
            return this.branchName;
        }

    }

}
