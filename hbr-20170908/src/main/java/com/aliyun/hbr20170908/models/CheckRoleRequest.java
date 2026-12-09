// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class CheckRoleRequest extends TeaModel {
    /**
     * <p>The role type. Valid values:</p>
     * <ul>
     * <li>EcsRole: ECS resource access permissions.</li>
     * <li>CsgRole: Cloud Storage Gateway backup permissions.</li>
     * <li>NasRole: NAS backup permissions.</li>
     * <li>OssRole: OSS backup permissions.</li>
     * <li>UdmRole: ECS instance backup permissions.</li>
     * <li>VMwareLocalRole: on-premises VMware virtual machine backup permissions.</li>
     * <li>VMwareCloudRole: cloud VMware virtual machine backup permissions.</li>
     * <li>EcsBackupRole: ECS backup permissions.</li>
     * <li>OtsRole: OTS backup permissions.</li>
     * <li>CrossAccountRole: cross-account backup permissions.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>OssRole</p>
     */
    @NameInMap("CheckRoleType")
    public String checkRoleType;

    /**
     * <p>The name of the role created in the RAM of the source account for cross-account backups managed by the current account.</p>
     * 
     * <strong>example:</strong>
     * <p>BackupRole</p>
     */
    @NameInMap("CrossAccountRoleName")
    public String crossAccountRoleName;

    /**
     * <p>The ID of the source account for cross-account backups managed by the current account.</p>
     * 
     * <strong>example:</strong>
     * <p>158975xxxxx4625</p>
     */
    @NameInMap("CrossAccountUserId")
    public Long crossAccountUserId;

    public static CheckRoleRequest build(java.util.Map<String, ?> map) throws Exception {
        CheckRoleRequest self = new CheckRoleRequest();
        return TeaModel.build(map, self);
    }

    public CheckRoleRequest setCheckRoleType(String checkRoleType) {
        this.checkRoleType = checkRoleType;
        return this;
    }
    public String getCheckRoleType() {
        return this.checkRoleType;
    }

    public CheckRoleRequest setCrossAccountRoleName(String crossAccountRoleName) {
        this.crossAccountRoleName = crossAccountRoleName;
        return this;
    }
    public String getCrossAccountRoleName() {
        return this.crossAccountRoleName;
    }

    public CheckRoleRequest setCrossAccountUserId(Long crossAccountUserId) {
        this.crossAccountUserId = crossAccountUserId;
        return this;
    }
    public Long getCrossAccountUserId() {
        return this.crossAccountUserId;
    }

}
