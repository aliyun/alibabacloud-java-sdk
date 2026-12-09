// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class AddCrossAccountRequest extends TeaModel {
    /**
     * <p>The alias, which can be up to 32 characters in length. This parameter is not required when cross-account backup is configured based on a resource directory.</p>
     * 
     * <strong>example:</strong>
     * <p>Source account 1</p>
     */
    @NameInMap("Alias")
    public String alias;

    /**
     * <p>The name of the RAM role of the account to be backed up when cross-account backup is configured based on RAM role assumption.</p>
     * 
     * <strong>example:</strong>
     * <p>hbrcrossrole</p>
     */
    @NameInMap("CrossAccountRoleName")
    public String crossAccountRoleName;

    /**
     * <p>The cross-account backup type. Valid values:</p>
     * <ul>
     * <li><strong>CROSS_ACCOUNT</strong>: Cross-account backup based on RAM role assumption.</li>
     * <li><strong>CROSS_ACCOUNT_BY_RD</strong>: Cross-account backup based on a resource directory.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CROSS_ACCOUNT</p>
     */
    @NameInMap("CrossAccountType")
    public String crossAccountType;

    /**
     * <p>The UID of the account to be backed up.</p>
     * 
     * <strong>example:</strong>
     * <p>1589753xxxxxx625</p>
     */
    @NameInMap("CrossAccountUserId")
    public Long crossAccountUserId;

    public static AddCrossAccountRequest build(java.util.Map<String, ?> map) throws Exception {
        AddCrossAccountRequest self = new AddCrossAccountRequest();
        return TeaModel.build(map, self);
    }

    public AddCrossAccountRequest setAlias(String alias) {
        this.alias = alias;
        return this;
    }
    public String getAlias() {
        return this.alias;
    }

    public AddCrossAccountRequest setCrossAccountRoleName(String crossAccountRoleName) {
        this.crossAccountRoleName = crossAccountRoleName;
        return this;
    }
    public String getCrossAccountRoleName() {
        return this.crossAccountRoleName;
    }

    public AddCrossAccountRequest setCrossAccountType(String crossAccountType) {
        this.crossAccountType = crossAccountType;
        return this;
    }
    public String getCrossAccountType() {
        return this.crossAccountType;
    }

    public AddCrossAccountRequest setCrossAccountUserId(Long crossAccountUserId) {
        this.crossAccountUserId = crossAccountUserId;
        return this;
    }
    public Long getCrossAccountUserId() {
        return this.crossAccountUserId;
    }

}
