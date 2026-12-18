// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eflo_controller20221215.models;

import com.aliyun.tea.*;

public class CreateClusterRequest extends TeaModel {
    /**
     * <p>The description of the cluster.</p>
     * 
     * <strong>example:</strong>
     * <p>Standard cluster test</p>
     */
    @NameInMap("ClusterDescription")
    public String clusterDescription;

    /**
     * <p>The name of the cluster.</p>
     * 
     * <strong>example:</strong>
     * <p>Standard_Cluster</p>
     */
    @NameInMap("ClusterName")
    public String clusterName;

    /**
     * <p>The type of the cluster.</p>
     * 
     * <strong>example:</strong>
     * <p>Lite</p>
     */
    @NameInMap("ClusterType")
    public String clusterType;

    /**
     * <p>The components, which are software instances.</p>
     */
    @NameInMap("Components")
    public java.util.List<CreateClusterRequestComponents> components;

    /**
     * <p>The cluster number.</p>
     * 
     * <strong>example:</strong>
     * <p>A1</p>
     */
    @NameInMap("HpnZone")
    public String hpnZone;

    /**
     * <p>Specifies whether to skip failed node tasks. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>False</p>
     */
    @NameInMap("IgnoreFailedNodeTasks")
    public Boolean ignoreFailedNodeTasks;

    /**
     * <p>The network information.</p>
     */
    @NameInMap("Networks")
    public CreateClusterRequestNetworks networks;

    /**
     * <p>The node vSwitches.</p>
     */
    @NameInMap("NimizVSwitches")
    public java.util.List<String> nimizVSwitches;

    /**
     * <p>The list of node groups. This parameter is actually required. If it is not provided, the API returns InvalidParameter (NodeGroups field required).</p>
     */
    @NameInMap("NodeGroups")
    public java.util.List<CreateClusterRequestNodeGroups> nodeGroups;

    /**
     * <p>Specifies whether the network interface supports jumbo frames.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("OpenEniJumboFrame")
    public Boolean openEniJumboFrame;

    /**
     * <p>The resource group ID.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-aek2xdkc6icwfha</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The resource tags.</p>
     */
    @NameInMap("Tag")
    public java.util.List<CreateClusterRequestTag> tag;

