// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeAvailableInstanceTypesRequest extends TeaModel {
    /**
     * <p>The billing method.</p>
     * 
     * <strong>example:</strong>
     * <p>PostPaid</p>
     */
    @NameInMap("ChargeType")
    public String chargeType;

    /**
     * <p>The disk type.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cloud_efficiency</p>
     */
    @NameInMap("DiskType")
    public String diskType;

    /**
     * <p>The query filter expression. Separate multiple expressions with semicolons (;). An expression consists of a key, an operator, and a value.</p>
     * <p>Supported keys:</p>
     * <ul>
     * <li>vcpu: the number of vCPUs of the instance type.</li>
     * <li>memory: the memory size of the instance type.</li>
     * </ul>
     * <p>Supported operators include &lt;, &lt;=, &gt;, &gt;=, and =. The value must be an integer.</p>
     * 
     * <strong>example:</strong>
     * <p>vcpu&gt;=2;vcpu&lt;16;memory&gt;=4;</p>
     */
    @NameInMap("Filter")
    public String filter;

    /**
     * <p>Specifies whether the instance is I/O optimized.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IoOptimized")
    public Boolean ioOptimized;

    /**
     * <p>The network type.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc</p>
     */
    @NameInMap("Network")
    public String network;

    /**
     * <p>The sort order.</p>
     * 
     * <strong>example:</strong>
     * <p>asc</p>
     */
    @NameInMap("Order")
    public String order;

    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The page size.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("Region")
    public String region;

    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>The sort criterion.</p>
     * 
     * <strong>example:</strong>
     * <p>vcpu</p>
     */
    @NameInMap("SortBy")
    public String sortBy;

    /**
     * <p>Specifies whether to use the user role to query available instance types. By default, the Hybrid Disaster Recovery service account is used. You must enable this parameter to query specific whitelisted instance types.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("UserClient")
    public Boolean userClient;

    /**
     * <p>The zone ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing-g</p>
     */
    @NameInMap("ZoneId")
    public String zoneId;

    public static DescribeAvailableInstanceTypesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeAvailableInstanceTypesRequest self = new DescribeAvailableInstanceTypesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeAvailableInstanceTypesRequest setChargeType(String chargeType) {
        this.chargeType = chargeType;
        return this;
    }
    public String getChargeType() {
        return this.chargeType;
    }

    public DescribeAvailableInstanceTypesRequest setDiskType(String diskType) {
        this.diskType = diskType;
        return this;
    }
    public String getDiskType() {
        return this.diskType;
    }

    public DescribeAvailableInstanceTypesRequest setFilter(String filter) {
        this.filter = filter;
        return this;
    }
    public String getFilter() {
        return this.filter;
    }

    public DescribeAvailableInstanceTypesRequest setIoOptimized(Boolean ioOptimized) {
        this.ioOptimized = ioOptimized;
        return this;
    }
    public Boolean getIoOptimized() {
        return this.ioOptimized;
    }

    public DescribeAvailableInstanceTypesRequest setNetwork(String network) {
        this.network = network;
        return this;
    }
    public String getNetwork() {
        return this.network;
    }

    public DescribeAvailableInstanceTypesRequest setOrder(String order) {
        this.order = order;
        return this;
    }
    public String getOrder() {
        return this.order;
    }

    public DescribeAvailableInstanceTypesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeAvailableInstanceTypesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeAvailableInstanceTypesRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public DescribeAvailableInstanceTypesRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public DescribeAvailableInstanceTypesRequest setSortBy(String sortBy) {
        this.sortBy = sortBy;
        return this;
    }
    public String getSortBy() {
        return this.sortBy;
    }

    public DescribeAvailableInstanceTypesRequest setUserClient(Boolean userClient) {
        this.userClient = userClient;
        return this;
    }
    public Boolean getUserClient() {
        return this.userClient;
    }

    public DescribeAvailableInstanceTypesRequest setZoneId(String zoneId) {
        this.zoneId = zoneId;
        return this;
    }
    public String getZoneId() {
        return this.zoneId;
    }

}
