// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetManagedCollectorResponseBody extends TeaModel {
    /**
     * <p>The running status, effective configuration, and private network access information of the specified instance.</p>
     */
    @NameInMap("collector")
    public GetManagedCollectorResponseBodyCollector collector;

    /**
     * <p>The unique identifier of the request, which is used to locate server-side requests and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetManagedCollectorResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetManagedCollectorResponseBody self = new GetManagedCollectorResponseBody();
        return TeaModel.build(map, self);
    }

    public GetManagedCollectorResponseBody setCollector(GetManagedCollectorResponseBodyCollector collector) {
        this.collector = collector;
        return this;
    }
    public GetManagedCollectorResponseBodyCollector getCollector() {
        return this.collector;
    }

    public GetManagedCollectorResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetManagedCollectorResponseBodyCollectorEndpoint extends TeaModel {
        /**
         * <p>The private OTLP access address of the instance, which can be a private IP address or a domain name. The client uses this return value and the protocol ports in ports to connect. The actual address is subject to the instance return value.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.1.10</p>
         */
        @NameInMap("host")
        public String host;

        /**
         * <p>The mapping from enabled OTLP protocols to TCP port numbers. grpc corresponds to 4317, and http corresponds to 4318.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;grpc&quot;:4317,&quot;http&quot;:4318}</p>
         */
        @NameInMap("ports")
        public java.util.Map<String, Long> ports;

        /**
         * <p>The server name used by the client to validate the receiver TLS certificate. It is used in conjunction with the private access address.</p>
         * 
         * <strong>example:</strong>
         * <p>collector.example.com</p>
         */
        @NameInMap("tlsServerName")
        public String tlsServerName;

        public static GetManagedCollectorResponseBodyCollectorEndpoint build(java.util.Map<String, ?> map) throws Exception {
            GetManagedCollectorResponseBodyCollectorEndpoint self = new GetManagedCollectorResponseBodyCollectorEndpoint();
            return TeaModel.build(map, self);
        }

        public GetManagedCollectorResponseBodyCollectorEndpoint setHost(String host) {
            this.host = host;
            return this;
        }
        public String getHost() {
            return this.host;
        }

        public GetManagedCollectorResponseBodyCollectorEndpoint setPorts(java.util.Map<String, Long> ports) {
            this.ports = ports;
            return this;
        }
        public java.util.Map<String, Long> getPorts() {
            return this.ports;
        }

        public GetManagedCollectorResponseBodyCollectorEndpoint setTlsServerName(String tlsServerName) {
            this.tlsServerName = tlsServerName;
            return this;
        }
        public String getTlsServerName() {
            return this.tlsServerName;
        }

    }

    public static class GetManagedCollectorResponseBodyCollectorLastChange extends TeaModel {
        /**
         * <p>The reason for the result or the desensitized diagnostic information. This parameter can be empty if there is no diagnostic reason.</p>
         * 
         * <strong>example:</strong>
         * <p>ConfigurationRestored</p>
         */
        @NameInMap("reason")
        public String reason;

        /**
         * <p>The result of the latest runtime configuration change. Valid values: Pending, Succeeded, and Failed. If the instance has rolled back to the previous version and continues to run, the result of the failed change remains Failed.</p>
         * 
         * <strong>example:</strong>
         * <p>Succeeded</p>
         */
        @NameInMap("result")
        public String result;

        /**
         * <p>The instance revision number, which indicates the instance change revision accepted by the control plane. Pass the current value obtained from the query to expectedVersion during an update.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("revision")
        public Long revision;

        public static GetManagedCollectorResponseBodyCollectorLastChange build(java.util.Map<String, ?> map) throws Exception {
            GetManagedCollectorResponseBodyCollectorLastChange self = new GetManagedCollectorResponseBodyCollectorLastChange();
            return TeaModel.build(map, self);
        }

        public GetManagedCollectorResponseBodyCollectorLastChange setReason(String reason) {
            this.reason = reason;
            return this;
        }
        public String getReason() {
            return this.reason;
        }

        public GetManagedCollectorResponseBodyCollectorLastChange setResult(String result) {
            this.result = result;
            return this;
        }
        public String getResult() {
            return this.result;
        }

        public GetManagedCollectorResponseBodyCollectorLastChange setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

    }

    public static class GetManagedCollectorResponseBodyCollectorNetwork extends TeaModel {
        /**
         * <p>The enabled OTLP receiving protocols. The collection can include grpc and http, which correspond to ports 4317 and 4318 respectively.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;grpc&quot;, &quot;http&quot;]</p>
         */
        @NameInMap("protocols")
        public java.util.List<String> protocols;

        /**
         * <p>The resource specifications for running the collector. Currently, standard is supported. If omitted, the platform standard specifications are used.</p>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        @NameInMap("resourceProfile")
        public String resourceProfile;

        /**
         * <p>The ID of the security group in the customer VPC. The security group must belong to the specified VPC and have corresponding network rules configured based on the receiving protocols and access sources.</p>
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
         * <p>The ID of the vSwitch in the customer VPC, which is used to allocate the ENI address for accessing the customer network. The vSwitch must belong to the specified VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-uf6abcdefghijklmnopqr</p>
         */
        @NameInMap("vSwitchId")
        public String vSwitchId;

        /**
         * <p>The ID of the customer VPC. The VPC must be the same as the vSwitch and security group, and the region must be the same as the instance region.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-uf6abcdefghijklmnopqr</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        public static GetManagedCollectorResponseBodyCollectorNetwork build(java.util.Map<String, ?> map) throws Exception {
            GetManagedCollectorResponseBodyCollectorNetwork self = new GetManagedCollectorResponseBodyCollectorNetwork();
            return TeaModel.build(map, self);
        }

        public GetManagedCollectorResponseBodyCollectorNetwork setProtocols(java.util.List<String> protocols) {
            this.protocols = protocols;
            return this;
        }
        public java.util.List<String> getProtocols() {
            return this.protocols;
        }

        public GetManagedCollectorResponseBodyCollectorNetwork setResourceProfile(String resourceProfile) {
            this.resourceProfile = resourceProfile;
            return this;
        }
        public String getResourceProfile() {
            return this.resourceProfile;
        }

        public GetManagedCollectorResponseBodyCollectorNetwork setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public GetManagedCollectorResponseBodyCollectorNetwork setTlsSecretRef(String tlsSecretRef) {
            this.tlsSecretRef = tlsSecretRef;
            return this;
        }
        public String getTlsSecretRef() {
            return this.tlsSecretRef;
        }

        public GetManagedCollectorResponseBodyCollectorNetwork setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public GetManagedCollectorResponseBodyCollectorNetwork setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class GetManagedCollectorResponseBodyCollectorTelemetryLogs extends TeaModel {
        /**
         * <p>The self-monitoring delivery status. Valid values: Disabled, Pending, Active, and Failed. The latest successful delivery time is separately indicated by lastDeliveredAt.</p>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        @NameInMap("deliveryStatus")
        public String deliveryStatus;

        /**
         * <p>The time when data was last successfully delivered, in UTC ISO 8601 format, such as 2026-12-10T02:00:00Z. This parameter can be empty if no successful delivery has been observed.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-10T02:00:00Z</p>
         */
        @NameInMap("lastDeliveredAt")
        public String lastDeliveredAt;

        /**
         * <p>The desensitized reason why the self-monitoring delivery has not succeeded or failed. This parameter can be empty during normal delivery.</p>
         * 
         * <strong>example:</strong>
         * <p>WaitingForLogSample</p>
         */
        @NameInMap("reason")
        public String reason;

        /**
         * <p>The name of the target storage maintained by the platform in the specified customer project. The storage is a Logstore for logs and a Metricstore for metrics. The actual return value prevails.</p>
         * 
         * <strong>example:</strong>
         * <p>managed-collector-logs-0123456789abcdef</p>
         */
        @NameInMap("store")
        public String store;

        public static GetManagedCollectorResponseBodyCollectorTelemetryLogs build(java.util.Map<String, ?> map) throws Exception {
            GetManagedCollectorResponseBodyCollectorTelemetryLogs self = new GetManagedCollectorResponseBodyCollectorTelemetryLogs();
            return TeaModel.build(map, self);
        }

        public GetManagedCollectorResponseBodyCollectorTelemetryLogs setDeliveryStatus(String deliveryStatus) {
            this.deliveryStatus = deliveryStatus;
            return this;
        }
        public String getDeliveryStatus() {
            return this.deliveryStatus;
        }

        public GetManagedCollectorResponseBodyCollectorTelemetryLogs setLastDeliveredAt(String lastDeliveredAt) {
            this.lastDeliveredAt = lastDeliveredAt;
            return this;
        }
        public String getLastDeliveredAt() {
            return this.lastDeliveredAt;
        }

        public GetManagedCollectorResponseBodyCollectorTelemetryLogs setReason(String reason) {
            this.reason = reason;
            return this;
        }
        public String getReason() {
            return this.reason;
        }

        public GetManagedCollectorResponseBodyCollectorTelemetryLogs setStore(String store) {
            this.store = store;
            return this;
        }
        public String getStore() {
            return this.store;
        }

    }

    public static class GetManagedCollectorResponseBodyCollectorTelemetryMetrics extends TeaModel {
        /**
         * <p>The self-monitoring delivery status. Valid values: Disabled, Pending, Active, and Failed. The latest successful delivery time is separately indicated by lastDeliveredAt.</p>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        @NameInMap("deliveryStatus")
        public String deliveryStatus;

        /**
         * <p>The time when data was last successfully delivered, in UTC ISO 8601 format, such as 2026-12-10T02:00:00Z. This parameter can be empty if no successful delivery has been observed.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-10T02:00:00Z</p>
         */
        @NameInMap("lastDeliveredAt")
        public String lastDeliveredAt;

        /**
         * <p>The desensitized reason why the self-monitoring delivery has not succeeded or failed. This parameter can be empty during normal delivery.</p>
         * 
         * <strong>example:</strong>
         * <p>WaitingForLogSample</p>
         */
        @NameInMap("reason")
        public String reason;

        /**
         * <p>The name of the target storage maintained by the platform in the specified customer project. The storage is a Logstore for logs and a Metricstore for metrics. The actual return value prevails.</p>
         * 
         * <strong>example:</strong>
         * <p>managed-collector-logs-0123456789abcdef</p>
         */
        @NameInMap("store")
        public String store;

        public static GetManagedCollectorResponseBodyCollectorTelemetryMetrics build(java.util.Map<String, ?> map) throws Exception {
            GetManagedCollectorResponseBodyCollectorTelemetryMetrics self = new GetManagedCollectorResponseBodyCollectorTelemetryMetrics();
            return TeaModel.build(map, self);
        }

        public GetManagedCollectorResponseBodyCollectorTelemetryMetrics setDeliveryStatus(String deliveryStatus) {
            this.deliveryStatus = deliveryStatus;
            return this;
        }
        public String getDeliveryStatus() {
            return this.deliveryStatus;
        }

        public GetManagedCollectorResponseBodyCollectorTelemetryMetrics setLastDeliveredAt(String lastDeliveredAt) {
            this.lastDeliveredAt = lastDeliveredAt;
            return this;
        }
        public String getLastDeliveredAt() {
            return this.lastDeliveredAt;
        }

        public GetManagedCollectorResponseBodyCollectorTelemetryMetrics setReason(String reason) {
            this.reason = reason;
            return this;
        }
        public String getReason() {
            return this.reason;
        }

        public GetManagedCollectorResponseBodyCollectorTelemetryMetrics setStore(String store) {
            this.store = store;
            return this;
        }
        public String getStore() {
            return this.store;
        }

    }

    public static class GetManagedCollectorResponseBodyCollectorTelemetry extends TeaModel {
        /**
         * <p>Specifies whether to deliver collector self-monitoring logs and metrics to the specified customer Simple Log Service project. A value of true indicates that the delivery is enabled. A value of false indicates that the delivery is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The target storage, status, success time, and diagnostic reason for self-monitoring log delivery.</p>
         */
        @NameInMap("logs")
        public GetManagedCollectorResponseBodyCollectorTelemetryLogs logs;

        /**
         * <p>The target storage, status, success time, and diagnostic reason for self-monitoring metrics delivery.</p>
         */
        @NameInMap("metrics")
        public GetManagedCollectorResponseBodyCollectorTelemetryMetrics metrics;

        /**
         * <p>The name of the target Simple Log Service project for customer self-monitoring logs and metrics. When delivery is enabled, use an existing and authorized project under the current account.</p>
         * 
         * <strong>example:</strong>
         * <p>collector-telemetry-example</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The region ID of the target Simple Log Service project for self-monitoring. The region ID must be the same as the actual region of the specified project.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("regionId")
        public String regionId;

        public static GetManagedCollectorResponseBodyCollectorTelemetry build(java.util.Map<String, ?> map) throws Exception {
            GetManagedCollectorResponseBodyCollectorTelemetry self = new GetManagedCollectorResponseBodyCollectorTelemetry();
            return TeaModel.build(map, self);
        }

        public GetManagedCollectorResponseBodyCollectorTelemetry setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetManagedCollectorResponseBodyCollectorTelemetry setLogs(GetManagedCollectorResponseBodyCollectorTelemetryLogs logs) {
            this.logs = logs;
            return this;
        }
        public GetManagedCollectorResponseBodyCollectorTelemetryLogs getLogs() {
            return this.logs;
        }

        public GetManagedCollectorResponseBodyCollectorTelemetry setMetrics(GetManagedCollectorResponseBodyCollectorTelemetryMetrics metrics) {
            this.metrics = metrics;
            return this;
        }
        public GetManagedCollectorResponseBodyCollectorTelemetryMetrics getMetrics() {
            return this.metrics;
        }

        public GetManagedCollectorResponseBodyCollectorTelemetry setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public GetManagedCollectorResponseBodyCollectorTelemetry setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

    }

    public static class GetManagedCollectorResponseBodyCollector extends TeaModel {
        /**
         * <p>Indicates whether the current effective configuration references and enables the platform ARMS trace exporter. A value of true indicates that the exporter is enabled. A value of false indicates that the exporter is disabled. This value does not indicate that the target workspace has successfully received and stored the data.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("armsExportEnabled")
        public Boolean armsExportEnabled;

        /**
         * <p>The instance identity of the managed collector. This value is returned by the create operation. Use the same instance identity for query, update, and delete operations.</p>
         * 
         * <strong>example:</strong>
         * <p>mc-0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("collectorId")
        public String collectorId;

        /**
         * <p>The open-source version number of the collector. Valid values are returned by ListManagedCollectorRuntimeVersions in the current region. When switching versions, submit the complete configYaml that matches the target version at the same time.</p>
         * 
         * <strong>example:</strong>
         * <p>0.165.0</p>
         */
        @NameInMap("collectorVersion")
        public String collectorVersion;

        /**
         * <p>The effective native YAML of the customer. This is returned only by GetManagedCollector when includeConfig is set to true and an effective configuration exists. List queries do not return the configuration content.</p>
         * 
         * <strong>example:</strong>
         * <p>receivers:\\n  otlp:\\n    protocols:\\n      grpc: {}\\n      http: {}\\nprocessors:\\n  batch: {}\\nservice:\\n  pipelines:\\n    traces:\\n      receivers: [otlp]\\n      processors: [batch]\\n      exporters: [otlp_grpc/arms]\\n</p>
         */
        @NameInMap("configYaml")
        public String configYaml;

        /**
         * <p>The private access address, protocol ports, and TLS server name provided by the instance to the customer VPC.</p>
         */
        @NameInMap("endpoint")
        public GetManagedCollectorResponseBodyCollectorEndpoint endpoint;

        /**
         * <p>The accepted revision, processing result, and desensitized reason of the latest runtime configuration change.</p>
         */
        @NameInMap("lastChange")
        public GetManagedCollectorResponseBodyCollectorLastChange lastChange;

        /**
         * <p>The name of the managed collector instance.</p>
         * 
         * <strong>example:</strong>
         * <p>production-otel-collector</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The customer VPC, vSwitch, security group, OTLP receiving protocols, and TLS credential references used by the instance.</p>
         */
        @NameInMap("network")
        public GetManagedCollectorResponseBodyCollectorNetwork network;

        /**
         * <p>The Alibaba Cloud region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The instance revision number, which indicates the instance change revision accepted by the control plane. Pass the current value obtained from the query to expectedVersion during an update.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("revision")
        public Long revision;

        /**
         * <p>The instance status. Valid values: Creating, Running, Updating, Failed, Deleting, and Deleted. The status after an operation is accepted does not indicate that the asynchronous deployment or cleanup is complete.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The configuration or result of delivering collector self-monitoring logs and metrics to the customer Simple Log Service project.</p>
         */
        @NameInMap("telemetry")
        public GetManagedCollectorResponseBodyCollectorTelemetry telemetry;

        /**
         * <p>The ID of the customer VPC. The VPC must be the same as the vSwitch and security group, and the region must be the same as the instance region.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-uf6abcdefghijklmnopqr</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        /**
         * <p>The name of the workspace. The workspace must exist in the current account and the requested region. Set this parameter to default to use the default workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static GetManagedCollectorResponseBodyCollector build(java.util.Map<String, ?> map) throws Exception {
            GetManagedCollectorResponseBodyCollector self = new GetManagedCollectorResponseBodyCollector();
            return TeaModel.build(map, self);
        }

        public GetManagedCollectorResponseBodyCollector setArmsExportEnabled(Boolean armsExportEnabled) {
            this.armsExportEnabled = armsExportEnabled;
            return this;
        }
        public Boolean getArmsExportEnabled() {
            return this.armsExportEnabled;
        }

        public GetManagedCollectorResponseBodyCollector setCollectorId(String collectorId) {
            this.collectorId = collectorId;
            return this;
        }
        public String getCollectorId() {
            return this.collectorId;
        }

        public GetManagedCollectorResponseBodyCollector setCollectorVersion(String collectorVersion) {
            this.collectorVersion = collectorVersion;
            return this;
        }
        public String getCollectorVersion() {
            return this.collectorVersion;
        }

        public GetManagedCollectorResponseBodyCollector setConfigYaml(String configYaml) {
            this.configYaml = configYaml;
            return this;
        }
        public String getConfigYaml() {
            return this.configYaml;
        }

        public GetManagedCollectorResponseBodyCollector setEndpoint(GetManagedCollectorResponseBodyCollectorEndpoint endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public GetManagedCollectorResponseBodyCollectorEndpoint getEndpoint() {
            return this.endpoint;
        }

        public GetManagedCollectorResponseBodyCollector setLastChange(GetManagedCollectorResponseBodyCollectorLastChange lastChange) {
            this.lastChange = lastChange;
            return this;
        }
        public GetManagedCollectorResponseBodyCollectorLastChange getLastChange() {
            return this.lastChange;
        }

        public GetManagedCollectorResponseBodyCollector setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetManagedCollectorResponseBodyCollector setNetwork(GetManagedCollectorResponseBodyCollectorNetwork network) {
            this.network = network;
            return this;
        }
        public GetManagedCollectorResponseBodyCollectorNetwork getNetwork() {
            return this.network;
        }

        public GetManagedCollectorResponseBodyCollector setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetManagedCollectorResponseBodyCollector setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

        public GetManagedCollectorResponseBodyCollector setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetManagedCollectorResponseBodyCollector setTelemetry(GetManagedCollectorResponseBodyCollectorTelemetry telemetry) {
            this.telemetry = telemetry;
            return this;
        }
        public GetManagedCollectorResponseBodyCollectorTelemetry getTelemetry() {
            return this.telemetry;
        }

        public GetManagedCollectorResponseBodyCollector setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

        public GetManagedCollectorResponseBodyCollector setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

}
