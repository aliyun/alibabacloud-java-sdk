// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeOfflineMachinesRequest extends TeaModel {
    /**
     * <p>The number of the page to return. Default value: <strong>1</strong>, which indicates that the first page is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The operating system.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeCriteria~~">DescribeCriteria</a> operation and set <strong>Name</strong> to <strong>osType</strong> to obtain the supported operating systems from the <strong>Values</strong> field.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>linux</p>
     */
    @NameInMap("Os")
    public String os;

    /**
     * <p>The number of backup files to return on each page. In the paging Settings for a paged query, the default value is <strong>5</strong>, which indicates that 5 backup files are displayed on each page.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The region where the server resides.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeCriteria~~">DescribeCriteria</a> operation and set <strong>Name</strong> to <strong>regionId</strong> to obtain the supported regions from the <strong>Values</strong> field.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionIdStr")
    public String regionIdStr;

    /**
     * <p>The region where the server resides.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeCriteria~~">DescribeCriteria</a> operation and set <strong>Name</strong> to <strong>regionId</strong> to obtain the supported regions from the <strong>Values</strong> field.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionNo")
    public String regionNo;

    /**
     * <p>The asset information to query. You can set this parameter to the asset name or public IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>172.20.XX.XX</p>
     */
    @NameInMap("Remark")
    public String remark;

    /**
     * <p>The ID of the member accounts (Alibaba Cloud account) in the resource folder.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The source IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>180.113.XX.XX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    /**
     * <p>The server vendor. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Alibaba Cloud asset</li>
     * <li><strong>1</strong>: Non-cloud asset</li>
     * <li><strong>2</strong>: IDC asset</li>
     * <li><strong>3</strong>, <strong>4</strong>, <strong>5</strong>, <strong>7</strong>: Other cloud asset</li>
     * <li><strong>8</strong>: Lightweight asset</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Vendor")
    public Integer vendor;

    public static DescribeOfflineMachinesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeOfflineMachinesRequest self = new DescribeOfflineMachinesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeOfflineMachinesRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public DescribeOfflineMachinesRequest setOs(String os) {
        this.os = os;
        return this;
    }
    public String getOs() {
        return this.os;
    }

    public DescribeOfflineMachinesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeOfflineMachinesRequest setRegionIdStr(String regionIdStr) {
        this.regionIdStr = regionIdStr;
        return this;
    }
    public String getRegionIdStr() {
        return this.regionIdStr;
    }

    public DescribeOfflineMachinesRequest setRegionNo(String regionNo) {
        this.regionNo = regionNo;
        return this;
    }
    public String getRegionNo() {
        return this.regionNo;
    }

    public DescribeOfflineMachinesRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public DescribeOfflineMachinesRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribeOfflineMachinesRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

    public DescribeOfflineMachinesRequest setVendor(Integer vendor) {
        this.vendor = vendor;
        return this;
    }
    public Integer getVendor() {
        return this.vendor;
    }

}
