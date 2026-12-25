// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class InstallAegisForLingjunShrinkRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The list of UUIDs that uniquely identify the Lingjun bare metal instances.</p>
     */
    @NameInMap("Uuids")
    public String uuidsShrink;

    public static InstallAegisForLingjunShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        InstallAegisForLingjunShrinkRequest self = new InstallAegisForLingjunShrinkRequest();
        return TeaModel.build(map, self);
    }

    public InstallAegisForLingjunShrinkRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public InstallAegisForLingjunShrinkRequest setUuidsShrink(String uuidsShrink) {
        this.uuidsShrink = uuidsShrink;
        return this;
    }
    public String getUuidsShrink() {
        return this.uuidsShrink;
    }

}
