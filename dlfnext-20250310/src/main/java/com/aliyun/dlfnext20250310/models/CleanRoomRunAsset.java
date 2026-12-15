// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomRunAsset extends TeaModel {
    /**
     * <p>The asset version frozen at runtime.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("assetVersion")
    public Integer assetVersion;

    /**
     * <p>The asset referenced at runtime, in the format of <participant alias>.<asset alias>.</p>
     * 
     * <strong>example:</strong>
     * <p>owner.trips</p>
     */
    @NameInMap("ref")
    public String ref;

    /**
     * <p>The Paimon snapshot ID frozen at runtime.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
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
