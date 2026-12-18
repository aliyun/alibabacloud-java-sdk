// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dds20151201.models;

import com.aliyun.tea.*;

public class ModifySecurityGroupConfigurationRequest extends TeaModel {
    /**
     * <p>The ID of the instance. You can modify the security group configuration only when the instance is in the <code>Running</code> state. Before invoking this operation, you can invoke <strong>DescribeDBInstanceAttribute</strong> to query the instance status <strong>DBInstanceStatus</strong>.</p>
     * <p>If the query result is <code>Running</code> but the modification still returns <code>OperationDenied.DBInstanceStatus</code>, check whether the instance is being migrated, restarted, or undergoing a configuration change. Wait for Related operations to complete, query the instance status again, and then retry.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dds-bpxxxxxxxx</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The ID of the ECS security group.</p>
     * <blockquote>
     * <ul>
     * <li>You can associate up to 10 ECS security groups with a single instance.</li>
     * <li>You can call the ECS <a href="https://help.aliyun.com/document_detail/25556.html">DescribeSecurityGroup</a> operation to query the security group IDs in the target region.</li>
     * </ul>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>sg-bpxxxxxxxx</p>
     */
    @NameInMap("SecurityGroupId")
    public String securityGroupId;

    public static ModifySecurityGroupConfigurationRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifySecurityGroupConfigurationRequest self = new ModifySecurityGroupConfigurationRequest();
        return TeaModel.build(map, self);
    }

    public ModifySecurityGroupConfigurationRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public ModifySecurityGroupConfigurationRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public ModifySecurityGroupConfigurationRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public ModifySecurityGroupConfigurationRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public ModifySecurityGroupConfigurationRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public ModifySecurityGroupConfigurationRequest setSecurityGroupId(String securityGroupId) {
        this.securityGroupId = securityGroupId;
        return this;
    }
    public String getSecurityGroupId() {
        return this.securityGroupId;
    }

}
