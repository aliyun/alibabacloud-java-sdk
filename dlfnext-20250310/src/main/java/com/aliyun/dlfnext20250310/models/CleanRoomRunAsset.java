// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomRunAsset extends TeaModel {
    /**
     * <p>运行启动时冻结的资产可见范围版本号。</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("assetVersion")
    public Integer assetVersion;

    /**
     * <p>资产引用名称，格式为 &lt;参与方别名&gt;.&lt;资产别名&gt;。</p>
     * 
     * <strong>example:</strong>
     * <p>partner_a.users</p>
     */
    @NameInMap("ref")
    public String ref;

    /**
     * <p>运行启动时冻结的源托管 Paimon 表快照 ID，确保整次运行读取一致的数据视图。</p>
     * 
     * <strong>example:</strong>
     * <p>42</p>
     */
    @NameInMap("snapshotId")
    public Long snapshotId;

    public static CleanRoomRunAsset build(java.util.Map<String, ?> map) throws Exception {
        CleanRoomRunAsset self = new CleanRoomRunAsset();
        return TeaModel.build(map, self);
    }

    public CleanRoomRunAsset setAssetVersion(Integer assetVersion) {
        this.assetVersion = assetVersion;
        return this;
    }
    public Integer getAssetVersion() {
        return this.assetVersion;
    }

    public CleanRoomRunAsset setRef(String ref) {
        this.ref = ref;
        return this;
    }
    public String getRef() {
        return this.ref;
    }

    public CleanRoomRunAsset setSnapshotId(Long snapshotId) {
        this.snapshotId = snapshotId;
        return this;
    }
    public Long getSnapshotId() {
        return this.snapshotId;
    }

}