    public static CreateClusterRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateClusterRequest self = new CreateClusterRequest();
        return TeaModel.build(map, self);
    }

    public CreateClusterRequest setClusterDescription(String clusterDescription) {
        this.clusterDescription = clusterDescription;
        return this;
    }
    public String getClusterDescription() {
        return this.clusterDescription;
    }

    public CreateClusterRequest setClusterName(String clusterName) {
        this.clusterName = clusterName;
        return this;
    }
    public String getClusterName() {
        return this.clusterName;
    }

    public CreateClusterRequest setClusterType(String clusterType) {
        this.clusterType = clusterType;
        return this;
    }
    public String getClusterType() {
        return this.clusterType;
    }

    public CreateClusterRequest setComponents(java.util.List<CreateClusterRequestComponents> components) {
        this.components = components;
        return this;
    }
    public java.util.List<CreateClusterRequestComponents> getComponents() {
        return this.components;
    }

    public CreateClusterRequest setHpnZone(String hpnZone) {
        this.hpnZone = hpnZone;
        return this;
    }
    public String getHpnZone() {
        return this.hpnZone;
    }

    public CreateClusterRequest setIgnoreFailedNodeTasks(Boolean ignoreFailedNodeTasks) {
        this.ignoreFailedNodeTasks = ignoreFailedNodeTasks;
        return this;
    }
    public Boolean getIgnoreFailedNodeTasks() {
        return this.ignoreFailedNodeTasks;
    }

    public CreateClusterRequest setNetworks(CreateClusterRequestNetworks networks) {
        this.networks = networks;
        return this;
    }
    public CreateClusterRequestNetworks getNetworks() {
        return this.networks;
    }

    public CreateClusterRequest setNimizVSwitches(java.util.List<String> nimizVSwitches) {
        this.nimizVSwitches = nimizVSwitches;
        return this;
    }
    public java.util.List<String> getNimizVSwitches() {
        return this.nimizVSwitches;
    }

    public CreateClusterRequest setNodeGroups(java.util.List<CreateClusterRequestNodeGroups> nodeGroups) {
        this.nodeGroups = nodeGroups;
        return this;
    }
    public java.util.List<CreateClusterRequestNodeGroups> getNodeGroups() {
        return this.nodeGroups;
    }

    public CreateClusterRequest setOpenEniJumboFrame(Boolean openEniJumboFrame) {
        this.openEniJumboFrame = openEniJumboFrame;
        return this;
    }
    public Boolean getOpenEniJumboFrame() {
        return this.openEniJumboFrame;
    }

    public CreateClusterRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public CreateClusterRequest setTag(java.util.List<CreateClusterRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<CreateClusterRequestTag> getTag() {
        return this.tag;
    }

    public static class CreateClusterRequestComponentsComponentConfig extends TeaModel {
        /**
         * <p>The basic parameters of the component.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *       &quot;EndpointPublicAccess&quot;: false,
         *       &quot;ContainerCidr&quot;: &quot;10.4.0.0/24&quot;,
         *       &quot;KeyPair&quot;: &quot;test&quot;,
         *       &quot;NodeCidrMask&quot;: &quot;25&quot;,
         *       &quot;ResourceGroupId&quot;: &quot;rg-axsadm3sdzsdvdsndstdisd&quot;,
         *       &quot;WorkerSystemDiskCategory&quot;: &quot;da&quot;,
         *       &quot;WorkerSystemDiskSize&quot;: 40,
         *       &quot;DeletionProtection&quot;: false,
         *       &quot;KubeProxy&quot;: &quot;iptables&quot;,
         *       &quot;Name&quot;: &quot;da&quot;,
         *       &quot;LoadBalancerSpec&quot;: &quot;slb.s1.small&quot;,
         *       &quot;Runtime&quot;: {
         *             &quot;Version&quot;: &quot;19.03.15&quot;,
         *             &quot;Name&quot;: &quot;docker&quot;
         *       },
         *       &quot;IsEnterpriseSecurityGroup&quot;: true,
         *       &quot;Vpcid&quot;: &quot;192.168.23.0/24&quot;,
         *       &quot;NumOfNodes&quot;: 1,
         *       &quot;VswitchIds&quot;: [
         *             &quot;dad&quot;
         *       ],
         *       &quot;ServiceCidr&quot;: &quot;10.0.0.0/16&quot;,
         *       &quot;SnatEntry&quot;: false,
         *       &quot;kubernetesVersion&quot;: &quot;1.20.11-aliyunedge.1&quot;,
         *       &quot;WorkerInstanceTypes&quot;: [
         *             &quot;da&quot;
         *       ]
         * }</p>
         */
        @NameInMap("BasicArgs")
        public Object basicArgs;

        /**
         * <p>The node pool configuration, which is used to establish the mapping between node groups and node pools. This parameter is required when ComponentType is set to ACKEdge. Leave this parameter empty for other component types.</p>
         */
        @NameInMap("NodeUnits")
        public java.util.List<?> nodeUnits;

        public static CreateClusterRequestComponentsComponentConfig build(java.util.Map<String, ?> map) throws Exception {
            CreateClusterRequestComponentsComponentConfig self = new CreateClusterRequestComponentsComponentConfig();
            return TeaModel.build(map, self);
        }

        public CreateClusterRequestComponentsComponentConfig setBasicArgs(Object basicArgs) {
            this.basicArgs = basicArgs;
            return this;
        }
        public Object getBasicArgs() {
            return this.basicArgs;
        }

        public CreateClusterRequestComponentsComponentConfig setNodeUnits(java.util.List<?> nodeUnits) {
            this.nodeUnits = nodeUnits;
            return this;
        }
        public java.util.List<?> getNodeUnits() {
            return this.nodeUnits;
        }

    }

    public static class CreateClusterRequestComponents extends TeaModel {
        /**
         * <p>The component configuration.</p>
         */
        @NameInMap("ComponentConfig")
        public CreateClusterRequestComponentsComponentConfig componentConfig;

        /**
         * <p>The component type.</p>
         * 
         * <strong>example:</strong>
         * <p>ACKEdge</p>
         */
        @NameInMap("ComponentType")
        public String componentType;

        public static CreateClusterRequestComponents build(java.util.Map<String, ?> map) throws Exception {
            CreateClusterRequestComponents self = new CreateClusterRequestComponents();
            return TeaModel.build(map, self);
        }

        public CreateClusterRequestComponents setComponentConfig(CreateClusterRequestComponentsComponentConfig componentConfig) {
            this.componentConfig = componentConfig;
            return this;
        }
        public CreateClusterRequestComponentsComponentConfig getComponentConfig() {
            return this.componentConfig;
        }

        public CreateClusterRequestComponents setComponentType(String componentType) {
            this.componentType = componentType;
            return this;
        }
        public String getComponentType() {
            return this.componentType;
        }

    }

    public static class CreateClusterRequestNetworksIpAllocationPolicyBondPolicyBonds extends TeaModel {
        /**
         * <p>The bond name.</p>
         * 
         * <strong>example:</strong>
         * <p>bond0</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The cluster subnet from which IP addresses are allocated.</p>
         * 
         * <strong>example:</strong>
         * <p>172.16.0.0/24</p>
         */
        @NameInMap("Subnet")
        public String subnet;

        public static CreateClusterRequestNetworksIpAllocationPolicyBondPolicyBonds build(java.util.Map<String, ?> map) throws Exception {
            CreateClusterRequestNetworksIpAllocationPolicyBondPolicyBonds self = new CreateClusterRequestNetworksIpAllocationPolicyBondPolicyBonds();
            return TeaModel.build(map, self);
        }

        public CreateClusterRequestNetworksIpAllocationPolicyBondPolicyBonds setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateClusterRequestNetworksIpAllocationPolicyBondPolicyBonds setSubnet(String subnet) {
            this.subnet = subnet;
            return this;
        }
        public String getSubnet() {
            return this.subnet;
        }

    }

    public static class CreateClusterRequestNetworksIpAllocationPolicyBondPolicy extends TeaModel {
        /**
         * <p>The default cluster subnet for the bond.</p>
         * 
         * <strong>example:</strong>
         * <p>172.168.0.0/24</p>
         */
        @NameInMap("BondDefaultSubnet")
        public String bondDefaultSubnet;

        /**
         * <p>The bond information.</p>
         */
        @NameInMap("Bonds")
        public java.util.List<CreateClusterRequestNetworksIpAllocationPolicyBondPolicyBonds> bonds;

        public static CreateClusterRequestNetworksIpAllocationPolicyBondPolicy build(java.util.Map<String, ?> map) throws Exception {
            CreateClusterRequestNetworksIpAllocationPolicyBondPolicy self = new CreateClusterRequestNetworksIpAllocationPolicyBondPolicy();
            return TeaModel.build(map, self);
        }

        public CreateClusterRequestNetworksIpAllocationPolicyBondPolicy setBondDefaultSubnet(String bondDefaultSubnet) {
            this.bondDefaultSubnet = bondDefaultSubnet;
            return this;
        }
        public String getBondDefaultSubnet() {
            return this.bondDefaultSubnet;
        }

        public CreateClusterRequestNetworksIpAllocationPolicyBondPolicy setBonds(java.util.List<CreateClusterRequestNetworksIpAllocationPolicyBondPolicyBonds> bonds) {
            this.bonds = bonds;
            return this;
        }
        public java.util.List<CreateClusterRequestNetworksIpAllocationPolicyBondPolicyBonds> getBonds() {
            return this.bonds;
        }

    }

    public static class CreateClusterRequestNetworksIpAllocationPolicyMachineTypePolicyBonds extends TeaModel {
        /**
         * <p>The bond name.</p>
         * 
         * <strong>example:</strong>
         * <p>bond0</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The cluster subnet from which IP addresses are allocated.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.1.0/24</p>
         */
        @NameInMap("Subnet")
        public String subnet;

        public static CreateClusterRequestNetworksIpAllocationPolicyMachineTypePolicyBonds build(java.util.Map<String, ?> map) throws Exception {
            CreateClusterRequestNetworksIpAllocationPolicyMachineTypePolicyBonds self = new CreateClusterRequestNetworksIpAllocationPolicyMachineTypePolicyBonds();
            return TeaModel.build(map, self);
        }

        public CreateClusterRequestNetworksIpAllocationPolicyMachineTypePolicyBonds setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateClusterRequestNetworksIpAllocationPolicyMachineTypePolicyBonds setSubnet(String subnet) {
            this.subnet = subnet;
            return this;
        }
        public String getSubnet() {
            return this.subnet;
        }

    }

    public static class CreateClusterRequestNetworksIpAllocationPolicyMachineTypePolicy extends TeaModel {
        /**
         * <p>The bond information.</p>
         */
        @NameInMap("Bonds")
        public java.util.List<CreateClusterRequestNetworksIpAllocationPolicyMachineTypePolicyBonds> bonds;

        /**
         * <p>The machine type.</p>
         * 
         * <strong>example:</strong>
         * <p>efg1.nvga8n</p>
         */
        @NameInMap("MachineType")
        public String machineType;

        public static CreateClusterRequestNetworksIpAllocationPolicyMachineTypePolicy build(java.util.Map<String, ?> map) throws Exception {
            CreateClusterRequestNetworksIpAllocationPolicyMachineTypePolicy self = new CreateClusterRequestNetworksIpAllocationPolicyMachineTypePolicy();
            return TeaModel.build(map, self);
        }

        public CreateClusterRequestNetworksIpAllocationPolicyMachineTypePolicy setBonds(java.util.List<CreateClusterRequestNetworksIpAllocationPolicyMachineTypePolicyBonds> bonds) {
            this.bonds = bonds;
            return this;
        }
        public java.util.List<CreateClusterRequestNetworksIpAllocationPolicyMachineTypePolicyBonds> getBonds() {
            return this.bonds;
        }

        public CreateClusterRequestNetworksIpAllocationPolicyMachineTypePolicy setMachineType(String machineType) {
            this.machineType = machineType;
            return this;
        }
        public String getMachineType() {
            return this.machineType;
        }

    }

    public static class CreateClusterRequestNetworksIpAllocationPolicyNodePolicyBonds extends TeaModel {
        /**
         * <p>The bond name.</p>
         * 
         * <strong>example:</strong>
         * <p>bond0</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The cluster subnet from which IP addresses are allocated.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.0.0/24</p>
         */
        @NameInMap("Subnet")
        public String subnet;

        public static CreateClusterRequestNetworksIpAllocationPolicyNodePolicyBonds build(java.util.Map<String, ?> map) throws Exception {
            CreateClusterRequestNetworksIpAllocationPolicyNodePolicyBonds self = new CreateClusterRequestNetworksIpAllocationPolicyNodePolicyBonds();
            return TeaModel.build(map, self);
        }

        public CreateClusterRequestNetworksIpAllocationPolicyNodePolicyBonds setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateClusterRequestNetworksIpAllocationPolicyNodePolicyBonds setSubnet(String subnet) {
            this.subnet = subnet;
            return this;
        }
        public String getSubnet() {
            return this.subnet;
        }

    }

    public static class CreateClusterRequestNetworksIpAllocationPolicyNodePolicy extends TeaModel {
        /**
         * <p>The bond information.</p>
         */
        @NameInMap("Bonds")
        public java.util.List<CreateClusterRequestNetworksIpAllocationPolicyNodePolicyBonds> bonds;

        /**
         * <p>The node ID.</p>
         * 
         * <strong>example:</strong>
         * <p>e01-cn-2r42vq62001</p>
         */
        @NameInMap("NodeId")
        public String nodeId;

        public static CreateClusterRequestNetworksIpAllocationPolicyNodePolicy build(java.util.Map<String, ?> map) throws Exception {
            CreateClusterRequestNetworksIpAllocationPolicyNodePolicy self = new CreateClusterRequestNetworksIpAllocationPolicyNodePolicy();
            return TeaModel.build(map, self);
        }

        public CreateClusterRequestNetworksIpAllocationPolicyNodePolicy setBonds(java.util.List<CreateClusterRequestNetworksIpAllocationPolicyNodePolicyBonds> bonds) {
            this.bonds = bonds;
            return this;
        }
        public java.util.List<CreateClusterRequestNetworksIpAllocationPolicyNodePolicyBonds> getBonds() {
            return this.bonds;
        }

        public CreateClusterRequestNetworksIpAllocationPolicyNodePolicy setNodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }
        public String getNodeId() {
            return this.nodeId;
        }

    }

    public static class CreateClusterRequestNetworksIpAllocationPolicy extends TeaModel {
        /**
         * <p>The bond policy.</p>
         */
        @NameInMap("BondPolicy")
        public CreateClusterRequestNetworksIpAllocationPolicyBondPolicy bondPolicy;

        /**
         * <p>The machine type allocation policy.</p>
         */
        @NameInMap("MachineTypePolicy")
        public java.util.List<CreateClusterRequestNetworksIpAllocationPolicyMachineTypePolicy> machineTypePolicy;

        /**
         * <p>The node allocation policy.</p>
         */
        @NameInMap("NodePolicy")
        public java.util.List<CreateClusterRequestNetworksIpAllocationPolicyNodePolicy> nodePolicy;

        public static CreateClusterRequestNetworksIpAllocationPolicy build(java.util.Map<String, ?> map) throws Exception {
            CreateClusterRequestNetworksIpAllocationPolicy self = new CreateClusterRequestNetworksIpAllocationPolicy();
            return TeaModel.build(map, self);
        }

        public CreateClusterRequestNetworksIpAllocationPolicy setBondPolicy(CreateClusterRequestNetworksIpAllocationPolicyBondPolicy bondPolicy) {
            this.bondPolicy = bondPolicy;
            return this;
        }
        public CreateClusterRequestNetworksIpAllocationPolicyBondPolicy getBondPolicy() {
            return this.bondPolicy;
        }

        public CreateClusterRequestNetworksIpAllocationPolicy setMachineTypePolicy(java.util.List<CreateClusterRequestNetworksIpAllocationPolicyMachineTypePolicy> machineTypePolicy) {
            this.machineTypePolicy = machineTypePolicy;
            return this;
        }
        public java.util.List<CreateClusterRequestNetworksIpAllocationPolicyMachineTypePolicy> getMachineTypePolicy() {
            return this.machineTypePolicy;
        }

        public CreateClusterRequestNetworksIpAllocationPolicy setNodePolicy(java.util.List<CreateClusterRequestNetworksIpAllocationPolicyNodePolicy> nodePolicy) {
            this.nodePolicy = nodePolicy;
            return this;
        }
        public java.util.List<CreateClusterRequestNetworksIpAllocationPolicyNodePolicy> getNodePolicy() {
            return this.nodePolicy;
        }

    }

    public static class CreateClusterRequestNetworksNewVpdInfoVpdSubnets extends TeaModel {
        /**
         * <p>The subnet CIDR block.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.1.8/24</p>
         */
        @NameInMap("SubnetCidr")
        public String subnetCidr;

        /**
         * <p>The subnet type.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.2.8/24</p>
         */
        @NameInMap("SubnetType")
        public String subnetType;

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-wulanchabu-b</p>
         */
        @NameInMap("ZoneId")
        public String zoneId;

        public static CreateClusterRequestNetworksNewVpdInfoVpdSubnets build(java.util.Map<String, ?> map) throws Exception {
            CreateClusterRequestNetworksNewVpdInfoVpdSubnets self = new CreateClusterRequestNetworksNewVpdInfoVpdSubnets();
            return TeaModel.build(map, self);
        }

        public CreateClusterRequestNetworksNewVpdInfoVpdSubnets setSubnetCidr(String subnetCidr) {
            this.subnetCidr = subnetCidr;
            return this;
        }
        public String getSubnetCidr() {
            return this.subnetCidr;
        }

        public CreateClusterRequestNetworksNewVpdInfoVpdSubnets setSubnetType(String subnetType) {
            this.subnetType = subnetType;
            return this;
        }
        public String getSubnetType() {
            return this.subnetType;
        }

        public CreateClusterRequestNetworksNewVpdInfoVpdSubnets setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

    public static class CreateClusterRequestNetworksNewVpdInfo extends TeaModel {
        /**
         * <p>The Cloud Enterprise Network (CEN) ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cen-1gb1eftc5qp2ao75fo</p>
         */
        @NameInMap("CenId")
        public String cenId;

        /**
         * <p>The cloud link CIDR block.</p>
         * 
         * <strong>example:</strong>
         * <p>172.16.0.0/24</p>
         */
        @NameInMap("CloudLinkCidr")
        public String cloudLinkCidr;

        /**
         * <p>The cloud link ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vcc-cn-c4dtycm5i08</p>
         */
        @NameInMap("CloudLinkId")
        public String cloudLinkId;

        /**
         * <p>The virtual private cloud (VPC).</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-0jl2x45apm6odc2c10h25</p>
         */
        @NameInMap("MonitorVpcId")
        public String monitorVpcId;

        /**
         * <p>The vSwitch.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-0jl2w3ffbghkss0x2foff</p>
         */
        @NameInMap("MonitorVswitchId")
        public String monitorVswitchId;

        /**
         * <p>The cluster CIDR block.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.0.0/16</p>
         */
        @NameInMap("VpdCidr")
        public String vpdCidr;

        /**
         * <p>The cluster subnets.</p>
         */
        @NameInMap("VpdSubnets")
        public java.util.List<CreateClusterRequestNetworksNewVpdInfoVpdSubnets> vpdSubnets;

        public static CreateClusterRequestNetworksNewVpdInfo build(java.util.Map<String, ?> map) throws Exception {
            CreateClusterRequestNetworksNewVpdInfo self = new CreateClusterRequestNetworksNewVpdInfo();
            return TeaModel.build(map, self);
        }

        public CreateClusterRequestNetworksNewVpdInfo setCenId(String cenId) {
            this.cenId = cenId;
            return this;
        }
        public String getCenId() {
            return this.cenId;
        }

        public CreateClusterRequestNetworksNewVpdInfo setCloudLinkCidr(String cloudLinkCidr) {
            this.cloudLinkCidr = cloudLinkCidr;
            return this;
        }
        public String getCloudLinkCidr() {
            return this.cloudLinkCidr;
        }

        public CreateClusterRequestNetworksNewVpdInfo setCloudLinkId(String cloudLinkId) {
            this.cloudLinkId = cloudLinkId;
            return this;
        }
        public String getCloudLinkId() {
            return this.cloudLinkId;
        }

        public CreateClusterRequestNetworksNewVpdInfo setMonitorVpcId(String monitorVpcId) {
            this.monitorVpcId = monitorVpcId;
            return this;
        }
        public String getMonitorVpcId() {
            return this.monitorVpcId;
        }

        public CreateClusterRequestNetworksNewVpdInfo setMonitorVswitchId(String monitorVswitchId) {
            this.monitorVswitchId = monitorVswitchId;
            return this;
        }
        public String getMonitorVswitchId() {
            return this.monitorVswitchId;
        }

        public CreateClusterRequestNetworksNewVpdInfo setVpdCidr(String vpdCidr) {
            this.vpdCidr = vpdCidr;
            return this;
        }
        public String getVpdCidr() {
            return this.vpdCidr;
        }

        public CreateClusterRequestNetworksNewVpdInfo setVpdSubnets(java.util.List<CreateClusterRequestNetworksNewVpdInfoVpdSubnets> vpdSubnets) {
            this.vpdSubnets = vpdSubnets;
            return this;
        }
        public java.util.List<CreateClusterRequestNetworksNewVpdInfoVpdSubnets> getVpdSubnets() {
            return this.vpdSubnets;
        }

    }

    public static class CreateClusterRequestNetworksVpdInfo extends TeaModel {
        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpd-vfuz6ejv</p>
         */
        @NameInMap("VpdId")
        public String vpdId;

        /**
         * <p>The list of cluster subnet IDs. This parameter is required when you use VpdInfo to reuse an existing VPD. If you provide only VpdId and omit this parameter, the API returns InvalidParameter.</p>
         */
        @NameInMap("VpdSubnets")
        public java.util.List<String> vpdSubnets;

        public static CreateClusterRequestNetworksVpdInfo build(java.util.Map<String, ?> map) throws Exception {
            CreateClusterRequestNetworksVpdInfo self = new CreateClusterRequestNetworksVpdInfo();
            return TeaModel.build(map, self);
        }

        public CreateClusterRequestNetworksVpdInfo setVpdId(String vpdId) {
            this.vpdId = vpdId;
            return this;
        }
        public String getVpdId() {
            return this.vpdId;
        }

        public CreateClusterRequestNetworksVpdInfo setVpdSubnets(java.util.List<String> vpdSubnets) {
            this.vpdSubnets = vpdSubnets;
            return this;
        }
        public java.util.List<String> getVpdSubnets() {
            return this.vpdSubnets;
        }

    }

    public static class CreateClusterRequestNetworks extends TeaModel {
        /**
         * <p>The IP address allocation policy.</p>
         */
        @NameInMap("IpAllocationPolicy")
        public java.util.List<CreateClusterRequestNetworksIpAllocationPolicy> ipAllocationPolicy;

        /**
         * <p>The VPD configuration information.</p>
         */
        @NameInMap("NewVpdInfo")
        public CreateClusterRequestNetworksNewVpdInfo newVpdInfo;

        /**
         * <p>The security group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1d3dvbh9by7j5rujax</p>
         */
        @NameInMap("SecurityGroupId")
        public String securityGroupId;

        /**
         * <p>The IP version.</p>
         * 
         * <strong>example:</strong>
         * <p>IPv4</p>
         */
        @NameInMap("TailIpVersion")
        public String tailIpVersion;

        /**
         * <p>The vSwitch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-asjdfklj</p>
         */
        @NameInMap("VSwitchId")
        public String vSwitchId;

        /**
         * <p>The zone ID of the vSwitch.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai-b</p>
         */
        @NameInMap("VSwitchZoneId")
        public String vSwitchZoneId;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-0jl36lqzmc06qogy0t5ll</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        /**
         * <p>The reused VPD information.</p>
         */
        @NameInMap("VpdInfo")
        public CreateClusterRequestNetworksVpdInfo vpdInfo;

        public static CreateClusterRequestNetworks build(java.util.Map<String, ?> map) throws Exception {
            CreateClusterRequestNetworks self = new CreateClusterRequestNetworks();
            return TeaModel.build(map, self);
        }

        public CreateClusterRequestNetworks setIpAllocationPolicy(java.util.List<CreateClusterRequestNetworksIpAllocationPolicy> ipAllocationPolicy) {
            this.ipAllocationPolicy = ipAllocationPolicy;
            return this;
        }
        public java.util.List<CreateClusterRequestNetworksIpAllocationPolicy> getIpAllocationPolicy() {
            return this.ipAllocationPolicy;
        }

        public CreateClusterRequestNetworks setNewVpdInfo(CreateClusterRequestNetworksNewVpdInfo newVpdInfo) {
            this.newVpdInfo = newVpdInfo;
            return this;
        }
        public CreateClusterRequestNetworksNewVpdInfo getNewVpdInfo() {
            return this.newVpdInfo;
        }

        public CreateClusterRequestNetworks setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public CreateClusterRequestNetworks setTailIpVersion(String tailIpVersion) {
            this.tailIpVersion = tailIpVersion;
            return this;
        }
        public String getTailIpVersion() {
            return this.tailIpVersion;
        }

        public CreateClusterRequestNetworks setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public CreateClusterRequestNetworks setVSwitchZoneId(String vSwitchZoneId) {
            this.vSwitchZoneId = vSwitchZoneId;
            return this;
        }
        public String getVSwitchZoneId() {
            return this.vSwitchZoneId;
        }

        public CreateClusterRequestNetworks setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

        public CreateClusterRequestNetworks setVpdInfo(CreateClusterRequestNetworksVpdInfo vpdInfo) {
            this.vpdInfo = vpdInfo;
            return this;
        }
        public CreateClusterRequestNetworksVpdInfo getVpdInfo() {
            return this.vpdInfo;
        }

    }

    public static class CreateClusterRequestNodeGroupsHyperNodesDataDisk extends TeaModel {
        /**
         * <p>Specifies whether to enable the burst feature (performance burst).</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("BurstingEnabled")
        public Boolean burstingEnabled;

        /**
         * <p>The category of the cloud disk. Valid values:</p>
         * <ul>
         * <li>cloud_essd: ESSD.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cloud_essd</p>
         */
        @NameInMap("Category")
        public String category;

        /**
         * <p>Specifies whether to delete the data cloud disk when the node is unsubscribed.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("DeleteWithNode")
        public Boolean deleteWithNode;

        /**
         * <p>The device name of the data cloud disk. This parameter is only used in full image scenarios. You can use this parameter to set the device name of the data cloud disk to match the source data cloud disk in the full image, and modify the properties of the corresponding data cloud disk. For scale-out without a full image, Device is set by the system by default. When you use a full image for scale-out:</p>
         * <ul>
         * <li>Regardless of whether the data cloud disk parameters are explicitly set, the system restores the data cloud disks from the source image for the user, and the content is consistent with the source image data cloud disks.</li>
         * <li>If data cloud disks are explicitly specified but the Device parameter is not set, additional empty data cloud disks are created. The quantity and properties are specified by the user data cloud disk parameters.</li>
         * <li>If the Device of the explicitly specified data cloud disk does not match the Device of the source image data cloud disk, additional empty data cloud disks are created. The quantity and properties are specified by the user data cloud disk parameters.</li>
         * <li>If multiple data cloud disks and their Devices are explicitly specified, but all Devices point to the device of a single data cloud disk in the source image, only one of the user-specified data cloud disks matches and overwrites the source image data cloud disk via the device. The other specified data cloud disks are silently discarded, and no additional empty data cloud disks are created.</li>
         * <li>If the Device of the explicitly specified data cloud disk matches the Device of the source image data cloud disk, no additional empty data cloud disks are created. The user-specified data cloud disks correspond one-to-one with the source image data cloud disks via the device. If the Size of the data cloud disk set by the user is less than the Size of the source image data cloud disk, the system returns HTTP status code 417 and the error message: Data disk Size can not be less than the image data disk snapshot size for Device &quot;/dev/xvdb&quot;.</li>
         * <li>The number of data cloud disks explicitly mounted to the node plus the number of data cloud disks restored from the image: for common cloud disk groups, the total cannot exceed 16; if CPFS is enabled, the total cannot exceed 4.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>/dev/xvdb</p>
         */
        @NameInMap("Device")
        public String device;

        /**
         * <p>Specifies whether to encrypt the data cloud disk. Valid values:</p>
         * <ul>
         * <li>true: Encrypt the data cloud disk.</li>
         * <li>false: Do not encrypt the data cloud disk.</li>
         * </ul>
         * <p>Default value: false.</p>
         * <blockquote>
         * <p>Notice: When you use a shared encrypted image to create a cloud disk based on an encrypted snapshot, you must specify the request parameter Encrypted=true for the cloud disk. This ensures that the created cloud disk uses the key of the shared party.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Encrypted")
        public Boolean encrypted;

        /**
         * <p>The KMS key ID corresponding to the data cloud disk.</p>
         * <p>If Encrypted is set to true and KMSKeyId is not specified, the default key is used for encryption, and the KMSKeyId value is returned after the instance is created.</p>
         * <ul>
         * <li>If the cloud disk is created from an unshared encrypted snapshot, the encryption key used by the snapshot is used by default.</li>
         * <li>If the cloud disk is created from a shared encrypted snapshot, the service key is used by default.</li>
         * <li>If the cloud disk is created in a region where account-level default encryption for Block Storage is enabled, the specified account-level key is used by default.</li>
         * <li>In other cases, the service key is used by default.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>57e27f4a-f60f-4e8f-bbae-6c042e9a5ed6</p>
         */
        @NameInMap("KMSKeyId")
        public String KMSKeyId;

        /**
         * <p>When you create an ESSD as the data cloud disk, set the performance level of the cloud disk. Valid values:</p>
         * <ul>
         * <li>PL0: The cloud disk can deliver up to 10,000 random read/write IOPS.</li>
         * <li>PL1: The cloud disk can deliver up to 50,000 random read/write IOPS.</li>
         * <li>PL2: The cloud disk can deliver up to 100,000 random read/write IOPS.</li>
         * <li>PL3: The cloud disk can deliver up to 1,000,000 random read/write IOPS.</li>
         * </ul>
         * <p>Default value: PL1.</p>
         * 
         * <strong>example:</strong>
         * <p>PL0</p>
         */
        @NameInMap("PerformanceLevel")
        public String performanceLevel;

        /**
         * <p>The read/write IOPS of the provisioned performance for a single ESSD AutoPL cloud disk.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        @NameInMap("ProvisionedIops")
        public Long provisionedIops;

        /**
         * <p>The size of the cloud disk. Unit: GiB.</p>
         * 
         * <strong>example:</strong>
         * <p>180</p>
         */
        @NameInMap("Size")
        public Integer size;

        public static CreateClusterRequestNodeGroupsHyperNodesDataDisk build(java.util.Map<String, ?> map) throws Exception {
            CreateClusterRequestNodeGroupsHyperNodesDataDisk self = new CreateClusterRequestNodeGroupsHyperNodesDataDisk();
            return TeaModel.build(map, self);
        }

        public CreateClusterRequestNodeGroupsHyperNodesDataDisk setBurstingEnabled(Boolean burstingEnabled) {
            this.burstingEnabled = burstingEnabled;
            return this;
        }
        public Boolean getBurstingEnabled() {
            return this.burstingEnabled;
        }

        public CreateClusterRequestNodeGroupsHyperNodesDataDisk setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public CreateClusterRequestNodeGroupsHyperNodesDataDisk setDeleteWithNode(Boolean deleteWithNode) {
            this.deleteWithNode = deleteWithNode;
            return this;
        }
        public Boolean getDeleteWithNode() {
            return this.deleteWithNode;
        }

        public CreateClusterRequestNodeGroupsHyperNodesDataDisk setDevice(String device) {
            this.device = device;
            return this;
        }
        public String getDevice() {
            return this.device;
        }

        public CreateClusterRequestNodeGroupsHyperNodesDataDisk setEncrypted(Boolean encrypted) {
            this.encrypted = encrypted;
            return this;
        }
        public Boolean getEncrypted() {
            return this.encrypted;
        }

        public CreateClusterRequestNodeGroupsHyperNodesDataDisk setKMSKeyId(String KMSKeyId) {
            this.KMSKeyId = KMSKeyId;
            return this;
        }
        public String getKMSKeyId() {
            return this.KMSKeyId;
        }

        public CreateClusterRequestNodeGroupsHyperNodesDataDisk setPerformanceLevel(String performanceLevel) {
            this.performanceLevel = performanceLevel;
            return this;
        }
        public String getPerformanceLevel() {
            return this.performanceLevel;
        }

        public CreateClusterRequestNodeGroupsHyperNodesDataDisk setProvisionedIops(Long provisionedIops) {
            this.provisionedIops = provisionedIops;
            return this;
        }
        public Long getProvisionedIops() {
            return this.provisionedIops;
        }

        public CreateClusterRequestNodeGroupsHyperNodesDataDisk setSize(Integer size) {
            this.size = size;
            return this;
        }
        public Integer getSize() {
            return this.size;
        }

    }

    public static class CreateClusterRequestNodeGroupsHyperNodes extends TeaModel {
        /**
         * <p>The list of data cloud disks.</p>
         */
        @NameInMap("DataDisk")
        public java.util.List<CreateClusterRequestNodeGroupsHyperNodesDataDisk> dataDisk;

        /**
         * <p>The hostname.</p>
         * 
         * <strong>example:</strong>
         * <p>q25b01265.cloud.ng152</p>
         */
        @NameInMap("Hostname")
        public String hostname;

        /**
         * <p>The hypernode ID.</p>
         * 
         * <strong>example:</strong>
         * <p>e01-dw72u2c23jk</p>
         */
        @NameInMap("HyperNodeId")
        public String hyperNodeId;

        /**
         * <p>The logon password.</p>
         * 
         * <strong>example:</strong>
         * <p>aaadddddfdsfdsfsdffd</p>
         */
        @NameInMap("LoginPassword")
        public String loginPassword;

        /**
         * <p>The vSwitch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1xn9iq3s3p8218c4qu4</p>
         */
        @NameInMap("VSwitchId")
        public String vSwitchId;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-uf689skpx56nk7yfw0jhy</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        public static CreateClusterRequestNodeGroupsHyperNodes build(java.util.Map<String, ?> map) throws Exception {
            CreateClusterRequestNodeGroupsHyperNodes self = new CreateClusterRequestNodeGroupsHyperNodes();
            return TeaModel.build(map, self);
        }

        public CreateClusterRequestNodeGroupsHyperNodes setDataDisk(java.util.List<CreateClusterRequestNodeGroupsHyperNodesDataDisk> dataDisk) {
            this.dataDisk = dataDisk;
            return this;
        }
        public java.util.List<CreateClusterRequestNodeGroupsHyperNodesDataDisk> getDataDisk() {
            return this.dataDisk;
        }

        public CreateClusterRequestNodeGroupsHyperNodes setHostname(String hostname) {
            this.hostname = hostname;
            return this;
        }
        public String getHostname() {
            return this.hostname;
        }

        public CreateClusterRequestNodeGroupsHyperNodes setHyperNodeId(String hyperNodeId) {
            this.hyperNodeId = hyperNodeId;
            return this;
        }
        public String getHyperNodeId() {
            return this.hyperNodeId;
        }

        public CreateClusterRequestNodeGroupsHyperNodes setLoginPassword(String loginPassword) {
            this.loginPassword = loginPassword;
            return this;
        }
        public String getLoginPassword() {
            return this.loginPassword;
        }

        public CreateClusterRequestNodeGroupsHyperNodes setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public CreateClusterRequestNodeGroupsHyperNodes setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateClusterRequestNodeGroupsNetworkInterface extends TeaModel {
        /**
         * <p>The network interface traffic mode. Valid values:</p>
         * <ul>
         * <li>Standard: Uses the TCP traffic mode (default).</li>
         * <li>HighPerformance: Enables the Elastic RDMA Interface (ERI) and uses the RDMA traffic mode.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Standard</p>
         */
        @NameInMap("NetworkInterfaceTrafficMode")
        public String networkInterfaceTrafficMode;

        /**
         * <p>The type of elastic network interface (ENI). Valid values: Primary: primary network interface controller (NIC).</p>
         * 
         * <strong>example:</strong>
         * <p>Primary</p>
         */
        @NameInMap("NetworkInterfaceType")
        public String networkInterfaceType;

        /**
         * <p>The number of queue pairs for the RDMA network interface at the node level. To attach multiple RDMA network interfaces to an instance, manually specify the QueuePairNumber for each network interface based on the maximum QueuePairNumber supported by the instance type and the planned number of network interfaces. Ensure that the total number of queue pairs across all network interfaces does not exceed the maximum value allowed for the instance type. Call DescribeNodeType to view the upper limit for the instance type. Note: This parameter takes effect only when NetworkInterfaceTrafficMode is set to HighPerformance. If this parameter is not specified, the primary network interface occupies the maximum number of queue pairs allowed for the instance type, which is 120.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("QueuePairNumber")
        public Integer queuePairNumber;

        public static CreateClusterRequestNodeGroupsNetworkInterface build(java.util.Map<String, ?> map) throws Exception {
            CreateClusterRequestNodeGroupsNetworkInterface self = new CreateClusterRequestNodeGroupsNetworkInterface();
            return TeaModel.build(map, self);
        }

        public CreateClusterRequestNodeGroupsNetworkInterface setNetworkInterfaceTrafficMode(String networkInterfaceTrafficMode) {
            this.networkInterfaceTrafficMode = networkInterfaceTrafficMode;
            return this;
        }
        public String getNetworkInterfaceTrafficMode() {
            return this.networkInterfaceTrafficMode;
        }

        public CreateClusterRequestNodeGroupsNetworkInterface setNetworkInterfaceType(String networkInterfaceType) {
            this.networkInterfaceType = networkInterfaceType;
            return this;
        }
        public String getNetworkInterfaceType() {
            return this.networkInterfaceType;
        }

        public CreateClusterRequestNodeGroupsNetworkInterface setQueuePairNumber(Integer queuePairNumber) {
            this.queuePairNumber = queuePairNumber;
            return this;
        }
        public Integer getQueuePairNumber() {
            return this.queuePairNumber;
        }

    }

    public static class CreateClusterRequestNodeGroupsNetworkOptions extends TeaModel {
        /**
         * <p>The group-level jumbo frame settings. When the instance type supports jumbo frames, you can choose to enable or disable them. Nodes are scaled out according to the group-level jumbo frame settings. If not set for the group, the cluster-level jumbo frame configuration is used for scale-out. When the instance type does not support jumbo frames, explicitly passing true or false is rejected and a 400 InvalidParameter error is returned. You can call ListMachineNetworkInfo to check whether the instance type supports jumbo frames.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("EnableJumboFrame")
        public Boolean enableJumboFrame;

        public static CreateClusterRequestNodeGroupsNetworkOptions build(java.util.Map<String, ?> map) throws Exception {
            CreateClusterRequestNodeGroupsNetworkOptions self = new CreateClusterRequestNodeGroupsNetworkOptions();
            return TeaModel.build(map, self);
        }

        public CreateClusterRequestNodeGroupsNetworkOptions setEnableJumboFrame(Boolean enableJumboFrame) {
            this.enableJumboFrame = enableJumboFrame;
            return this;
        }
        public Boolean getEnableJumboFrame() {
            return this.enableJumboFrame;
        }

    }

    public static class CreateClusterRequestNodeGroupsNodesDataDisk extends TeaModel {
        /**
         * <p>Specifies whether to enable the burst feature (performance burst).</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("BurstingEnabled")
        public Boolean burstingEnabled;

        /**
         * <p>The category of the data cloud disk.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud_essd</p>
         */
        @NameInMap("Category")
        public String category;

        /**
         * <p>Specifies whether to delete the data cloud disk when the node is unsubscribed.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("DeleteWithNode")
        public Boolean deleteWithNode;

        /**
         * <p>The device name of the data cloud disk. This parameter is only used in full image scenarios. You can use this parameter to set the device name of the data cloud disk to match the source data cloud disk in the full image, and modify the properties of the corresponding data cloud disk. For scale-out without a full image, Device is set by the system by default. When you use a full image for scale-out:</p>
         * <ul>
         * <li>Regardless of whether the data cloud disk parameters are explicitly set, the system restores the data cloud disks from the source image for the user, and the content is consistent with the source image data cloud disks.</li>
         * <li>If data cloud disks are explicitly specified but the Device parameter is not set, additional empty data cloud disks are created. The quantity and properties are specified by the user data cloud disk parameters.</li>
         * <li>If the Device of the explicitly specified data cloud disk does not match the Device of the source image data cloud disk, additional empty data cloud disks are created. The quantity and properties are specified by the user data cloud disk parameters.</li>
         * <li>If multiple data cloud disks and their Devices are explicitly specified, but all Devices point to the device of a single data cloud disk in the source image, only one of the user-specified data cloud disks matches and overwrites the source image data cloud disk via the device. The other specified data cloud disks are silently discarded, and no additional empty data cloud disks are created.</li>
         * <li>If the Device of the explicitly specified data cloud disk matches the Device of the source image data cloud disk, no additional empty data cloud disks are created. The user-specified data cloud disks correspond one-to-one with the source image data cloud disks via the device. If the Size of the data cloud disk set by the user is less than the Size of the source image data cloud disk, the system returns HTTP status code 417 and the error message: Data disk Size can not be less than the image data disk snapshot size for Device &quot;/dev/xvdb&quot;.</li>
         * <li>The number of data cloud disks explicitly mounted to the node plus the number of data cloud disks restored from the image: for common cloud disk groups, the total cannot exceed 16; if CPFS is enabled, the total cannot exceed 4.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>/dev/xvdb</p>
         */
        @NameInMap("Device")
        public String device;

        /**
         * <p>Specifies whether to encrypt the data cloud disk. Valid values:</p>
         * <ul>
         * <li>true: Encrypt the data cloud disk.</li>
         * <li>false: Do not encrypt the data cloud disk.</li>
         * </ul>
         * <p>Default value: false.</p>
         * <blockquote>
         * <p>Notice: When you use a shared encrypted image to create a cloud disk based on an encrypted snapshot, you must specify the request parameter Encrypted=true for the cloud disk. This ensures that the created cloud disk uses the key of the shared party.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Encrypted")
        public Boolean encrypted;

        /**
         * <p>The KMS key ID corresponding to the data cloud disk.</p>
         * <p>If Encrypted is set to true and KMSKeyId is not specified, the default key is used for encryption, and the KMSKeyId value is returned after the instance is created.</p>
         * <ul>
         * <li>If the cloud disk is created from an unshared encrypted snapshot, the encryption key used by the snapshot is used by default.</li>
         * <li>If the cloud disk is created from a shared encrypted snapshot, the service key is used by default.</li>
         * <li>If the cloud disk is created in a region where account-level default encryption for Block Storage is enabled, the specified account-level key is used by default.</li>
         * <li>In other cases, the service key is used by default.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>3c0655ca-59c8-4878-ac02-e7fb93656504</p>
         */
        @NameInMap("KMSKeyId")
        public String KMSKeyId;

        /**
         * <p>The performance metric of the data cloud disk.</p>
         * 
         * <strong>example:</strong>
         * <p>PL0</p>
         */
        @NameInMap("PerformanceLevel")
        public String performanceLevel;

        /**
         * <p>The provisioned performance (IOPS). Valid values: 0 to 50000.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("ProvisionedIops")
        public Long provisionedIops;

        /**
         * <p>The size of the cloud disk.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Size")
        public Integer size;

        public static CreateClusterRequestNodeGroupsNodesDataDisk build(java.util.Map<String, ?> map) throws Exception {
            CreateClusterRequestNodeGroupsNodesDataDisk self = new CreateClusterRequestNodeGroupsNodesDataDisk();
            return TeaModel.build(map, self);
        }

        public CreateClusterRequestNodeGroupsNodesDataDisk setBurstingEnabled(Boolean burstingEnabled) {
            this.burstingEnabled = burstingEnabled;
            return this;
        }
        public Boolean getBurstingEnabled() {
            return this.burstingEnabled;
        }

        public CreateClusterRequestNodeGroupsNodesDataDisk setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public CreateClusterRequestNodeGroupsNodesDataDisk setDeleteWithNode(Boolean deleteWithNode) {
            this.deleteWithNode = deleteWithNode;
            return this;
        }
        public Boolean getDeleteWithNode() {
            return this.deleteWithNode;
        }

        public CreateClusterRequestNodeGroupsNodesDataDisk setDevice(String device) {
            this.device = device;
            return this;
        }
        public String getDevice() {
            return this.device;
        }

        public CreateClusterRequestNodeGroupsNodesDataDisk setEncrypted(Boolean encrypted) {
            this.encrypted = encrypted;
            return this;
        }
        public Boolean getEncrypted() {
            return this.encrypted;
        }

        public CreateClusterRequestNodeGroupsNodesDataDisk setKMSKeyId(String KMSKeyId) {
            this.KMSKeyId = KMSKeyId;
            return this;
        }
        public String getKMSKeyId() {
            return this.KMSKeyId;
        }

        public CreateClusterRequestNodeGroupsNodesDataDisk setPerformanceLevel(String performanceLevel) {
            this.performanceLevel = performanceLevel;
            return this;
        }
        public String getPerformanceLevel() {
            return this.performanceLevel;
        }

        public CreateClusterRequestNodeGroupsNodesDataDisk setProvisionedIops(Long provisionedIops) {
            this.provisionedIops = provisionedIops;
            return this;
        }
        public Long getProvisionedIops() {
            return this.provisionedIops;
        }

        public CreateClusterRequestNodeGroupsNodesDataDisk setSize(Integer size) {
            this.size = size;
            return this;
        }
        public Integer getSize() {
            return this.size;
        }

    }

    public static class CreateClusterRequestNodeGroupsNodes extends TeaModel {
        /**
         * <p>The data cloud disk specifications.</p>
         */
        @NameInMap("DataDisk")
        public java.util.List<CreateClusterRequestNodeGroupsNodesDataDisk> dataDisk;

        /**
         * <p>The hostname.</p>
         * 
         * <strong>example:</strong>
         * <p>8d13b784-17a9-11ed-bc7b-acde48001122</p>
         */
        @NameInMap("Hostname")
        public String hostname;

        /**
         * <p>The logon password.</p>
         * 
         * <strong>example:</strong>
         * <p>Demo****123!</p>
         */
        @NameInMap("LoginPassword")
        public String loginPassword;

        /**
         * <p>The node ID.</p>
         * 
         * <strong>example:</strong>
         * <p>e01poc-cn-i7m2wnivf0d</p>
         */
        @NameInMap("NodeId")
        public String nodeId;

        /**
         * <p>The vSwitch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp169pi5fj151rrms4sia</p>
         */
        @NameInMap("VSwitchId")
        public String vSwitchId;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-0jlasms92fdxqd3wlf8ny</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        public static CreateClusterRequestNodeGroupsNodes build(java.util.Map<String, ?> map) throws Exception {
            CreateClusterRequestNodeGroupsNodes self = new CreateClusterRequestNodeGroupsNodes();
            return TeaModel.build(map, self);
        }

        public CreateClusterRequestNodeGroupsNodes setDataDisk(java.util.List<CreateClusterRequestNodeGroupsNodesDataDisk> dataDisk) {
            this.dataDisk = dataDisk;
            return this;
        }
        public java.util.List<CreateClusterRequestNodeGroupsNodesDataDisk> getDataDisk() {
            return this.dataDisk;
        }

        public CreateClusterRequestNodeGroupsNodes setHostname(String hostname) {
            this.hostname = hostname;
            return this;
        }
        public String getHostname() {
            return this.hostname;
        }

        public CreateClusterRequestNodeGroupsNodes setLoginPassword(String loginPassword) {
            this.loginPassword = loginPassword;
            return this;
        }
        public String getLoginPassword() {
            return this.loginPassword;
        }

        public CreateClusterRequestNodeGroupsNodes setNodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }
        public String getNodeId() {
            return this.nodeId;
        }

        public CreateClusterRequestNodeGroupsNodes setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public CreateClusterRequestNodeGroupsNodes setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateClusterRequestNodeGroupsSystemDisk extends TeaModel {
        /**
         * <p>The category of the cloud disk. Valid values:</p>
         * <ul>
         * <li>cloud_essd: ESSD.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cloud_essd</p>
         */
        @NameInMap("Category")
        public String category;

        /**
         * <p>Specifies whether to encrypt the system cloud disk. Valid values:</p>
         * <ul>
         * <li>true: Encrypt the system cloud disk.</li>
         * <li>false: Do not encrypt the system cloud disk.</li>
         * </ul>
         * <p>Default value: false.</p>
         * <blockquote>
         * <p>Notice: When you use a shared encrypted image to create a cloud disk based on an encrypted snapshot, you must specify the request parameter Encrypted=true for the cloud disk. This ensures that the created cloud disk uses the key of the shared party.</p>
         * </blockquote>
         * <blockquote>
         * <p>System cloud disk encryption during instance creation is not supported in Hong Kong (China) Zone D and Singapore Zone A.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Encrypted")
        public Boolean encrypted;

        /**
         * <p>The KMS key ID corresponding to the system cloud disk.</p>
         * <p>If Encrypted is set to true and KMSKeyId is not specified, the default key is used for encryption, and the KMSKeyId value is returned after the instance is created.</p>
         * <ul>
         * <li>If the cloud disk is created from an unshared encrypted snapshot, the encryption key used by the snapshot is used by default.</li>
         * <li>If the cloud disk is created from a shared encrypted snapshot, the service key is used by default.</li>
         * <li>If the cloud disk is created in a region where account-level default encryption for Block Storage is enabled, the specified account-level key is used by default.</li>
         * <li>In other cases, the service key is used by default.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>3b424bd2-b120-4185-9665-84e9a312d91a</p>
         */
        @NameInMap("KMSKeyId")
        public String KMSKeyId;

        /**
         * <p>When you create an ESSD as the system cloud disk, set the performance level of the cloud disk. Valid values:</p>
         * <ul>
         * <li>PL0: The cloud disk can deliver up to 10,000 random read/write IOPS.</li>
         * <li>PL1: The cloud disk can deliver up to 50,000 random read/write IOPS.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PL1</p>
         */
        @NameInMap("PerformanceLevel")
        public String performanceLevel;

        /**
         * <p>The size of the system cloud disk. Unit: GB.</p>
         * 
         * <strong>example:</strong>
         * <p>9999</p>
         */
        @NameInMap("Size")
        public Integer size;

        public static CreateClusterRequestNodeGroupsSystemDisk build(java.util.Map<String, ?> map) throws Exception {
            CreateClusterRequestNodeGroupsSystemDisk self = new CreateClusterRequestNodeGroupsSystemDisk();
            return TeaModel.build(map, self);
        }

        public CreateClusterRequestNodeGroupsSystemDisk setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public CreateClusterRequestNodeGroupsSystemDisk setEncrypted(Boolean encrypted) {
            this.encrypted = encrypted;
            return this;
        }
        public Boolean getEncrypted() {
            return this.encrypted;
        }

        public CreateClusterRequestNodeGroupsSystemDisk setKMSKeyId(String KMSKeyId) {
            this.KMSKeyId = KMSKeyId;
            return this;
        }
        public String getKMSKeyId() {
            return this.KMSKeyId;
        }

        public CreateClusterRequestNodeGroupsSystemDisk setPerformanceLevel(String performanceLevel) {
            this.performanceLevel = performanceLevel;
            return this;
        }
        public String getPerformanceLevel() {
            return this.performanceLevel;
        }

        public CreateClusterRequestNodeGroupsSystemDisk setSize(Integer size) {
            this.size = size;
            return this;
        }
        public Integer getSize() {
            return this.size;
        }

    }

    public static class CreateClusterRequestNodeGroups extends TeaModel {
        /**
         * <p>Specifies whether file system mounting is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("FileSystemMountEnabled")
        public Boolean fileSystemMountEnabled;

        /**
         * <p>The list of hypernodes.</p>
         */
        @NameInMap("HyperNodes")
        public java.util.List<CreateClusterRequestNodeGroupsHyperNodes> hyperNodes;

        /**
         * <p>The system image ID.</p>
         * 
         * <strong>example:</strong>
         * <p>i190297201634099844192</p>
         */
        @NameInMap("ImageId")
        public String imageId;

        /**
         * <p>The name of the key pair. You must specify at least one of LoginPassword and KeyPairName. If neither is specified, the API returns InvalidParameter.</p>
         * 
         * <strong>example:</strong>
         * <p>test-keypair</p>
         */
        @NameInMap("KeyPairName")
        public String keyPairName;

        /**
         * <p>The logon password. You must specify at least one of LoginPassword and KeyPairName. If neither is specified, the API returns InvalidParameter.</p>
         * 
         * <strong>example:</strong>
         * <p>Password</p>
         */
        @NameInMap("LoginPassword")
        public String loginPassword;

        /**
         * <p>The machine type.</p>
         * 
         * <strong>example:</strong>
         * <p>efg1.nvga1</p>
         */
        @NameInMap("MachineType")
        public String machineType;

        /**
         * <p>The network interface parameters.</p>
         */
        @NameInMap("NetworkInterface")
        public java.util.List<CreateClusterRequestNodeGroupsNetworkInterface> networkInterface;

        /**
         * <p>The network property settings.</p>
         */
        @NameInMap("NetworkOptions")
        public CreateClusterRequestNodeGroupsNetworkOptions networkOptions;

        /**
         * <p>The description of the node group.</p>
         * 
         * <strong>example:</strong>
         * <p>Default node group</p>
         */
        @NameInMap("NodeGroupDescription")
        public String nodeGroupDescription;

        /**
         * <p>The name of the node group.</p>
         * 
         * <strong>example:</strong>
         * <p>emr-default</p>
         */
        @NameInMap("NodeGroupName")
        public String nodeGroupName;

        /**
         * <p>The list of nodes.</p>
         */
        @NameInMap("Nodes")
        public java.util.List<CreateClusterRequestNodeGroupsNodes> nodes;

        /**
         * <p>The name of the RAM role for the node. You can call the ListRoles API operation of RAM to query the RAM roles that you have created. The trusted entity of the specified role must be Lingjun AI Computing Service.
         * Note: You cannot clear an existing role.</p>
         * 
         * <strong>example:</strong>
         * <p>xianwen-test-ram-role</p>
         */
        @NameInMap("RamRoleName")
        public String ramRoleName;

        /**
         * <p>The system cloud disk information.</p>
         */
        @NameInMap("SystemDisk")
        public CreateClusterRequestNodeGroupsSystemDisk systemDisk;

        /**
         * <p>The custom executable shell script. The script must be encoded in Base64. The maximum size of the raw data is 16 KB.</p>
         * 
         * <strong>example:</strong>
         * <p>ZWNobyBoZWxsbyBlY3Mh</p>
         */
        @NameInMap("UserData")
        public String userData;

        /**
         * <p>Specifies whether to enable GPU virtualization splitting.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("VirtualGpuEnabled")
        public Boolean virtualGpuEnabled;

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-i</p>
         */
        @NameInMap("ZoneId")
        public String zoneId;

        public static CreateClusterRequestNodeGroups build(java.util.Map<String, ?> map) throws Exception {
            CreateClusterRequestNodeGroups self = new CreateClusterRequestNodeGroups();
            return TeaModel.build(map, self);
        }

        public CreateClusterRequestNodeGroups setFileSystemMountEnabled(Boolean fileSystemMountEnabled) {
            this.fileSystemMountEnabled = fileSystemMountEnabled;
            return this;
        }
        public Boolean getFileSystemMountEnabled() {
            return this.fileSystemMountEnabled;
        }

        public CreateClusterRequestNodeGroups setHyperNodes(java.util.List<CreateClusterRequestNodeGroupsHyperNodes> hyperNodes) {
            this.hyperNodes = hyperNodes;
            return this;
        }
        public java.util.List<CreateClusterRequestNodeGroupsHyperNodes> getHyperNodes() {
            return this.hyperNodes;
        }

        public CreateClusterRequestNodeGroups setImageId(String imageId) {
            this.imageId = imageId;
            return this;
        }
        public String getImageId() {
            return this.imageId;
        }

        public CreateClusterRequestNodeGroups setKeyPairName(String keyPairName) {
            this.keyPairName = keyPairName;
            return this;
        }
        public String getKeyPairName() {
            return this.keyPairName;
        }

        public CreateClusterRequestNodeGroups setLoginPassword(String loginPassword) {
            this.loginPassword = loginPassword;
            return this;
        }
        public String getLoginPassword() {
            return this.loginPassword;
        }

        public CreateClusterRequestNodeGroups setMachineType(String machineType) {
            this.machineType = machineType;
            return this;
        }
        public String getMachineType() {
            return this.machineType;
        }

        public CreateClusterRequestNodeGroups setNetworkInterface(java.util.List<CreateClusterRequestNodeGroupsNetworkInterface> networkInterface) {
            this.networkInterface = networkInterface;
            return this;
        }
        public java.util.List<CreateClusterRequestNodeGroupsNetworkInterface> getNetworkInterface() {
            return this.networkInterface;
        }

        public CreateClusterRequestNodeGroups setNetworkOptions(CreateClusterRequestNodeGroupsNetworkOptions networkOptions) {
            this.networkOptions = networkOptions;
            return this;
        }
        public CreateClusterRequestNodeGroupsNetworkOptions getNetworkOptions() {
            return this.networkOptions;
        }

        public CreateClusterRequestNodeGroups setNodeGroupDescription(String nodeGroupDescription) {
            this.nodeGroupDescription = nodeGroupDescription;
            return this;
        }
        public String getNodeGroupDescription() {
            return this.nodeGroupDescription;
        }

        public CreateClusterRequestNodeGroups setNodeGroupName(String nodeGroupName) {
            this.nodeGroupName = nodeGroupName;
            return this;
        }
        public String getNodeGroupName() {
            return this.nodeGroupName;
        }

        public CreateClusterRequestNodeGroups setNodes(java.util.List<CreateClusterRequestNodeGroupsNodes> nodes) {
            this.nodes = nodes;
            return this;
        }
        public java.util.List<CreateClusterRequestNodeGroupsNodes> getNodes() {
            return this.nodes;
        }

        public CreateClusterRequestNodeGroups setRamRoleName(String ramRoleName) {
            this.ramRoleName = ramRoleName;
            return this;
        }
        public String getRamRoleName() {
            return this.ramRoleName;
        }

        public CreateClusterRequestNodeGroups setSystemDisk(CreateClusterRequestNodeGroupsSystemDisk systemDisk) {
            this.systemDisk = systemDisk;
            return this;
        }
        public CreateClusterRequestNodeGroupsSystemDisk getSystemDisk() {
            return this.systemDisk;
        }

        public CreateClusterRequestNodeGroups setUserData(String userData) {
            this.userData = userData;
            return this;
        }
        public String getUserData() {
            return this.userData;
        }

        public CreateClusterRequestNodeGroups setVirtualGpuEnabled(Boolean virtualGpuEnabled) {
            this.virtualGpuEnabled = virtualGpuEnabled;
            return this;
        }
        public Boolean getVirtualGpuEnabled() {
            return this.virtualGpuEnabled;
        }

        public CreateClusterRequestNodeGroups setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

    public static class CreateClusterRequestTag extends TeaModel {
        /**
         * <p>The tag key.</p>
         * 
         * <strong>example:</strong>
         * <p>env-name</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value.</p>
         * 
         * <strong>example:</strong>
         * <p>dev</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateClusterRequestTag build(java.util.Map<String, ?> map) throws Exception {
            CreateClusterRequestTag self = new CreateClusterRequestTag();
            return TeaModel.build(map, self);
        }

        public CreateClusterRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CreateClusterRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
