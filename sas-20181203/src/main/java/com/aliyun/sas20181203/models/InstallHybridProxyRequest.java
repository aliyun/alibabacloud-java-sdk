// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class InstallHybridProxyRequest extends TeaModel {
    /**
     * <p>The name of the cluster.</p>
     * <p>This parameter is required. If it is not provided, the service returns HTTP 400 with the error message Illegal parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>proxy-test</p>
     */
    @NameInMap("ClusterName")
    public String clusterName;

    /**
     * <p>The client installation code.</p>
     * <p>This parameter is required. If it is not provided, the service returns HTTP 400 with the error message Illegal parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>Z9c8SA</p>
     */
    @NameInMap("InstallCode")
    public String installCode;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The list of UUIDs for the proxy machines.</p>
     * <p>This parameter is required. If it is not provided, the service returns HTTP 400 with the error message Illegal parameter.</p>
     */
    @NameInMap("YundunUuids")
    public java.util.List<String> yundunUuids;

    public static InstallHybridProxyRequest build(java.util.Map<String, ?> map) throws Exception {
        InstallHybridProxyRequest self = new InstallHybridProxyRequest();
        return TeaModel.build(map, self);
    }

    public InstallHybridProxyRequest setClusterName(String clusterName) {
        this.clusterName = clusterName;
        return this;
    }
    public String getClusterName() {
        return this.clusterName;
    }

    public InstallHybridProxyRequest setInstallCode(String installCode) {
        this.installCode = installCode;
        return this;
    }
    public String getInstallCode() {
        return this.installCode;
    }

    public InstallHybridProxyRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public InstallHybridProxyRequest setYundunUuids(java.util.List<String> yundunUuids) {
        this.yundunUuids = yundunUuids;
        return this;
    }
    public java.util.List<String> getYundunUuids() {
        return this.yundunUuids;
    }

}
