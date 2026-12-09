// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class CrossAccountUser extends TeaModel {
    /**
     * <p>The name of the RAM role created in the resource account to be backed up.</p>
     * 
     * <strong>example:</strong>
     * <p>hbrcrossrole</p>
     */
    @NameInMap("CrossAccountRoleName")
    public String crossAccountRoleName;

    /**
     * <p>The account association type used to distinguish between the current account and the cross-account.</p>
     * 
     * <strong>example:</strong>
     * <p>CROSS_ACCOUNT_BY_RD</p>
     */
    @NameInMap("CrossAccountType")
    public String crossAccountType;

    /**
     * <p>The Alibaba Cloud account ID of the resource account to be backed up.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("CrossAccountUserId")
    public Long crossAccountUserId;

    public static CrossAccountUser build(java.util.Map<String, ?> map) throws Exception {
        CrossAccountUser self = new CrossAccountUser();
        return TeaModel.build(map, self);
    }

    public CrossAccountUser setCrossAccountRoleName(String crossAccountRoleName) {
        this.crossAccountRoleName = crossAccountRoleName;
        return this;
    }
    public String getCrossAccountRoleName() {
        return this.crossAccountRoleName;
    }

    public CrossAccountUser setCrossAccountType(String crossAccountType) {
        this.crossAccountType = crossAccountType;
        return this;
    }
    public String getCrossAccountType() {
        return this.crossAccountType;
    }

    public CrossAccountUser setCrossAccountUserId(Long crossAccountUserId) {
        this.crossAccountUserId = crossAccountUserId;
        return this;
    }
    public Long getCrossAccountUserId() {
        return this.crossAccountUserId;
    }

}
