// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class CreateWorkspaceShrinkRequest extends TeaModel {
    /**
     * <p>客户端生成的幂等标识。同一次操作重试时复用原值。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>login-regression-001</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>客户V交换机 ID 列表。</p>
     */
    @NameInMap("CustomerVSwitchIds")
    public String customerVSwitchIdsShrink;

    /**
     * <p>客户VPC ID。</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-bp1example00000000001</p>
     */
    @NameInMap("CustomerVpcId")
    public String customerVpcId;

    /**
     * <p>客户VPC地域。</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("CustomerVpcRegion")
    public String customerVpcRegion;

    /**
     * <p>对该条目内容或用途的说明。</p>
     * 
     * <strong>example:</strong>
     * <p>验证测试环境中的登录功能</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>名称。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>登录回归</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>探测目标列表。</p>
     */
    @NameInMap("ProbeTargets")
    public String probeTargetsShrink;

    /**
     * <p>安全分组提示 ID 列表。</p>
     */
    @NameInMap("SecurityGroupHintIds")
    public String securityGroupHintIdsShrink;

    /**
     * <p>测试子网模式。</p>
     * 
     * <strong>example:</strong>
     * <p>SELECTED</p>
     */
    @NameInMap("TestSubnetMode")
    public String testSubnetMode;

    public static CreateWorkspaceShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateWorkspaceShrinkRequest self = new CreateWorkspaceShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateWorkspaceShrinkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateWorkspaceShrinkRequest setCustomerVSwitchIdsShrink(String customerVSwitchIdsShrink) {
        this.customerVSwitchIdsShrink = customerVSwitchIdsShrink;
        return this;
    }
    public String getCustomerVSwitchIdsShrink() {
        return this.customerVSwitchIdsShrink;
    }

    public CreateWorkspaceShrinkRequest setCustomerVpcId(String customerVpcId) {
        this.customerVpcId = customerVpcId;
        return this;
    }
    public String getCustomerVpcId() {
        return this.customerVpcId;
    }

    public CreateWorkspaceShrinkRequest setCustomerVpcRegion(String customerVpcRegion) {
        this.customerVpcRegion = customerVpcRegion;
        return this;
    }
    public String getCustomerVpcRegion() {
        return this.customerVpcRegion;
    }

    public CreateWorkspaceShrinkRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateWorkspaceShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateWorkspaceShrinkRequest setProbeTargetsShrink(String probeTargetsShrink) {
        this.probeTargetsShrink = probeTargetsShrink;
        return this;
    }
    public String getProbeTargetsShrink() {
        return this.probeTargetsShrink;
    }

    public CreateWorkspaceShrinkRequest setSecurityGroupHintIdsShrink(String securityGroupHintIdsShrink) {
        this.securityGroupHintIdsShrink = securityGroupHintIdsShrink;
        return this;
    }
    public String getSecurityGroupHintIdsShrink() {
        return this.securityGroupHintIdsShrink;
    }

    public CreateWorkspaceShrinkRequest setTestSubnetMode(String testSubnetMode) {
        this.testSubnetMode = testSubnetMode;
        return this;
    }
    public String getTestSubnetMode() {
        return this.testSubnetMode;
    }

}
