// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DeleteProtectionGroupRequest extends TeaModel {
    /**
     * <p>The ID of the protection group.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pg-0006k0i2oc2uokiikou2</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    /**
     * <p>The ID of the site pair.</p>
     * 
     * <strong>example:</strong>
     * <p>s-0000000000001</p>
     */
    @NameInMap("SitePairId")
    public String sitePairId;

    public static DeleteProtectionGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteProtectionGroupRequest self = new DeleteProtectionGroupRequest();
        return TeaModel.build(map, self);
    }

    public DeleteProtectionGroupRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }
    public String getGroupId() {
        return this.groupId;
    }

    public DeleteProtectionGroupRequest setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

}
