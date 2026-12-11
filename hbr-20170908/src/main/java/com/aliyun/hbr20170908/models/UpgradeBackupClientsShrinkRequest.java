// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class UpgradeBackupClientsShrinkRequest extends TeaModel {
    /**
     * <p>The list of backup client IDs. The total number of backup client IDs and ECS instance IDs cannot exceed 100. The actual data type of this parameter is a list of strings. Pass the value as a JSON array, such as [&quot;c-xxx1&quot;,&quot;c-xxx2&quot;]. If you pass the value as an object, a BadRequest error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;c-*********************&quot;]</p>
     */
    @NameInMap("ClientIds")
    @Deprecated
    public String clientIdsShrink;

    /**
     * <p>The name of the RAM role created in the source account for cross-account backup.</p>
     * 
     * <strong>example:</strong>
     * <p>hbrcrossrole</p>
     */
    @NameInMap("CrossAccountRoleName")
    public String crossAccountRoleName;

    /**
     * <p>The cross-account backup type. Valid values: </p>
     * <ul>
     * <li>SELF_ACCOUNT: Backs up data within the current account.</li>
     * <li>CROSS_ACCOUNT: Backs up data across accounts.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CROSS_ACCOUNT</p>
     */
    @NameInMap("CrossAccountType")
    public String crossAccountType;

    /**
     * <p>The ID of the source account used for cross-account backup.</p>
     * 
     * <strong>example:</strong>
     * <p>1283948272xxxxx</p>
     */
    @NameInMap("CrossAccountUserId")
    public Long crossAccountUserId;

    /**
     * <p>The list of ECS instance IDs. The total number of ECS instance IDs and backup client IDs cannot exceed 100. The actual data type of this parameter is a list of strings. Pass the value as a JSON array, such as [&quot;i-xxx1&quot;,&quot;i-xxx2&quot;]. If you pass the value as an object, a BadRequest error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;i-0xi5wj******3j3bh2gj5&quot;]</p>
     */
    @NameInMap("InstanceIds")
    @Deprecated
    public String instanceIdsShrink;

    public static UpgradeBackupClientsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpgradeBackupClientsShrinkRequest self = new UpgradeBackupClientsShrinkRequest();
        return TeaModel.build(map, self);
    }

    @Deprecated
    public UpgradeBackupClientsShrinkRequest setClientIdsShrink(String clientIdsShrink) {
        this.clientIdsShrink = clientIdsShrink;
        return this;
    }
    public String getClientIdsShrink() {
        return this.clientIdsShrink;
    }

    public UpgradeBackupClientsShrinkRequest setCrossAccountRoleName(String crossAccountRoleName) {
        this.crossAccountRoleName = crossAccountRoleName;
        return this;
    }
    public String getCrossAccountRoleName() {
        return this.crossAccountRoleName;
    }

    public UpgradeBackupClientsShrinkRequest setCrossAccountType(String crossAccountType) {
        this.crossAccountType = crossAccountType;
        return this;
    }
    public String getCrossAccountType() {
        return this.crossAccountType;
    }

    public UpgradeBackupClientsShrinkRequest setCrossAccountUserId(Long crossAccountUserId) {
        this.crossAccountUserId = crossAccountUserId;
        return this;
    }
    public Long getCrossAccountUserId() {
        return this.crossAccountUserId;
    }

    @Deprecated
    public UpgradeBackupClientsShrinkRequest setInstanceIdsShrink(String instanceIdsShrink) {
        this.instanceIdsShrink = instanceIdsShrink;
        return this;
    }
    public String getInstanceIdsShrink() {
        return this.instanceIdsShrink;
    }

}
