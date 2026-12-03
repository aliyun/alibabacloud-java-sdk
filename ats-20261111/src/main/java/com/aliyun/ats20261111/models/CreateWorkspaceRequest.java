// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class CreateWorkspaceRequest extends TeaModel {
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
    public java.util.List<String> customerVSwitchIds;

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
    public java.util.List<CreateWorkspaceRequestProbeTargets> probeTargets;

    /**
     * <p>安全分组提示 ID 列表。</p>
     */
    @NameInMap("SecurityGroupHintIds")
    public java.util.List<String> securityGroupHintIds;

    /**
     * <p>测试子网模式。</p>
     * 
     * <strong>example:</strong>
     * <p>SELECTED</p>
     */
    @NameInMap("TestSubnetMode")
    public String testSubnetMode;

    public static CreateWorkspaceRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateWorkspaceRequest self = new CreateWorkspaceRequest();
        return TeaModel.build(map, self);
    }

    public CreateWorkspaceRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateWorkspaceRequest setCustomerVSwitchIds(java.util.List<String> customerVSwitchIds) {
        this.customerVSwitchIds = customerVSwitchIds;
        return this;
    }
    public java.util.List<String> getCustomerVSwitchIds() {
        return this.customerVSwitchIds;
    }

    public CreateWorkspaceRequest setCustomerVpcId(String customerVpcId) {
        this.customerVpcId = customerVpcId;
        return this;
    }
    public String getCustomerVpcId() {
        return this.customerVpcId;
    }

    public CreateWorkspaceRequest setCustomerVpcRegion(String customerVpcRegion) {
        this.customerVpcRegion = customerVpcRegion;
        return this;
    }
    public String getCustomerVpcRegion() {
        return this.customerVpcRegion;
    }

    public CreateWorkspaceRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateWorkspaceRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateWorkspaceRequest setProbeTargets(java.util.List<CreateWorkspaceRequestProbeTargets> probeTargets) {
        this.probeTargets = probeTargets;
        return this;
    }
    public java.util.List<CreateWorkspaceRequestProbeTargets> getProbeTargets() {
        return this.probeTargets;
    }

    public CreateWorkspaceRequest setSecurityGroupHintIds(java.util.List<String> securityGroupHintIds) {
        this.securityGroupHintIds = securityGroupHintIds;
        return this;
    }
    public java.util.List<String> getSecurityGroupHintIds() {
        return this.securityGroupHintIds;
    }

    public CreateWorkspaceRequest setTestSubnetMode(String testSubnetMode) {
        this.testSubnetMode = testSubnetMode;
        return this;
    }
    public String getTestSubnetMode() {
        return this.testSubnetMode;
    }

    public static class CreateWorkspaceRequestProbeTargets extends TeaModel {
        /**
         * <p>地址。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>app.example.com</p>
         */
        @NameInMap("Address")
        public String address;

        /**
         * <p>TCP 探测的目标端口。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>443</p>
         */
        @NameInMap("Port")
        public Long port;

        public static CreateWorkspaceRequestProbeTargets build(java.util.Map<String, ?> map) throws Exception {
            CreateWorkspaceRequestProbeTargets self = new CreateWorkspaceRequestProbeTargets();
            return TeaModel.build(map, self);
        }

        public CreateWorkspaceRequestProbeTargets setAddress(String address) {
            this.address = address;
            return this;
        }
        public String getAddress() {
            return this.address;
        }

        public CreateWorkspaceRequestProbeTargets setPort(Long port) {
            this.port = port;
            return this;
        }
        public Long getPort() {
            return this.port;
        }

    }

}
