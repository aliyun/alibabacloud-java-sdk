// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateManagedCollectorRequest extends TeaModel {
    /**
     * <p>The idempotency token. This parameter is required for create and update requests that are not dry runs. The token must be 1 to 64 characters in length and can contain only printable ASCII characters. Use the same token when you retry the same request, and use a new token for different configuration changes.</p>
     * 
     * <strong>example:</strong>
     * <p>collector-create-20261210-001</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    /**
     * <p>Specifies whether to perform only a control plane dry run. Valid values:</p>
     * <ul>
     * <li>true: Only the dry run result is returned. The instance is not created or updated.</li>
     * <li>false: The actual changes are processed.
     * Default value: false.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("dryRun")
    public Boolean dryRun;

    /**
     * <p>The name of the managed Collector instance.</p>
     * 
     * <strong>example:</strong>
     * <p>production-otel-collector</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The initial runtime version, complete native YAML, and customer network configuration of the instance.</p>
     */
    @NameInMap("spec")
    public CreateManagedCollectorRequestSpec spec;

    /**
     * <p>The configuration or result of delivering Collector self-monitoring logs and metrics to a customer Simple Log Service (SLS) project.</p>
     */
    @NameInMap("telemetry")
    public CreateManagedCollectorRequestTelemetry telemetry;

    public static CreateManagedCollectorRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateManagedCollectorRequest self = new CreateManagedCollectorRequest();
        return TeaModel.build(map, self);
    }

    public CreateManagedCollectorRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateManagedCollectorRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public CreateManagedCollectorRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateManagedCollectorRequest setSpec(CreateManagedCollectorRequestSpec spec) {
        this.spec = spec;
        return this;
    }
    public CreateManagedCollectorRequestSpec getSpec() {
        return this.spec;
    }

    public CreateManagedCollectorRequest setTelemetry(CreateManagedCollectorRequestTelemetry telemetry) {
        this.telemetry = telemetry;
        return this;
    }
    public CreateManagedCollectorRequestTelemetry getTelemetry() {
        return this.telemetry;
    }

    public static class CreateManagedCollectorRequestSpecNetwork extends TeaModel {
        /**
         * <p>The set of enabled OTLP receiver protocols. Valid values include grpc and http, which correspond to ports 4317 and 4318, respectively.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;grpc&quot;, &quot;http&quot;]</p>
         */
        @NameInMap("protocols")
        public java.util.List<String> protocols;

        /**
         * <p>The resource specifications for running the Collector. Currently, only standard is supported. If this parameter is omitted, the platform standard specifications are used.</p>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        @NameInMap("resourceProfile")
        public String resourceProfile;

        /**
         * <p>The ID of the security group in the customer VPC. The security group must belong to the specified vpcId. Configure appropriate network rules based on the receiver protocols and access sources.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-uf6abcdefghijklmnopqr</p>
         */
        @NameInMap("securityGroupId")
        public String securityGroupId;

        /**
         * <p>The reference name of the authorized mutual TLS credentials for the OTLP receiver. Use a reference that can be resolved by the platform. Do not submit the certificate or private key content in this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>collector-tls</p>
         */
        @NameInMap("tlsSecretRef")
        public String tlsSecretRef;

        /**
         * <p>The ID of the vSwitch in the customer VPC. The vSwitch is used to allocate the IP address of the elastic network interface (ENI) that connects to the customer network. The vSwitch must belong to the specified vpcId.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-uf6abcdefghijklmnopqr</p>
         */
        @NameInMap("vSwitchId")
        public String vSwitchId;

        /**
         * <p>The ID of the customer VPC. The VPC must be the same as the VPC to which the vSwitch and security group belong, and the region must be the same as the instance region.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-uf6abcdefghijklmnopqr</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        public static CreateManagedCollectorRequestSpecNetwork build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedCollectorRequestSpecNetwork self = new CreateManagedCollectorRequestSpecNetwork();
            return TeaModel.build(map, self);
        }

        public CreateManagedCollectorRequestSpecNetwork setProtocols(java.util.List<String> protocols) {
            this.protocols = protocols;
            return this;
        }
        public java.util.List<String> getProtocols() {
            return this.protocols;
        }

        public CreateManagedCollectorRequestSpecNetwork setResourceProfile(String resourceProfile) {
            this.resourceProfile = resourceProfile;
            return this;
        }
        public String getResourceProfile() {
            return this.resourceProfile;
        }

        public CreateManagedCollectorRequestSpecNetwork setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public CreateManagedCollectorRequestSpecNetwork setTlsSecretRef(String tlsSecretRef) {
            this.tlsSecretRef = tlsSecretRef;
            return this;
        }
        public String getTlsSecretRef() {
            return this.tlsSecretRef;
        }

        public CreateManagedCollectorRequestSpecNetwork setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public CreateManagedCollectorRequestSpecNetwork setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateManagedCollectorRequestSpec extends TeaModel {
        /**
         * <p>The open source version number of the Collector. Valid values are returned by the ListManagedCollectorRuntimeVersions operation in the current region. When you switch versions, you must also submit a complete configYaml that matches the target version.</p>
         * 
         * <strong>example:</strong>
         * <p>0.165.0</p>
         */
        @NameInMap("collectorVersion")
        public String collectorVersion;

        /**
         * <p>The complete native YAML string used by this version of the Collector. The UTF-8 encoded string cannot exceed 256 KiB in size. The OTLP receiver protocol must be consistent with the selected protocols. The trace pipeline can reference the platform-injected otlp_grpc or arms exporter.</p>
         * 
         * <strong>example:</strong>
         * <p>receivers:\n  otlp:\n    protocols:\n      grpc: {}\n      http: {}\nprocessors:\n  batch: {}\nservice:\n  pipelines:\n    traces:\n      receivers: [otlp]\n      processors: [batch]\n      exporters: [otlp_grpc/arms]\n</p>
         */
        @NameInMap("configYaml")
        public String configYaml;

        /**
         * <p>The customer VPC, vSwitch, security group, OTLP receiver protocols, and TLS credential references used by the instance.</p>
         */
        @NameInMap("network")
        public CreateManagedCollectorRequestSpecNetwork network;

        public static CreateManagedCollectorRequestSpec build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedCollectorRequestSpec self = new CreateManagedCollectorRequestSpec();
            return TeaModel.build(map, self);
        }

        public CreateManagedCollectorRequestSpec setCollectorVersion(String collectorVersion) {
            this.collectorVersion = collectorVersion;
            return this;
        }
        public String getCollectorVersion() {
            return this.collectorVersion;
        }

        public CreateManagedCollectorRequestSpec setConfigYaml(String configYaml) {
            this.configYaml = configYaml;
            return this;
        }
        public String getConfigYaml() {
            return this.configYaml;
        }

        public CreateManagedCollectorRequestSpec setNetwork(CreateManagedCollectorRequestSpecNetwork network) {
            this.network = network;
            return this;
        }
        public CreateManagedCollectorRequestSpecNetwork getNetwork() {
            return this.network;
        }

    }

    public static class CreateManagedCollectorRequestTelemetry extends TeaModel {
        /**
         * <p>Specifies whether to deliver Collector self-monitoring logs and metrics to the specified customer SLS project. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The name of the destination SLS project for customer self-monitoring logs and metrics. When delivery is enabled, use an existing and authorized project under the current account.</p>
         * 
         * <strong>example:</strong>
         * <p>collector-telemetry-example</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The region ID of the destination SLS project for self-monitoring. The region ID must be the same as the actual region of the specified project.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("regionId")
        public String regionId;

        public static CreateManagedCollectorRequestTelemetry build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedCollectorRequestTelemetry self = new CreateManagedCollectorRequestTelemetry();
            return TeaModel.build(map, self);
        }

        public CreateManagedCollectorRequestTelemetry setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public CreateManagedCollectorRequestTelemetry setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public CreateManagedCollectorRequestTelemetry setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

    }

}
