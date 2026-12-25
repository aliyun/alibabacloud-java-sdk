// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyClusterCnnfStatusUserConfirmRequest extends TeaModel {
    /**
     * <p>The list of cluster IDs.</p>
     */
    @NameInMap("ClusterIds")
    public java.util.List<String> clusterIds;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>Specifies whether to fix the cluster interception status. Valid values:</p>
     * <ul>
     * <li><p>true: Fix the cluster interception status.</p>
     * </li>
     * <li><p>false: Do not fix the cluster interception status.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("UserConfirm")
    public Boolean userConfirm;

    public static ModifyClusterCnnfStatusUserConfirmRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyClusterCnnfStatusUserConfirmRequest self = new ModifyClusterCnnfStatusUserConfirmRequest();
        return TeaModel.build(map, self);
    }

    public ModifyClusterCnnfStatusUserConfirmRequest setClusterIds(java.util.List<String> clusterIds) {
        this.clusterIds = clusterIds;
        return this;
    }
    public java.util.List<String> getClusterIds() {
        return this.clusterIds;
    }

    public ModifyClusterCnnfStatusUserConfirmRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ModifyClusterCnnfStatusUserConfirmRequest setUserConfirm(Boolean userConfirm) {
        this.userConfirm = userConfirm;
        return this;
    }
    public Boolean getUserConfirm() {
        return this.userConfirm;
    }

}
