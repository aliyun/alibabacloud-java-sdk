// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateHybridProxyClusterRequest extends TeaModel {
    /**
     * <p>The name of the cluster. This parameter is required. The cluster name must be unique within the same account. If a duplicate name is used, DataExists is returned.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>hybrid-proxy-cluster-01</p>
     */
    @NameInMap("ClusterName")
    public String clusterName;

    /**
     * <p>The access address of the cluster.</p>
     * <blockquote>
     * <p>The access IP address or domain name.</p>
     * </blockquote>
     * <p>This parameter is required. If it is not provided, ILLEGAL_PARAM is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>117.71.xx.xx</p>
     */
    @NameInMap("Ip")
    public String ip;

    /**
     * <p>The description of the cluster.</p>
     * 
     * <strong>example:</strong>
     * <p>testRemark</p>
     */
    @NameInMap("Remark")
    public String remark;

    /**
     * <p>The ID of the resource folder member accounts (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static CreateHybridProxyClusterRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateHybridProxyClusterRequest self = new CreateHybridProxyClusterRequest();
        return TeaModel.build(map, self);
    }

    public CreateHybridProxyClusterRequest setClusterName(String clusterName) {
        this.clusterName = clusterName;
        return this;
    }
    public String getClusterName() {
        return this.clusterName;
    }

    public CreateHybridProxyClusterRequest setIp(String ip) {
        this.ip = ip;
        return this;
    }
    public String getIp() {
        return this.ip;
    }

    public CreateHybridProxyClusterRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public CreateHybridProxyClusterRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
