// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeCustomBlockInstancesRequest extends TeaModel {
    /**
     * <p>The IP address blocked to prevent brute-force attacks.</p>
     * <blockquote>
     * <p>Invoke the <a href="~~DescribeCustomBlockRecords~~">DescribeCustomBlockRecords</a> operation to obtain this parameter.</p>
     * </blockquote>
     * <p>This parameter is required. If it is not provided, the service returns an InvalidParam fault (HTTP 400), and the error message is: The parameter blockIp should not be empty.</p>
     * 
     * <strong>example:</strong>
     * <p>47.92.33.1xx</p>
     */
    @NameInMap("BlockIp")
    public String blockIp;

    /**
     * <p>The traffic direction disabled in the custom rule.
     * Valid values:</p>
     * <ul>
     * <li><strong>in</strong>: Inbound traffic. </li>
     * <li><strong>out</strong>: Outbound traffic.</li>
     * </ul>
     * <p>This parameter is required. If it is not provided, the service returns an InvalidParam fault (HTTP 400), and the error message is: The parameter bound should not be empty.</p>
     * <blockquote>
     * <p>Invoke the <a href="~~DescribeCustomBlockRecords~~">DescribeCustomBlockRecords</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>in</p>
     */
    @NameInMap("Bound")
    public String bound;

    /**
     * <p>The page number of the returned results. Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>8</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The number of check item entries to display on each page during paging in a paged query. Default value: <strong>20</strong>, which indicates that 20 check item entries are displayed on each page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The enabling status of the rule for the corresponding instance.</p>
     * <ul>
     * <li><strong>2</strong>: Failed to enable.</li>
     * <li><strong>1</strong>: Enabled.</li>
     * <li><strong>0</strong>: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Status")
    public Integer status;

    public static DescribeCustomBlockInstancesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeCustomBlockInstancesRequest self = new DescribeCustomBlockInstancesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeCustomBlockInstancesRequest setBlockIp(String blockIp) {
        this.blockIp = blockIp;
        return this;
    }
    public String getBlockIp() {
        return this.blockIp;
    }

    public DescribeCustomBlockInstancesRequest setBound(String bound) {
        this.bound = bound;
        return this;
    }
    public String getBound() {
        return this.bound;
    }

    public DescribeCustomBlockInstancesRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public DescribeCustomBlockInstancesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeCustomBlockInstancesRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribeCustomBlockInstancesRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public DescribeCustomBlockInstancesRequest setStatus(Integer status) {
        this.status = status;
        return this;
    }
    public Integer getStatus() {
        return this.status;
    }

}
