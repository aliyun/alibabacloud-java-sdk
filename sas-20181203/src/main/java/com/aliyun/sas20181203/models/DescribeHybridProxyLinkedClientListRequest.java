// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeHybridProxyLinkedClientListRequest extends TeaModel {
    /**
     * <p>The name of the proxy cluster. You can view the name in the Security Center console.</p>
     * <blockquote>
     * <p><strong>ProxyUuid</strong> and <strong>ClusterName</strong> cannot be empty at the same time. If neither is provided, the API returns an HTTP 400 error with the error code -101.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>office-proxy</p>
     */
    @NameInMap("ClusterName")
    public String clusterName;

    /**
     * <p>The page number of the current page returned during paging for a paged query.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The maximum number of entries to return on each page during paging for a paged query.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The UUID of the proxy node.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeHybridProxyList~~">DescribeHybridProxyList</a> operation to obtain this parameter from the ProxyList[].ProxyUuid field in the response.
     * <strong>ProxyUuid</strong> and <strong>ClusterName</strong> cannot be empty at the same time. If neither is provided, the API returns an HTTP 400 error with the error code -101.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>inet-proxy-3bb11fad-37d6-4aee-9c37-b0ad1612XXXX</p>
     */
    @NameInMap("ProxyUuid")
    public String proxyUuid;

    /**
     * <p>The remarks.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("Remark")
    public String remark;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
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
     * <p>The unique key of the Security Center client. You can query the asset to obtain the UUID of the Security Center client installed on the server.</p>
     * 
     * <strong>example:</strong>
     * <p>80d2f7d6-31a9-4d7f-8ff4-7ecc42f89ca****</p>
     */
    @NameInMap("Uuid")
    public String uuid;

    public static DescribeHybridProxyLinkedClientListRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeHybridProxyLinkedClientListRequest self = new DescribeHybridProxyLinkedClientListRequest();
        return TeaModel.build(map, self);
    }

    public DescribeHybridProxyLinkedClientListRequest setClusterName(String clusterName) {
        this.clusterName = clusterName;
        return this;
    }
    public String getClusterName() {
        return this.clusterName;
    }

    public DescribeHybridProxyLinkedClientListRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public DescribeHybridProxyLinkedClientListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeHybridProxyLinkedClientListRequest setProxyUuid(String proxyUuid) {
        this.proxyUuid = proxyUuid;
        return this;
    }
    public String getProxyUuid() {
        return this.proxyUuid;
    }

    public DescribeHybridProxyLinkedClientListRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public DescribeHybridProxyLinkedClientListRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribeHybridProxyLinkedClientListRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}
