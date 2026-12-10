// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListManagedCollectorsResponseBody extends TeaModel {
    /**
     * <p>The query results on the current page. To query the next page, use the nextToken value in the response.</p>
     */
    @NameInMap("items")
    public java.util.List<ListManagedCollectorsResponseBodyItems> items;

    /**
     * <p>The actual page size used. If omitted or set to 0, the default value 20 is used. The maximum value is 100.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Do not specify this parameter in the first request. For subsequent requests, use the nextToken value returned from the previous response. Make sure that the account, region, workspace, and filter conditions remain the same. An empty response indicates that no more pages exist. The example only demonstrates the encoding format. Do not manually construct the token for actual requests.</p>
     * 
     * <strong>example:</strong>
     * <p>MDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDptYy0wMTIzNDU2Nzg5YWJjZGVmMDEyMzQ1Njc4OWFiY2RlZg</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The unique identifier of the request. This ID is used to locate server-side requests and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListManagedCollectorsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListManagedCollectorsResponseBody self = new ListManagedCollectorsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListManagedCollectorsResponseBody setItems(java.util.List<ListManagedCollectorsResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListManagedCollectorsResponseBodyItems> getItems() {
        return this.items;
    }

    public ListManagedCollectorsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListManagedCollectorsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListManagedCollectorsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListManagedCollectorsResponseBodyItemsEndpoint extends TeaModel {
        /**
         * <p>The private OTLP access address of the instance, which can be a private IP address or a domain name. The client uses this value and the protocol ports in ports to establish a connection. The actual address is subject to the value returned by the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.1.10</p>
         */
        @NameInMap("host")
        public String host;

        /**
         * <p>The mapping from enabled OTLP protocols to TCP port numbers. The grpc protocol corresponds to port 4317, and the http protocol corresponds to port 4318.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;grpc&quot;:4317,&quot;http&quot;:4318}</p>
         */
        @NameInMap("ports")
        public java.util.Map<String, Long> ports;

        /**
         * <p>The server name used by the client to validate the TLS certificate of the receiver. This is used in conjunction with the private access address.</p>
         * 
         * <strong>example:</strong>
         * <p>collector.example.com</p>
         */
        @NameInMap("tlsServerName")
        public String tlsServerName;

        public static ListManagedCollectorsResponseBodyItemsEndpoint build(java.util.Map<String, ?> map) throws Exception {
            ListManagedCollectorsResponseBodyItemsEndpoint self = new ListManagedCollectorsResponseBodyItemsEndpoint();
            return TeaModel.build(map, self);
        }

        public ListManagedCollectorsResponseBodyItemsEndpoint setHost(String host) {
            this.host = host;
            return this;
        }
        public String getHost() {
            return this.host;
        }

        public ListManagedCollectorsResponseBodyItemsEndpoint setPorts(java.util.Map<String, Long> ports) {
            this.ports = ports;
            return this;
        }
        public java.util.Map<String, Long> getPorts() {
            return this.ports;
        }

        public ListManagedCollectorsResponseBodyItemsEndpoint setTlsServerName(String tlsServerName) {
            this.tlsServerName = tlsServerName;
            return this;
        }
        public String getTlsServerName() {
            return this.tlsServerName;
        }

    }

    public static class ListManagedCollectorsResponseBodyItemsLastChange extends TeaModel {
        /**
         * <p>The reason for the result or the desensitized diagnostic information. This field can be empty if no diagnostic reason is available.</p>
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
         * <p>The instance revision number, which indicates the revision of instance changes accepted by the control plane. When updating the instance, pass the current value obtained from a query to expectedVersion.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("revision")
        public Long revision;

        public static ListManagedCollectorsResponseBodyItemsLastChange build(java.util.Map<String, ?> map) throws Exception {
            ListManagedCollectorsResponseBodyItemsLastChange self = new ListManagedCollectorsResponseBodyItemsLastChange();
            return TeaModel.build(map, self);
        }

        public ListManagedCollectorsResponseBodyItemsLastChange setReason(String reason) {
            this.reason = reason;
            return this;
        }
        public String getReason() {
            return this.reason;
        }

        public ListManagedCollectorsResponseBodyItemsLastChange setResult(String result) {
            this.result = result;
            return this;
        }
        public String getResult() {
            return this.result;
        }

        public ListManagedCollectorsResponseBodyItemsLastChange setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

    }

    public static class ListManagedCollectorsResponseBodyItemsNetwork extends TeaModel {
        /**
         * <p>The set of enabled OTLP receiving protocols. Valid values include grpc and http, which correspond to ports 4317 and 4318, respectively.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;grpc&quot;, &quot;http&quot;]</p>
         */
        @NameInMap("protocols")
        public java.util.List<String> protocols;

        /**
         * <p>The resource profile for running the Collector. Currently, only standard is supported. If omitted, the platform standard profile is used.</p>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        @NameInMap("resourceProfile")
        public String resourceProfile;

        /**
         * <p>The ID of the security group in the customer VPC. It must belong to the specified vpcId and have appropriate network rules configured based on the receiving protocols and access sources.</p>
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
         * <p>The ID of the vSwitch in the customer VPC. This vSwitch is used to allocate network interface addresses for accessing the customer network. It must belong to the specified vpcId.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-uf6abcdefghijklmnopqr</p>
         */
        @NameInMap("vSwitchId")
        public String vSwitchId;

        /**
         * <p>The ID of the virtual private cloud (VPC). The VPC must be the same as the VPC to which the vSwitch and security group belong, and the region must be the same as the region of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-uf6abcdefghijklmnopqr</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        public static ListManagedCollectorsResponseBodyItemsNetwork build(java.util.Map<String, ?> map) throws Exception {
            ListManagedCollectorsResponseBodyItemsNetwork self = new ListManagedCollectorsResponseBodyItemsNetwork();
            return TeaModel.build(map, self);
        }

        public ListManagedCollectorsResponseBodyItemsNetwork setProtocols(java.util.List<String> protocols) {
            this.protocols = protocols;
            return this;
        }
        public java.util.List<String> getProtocols() {
            return this.protocols;
        }

        public ListManagedCollectorsResponseBodyItemsNetwork setResourceProfile(String resourceProfile) {
            this.resourceProfile = resourceProfile;
            return this;
        }
        public String getResourceProfile() {
            return this.resourceProfile;
        }

        public ListManagedCollectorsResponseBodyItemsNetwork setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public ListManagedCollectorsResponseBodyItemsNetwork setTlsSecretRef(String tlsSecretRef) {
            this.tlsSecretRef = tlsSecretRef;
            return this;
        }
        public String getTlsSecretRef() {
            return this.tlsSecretRef;
        }

        public ListManagedCollectorsResponseBodyItemsNetwork setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public ListManagedCollectorsResponseBodyItemsNetwork setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class ListManagedCollectorsResponseBodyItemsTelemetryLogs extends TeaModel {
        /**
         * <p>The self-monitoring delivery status. Valid values: Disabled, Pending, Active, and Failed. The time of the latest successful delivery is separately indicated by lastDeliveredAt.</p>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        @NameInMap("deliveryStatus")
        public String deliveryStatus;

        /**
         * <p>The time when data was last successfully delivered, in UTC ISO 8601 format, such as 2026-12-10T02:00:00Z. This field can be empty if no successful delivery has been observed.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-10T02:00:00Z</p>
         */
        @NameInMap("lastDeliveredAt")
        public String lastDeliveredAt;

        /**
         * <p>The desensitized reason why self-monitoring delivery has not succeeded or failed. This field can be empty during normal delivery.</p>
         * 
         * <strong>example:</strong>
         * <p>WaitingForLogSample</p>
         */
        @NameInMap("reason")
        public String reason;

        /**
         * <p>The name of the target store maintained by the platform in the specified customer project. The store is a Logstore for logs and a MetricStore for metrics. The actual value returned prevails.</p>
         * 
         * <strong>example:</strong>
         * <p>managed-collector-logs-0123456789abcdef</p>
         */
        @NameInMap("store")
        public String store;

        public static ListManagedCollectorsResponseBodyItemsTelemetryLogs build(java.util.Map<String, ?> map) throws Exception {
            ListManagedCollectorsResponseBodyItemsTelemetryLogs self = new ListManagedCollectorsResponseBodyItemsTelemetryLogs();
            return TeaModel.build(map, self);
        }

        public ListManagedCollectorsResponseBodyItemsTelemetryLogs setDeliveryStatus(String deliveryStatus) {
            this.deliveryStatus = deliveryStatus;
            return this;
        }
        public String getDeliveryStatus() {
            return this.deliveryStatus;
        }

        public ListManagedCollectorsResponseBodyItemsTelemetryLogs setLastDeliveredAt(String lastDeliveredAt) {
            this.lastDeliveredAt = lastDeliveredAt;
            return this;
        }
        public String getLastDeliveredAt() {
            return this.lastDeliveredAt;
        }

        public ListManagedCollectorsResponseBodyItemsTelemetryLogs setReason(String reason) {
            this.reason = reason;
            return this;
        }
        public String getReason() {
            return this.reason;
        }

        public ListManagedCollectorsResponseBodyItemsTelemetryLogs setStore(String store) {
            this.store = store;
            return this;
        }
        public String getStore() {
            return this.store;
        }

    }

    public static class ListManagedCollectorsResponseBodyItemsTelemetryMetrics extends TeaModel {
        /**
         * <p>The self-monitoring delivery status. Valid values: Disabled, Pending, Active, and Failed. The time of the latest successful delivery is separately indicated by lastDeliveredAt.</p>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        @NameInMap("deliveryStatus")
        public String deliveryStatus;

        /**
         * <p>The time when data was last successfully delivered, in UTC ISO 8601 format, such as 2026-12-10T02:00:00Z. This field can be empty if no successful delivery has been observed.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-10T02:00:00Z</p>
         */
        @NameInMap("lastDeliveredAt")
        public String lastDeliveredAt;

        /**
         * <p>The desensitized reason why self-monitoring delivery has not succeeded or failed. This field can be empty during normal delivery.</p>
         * 
         * <strong>example:</strong>
         * <p>WaitingForLogSample</p>
         */
        @NameInMap("reason")
        public String reason;

        /**
         * <p>The name of the target store maintained by the platform in the specified customer project. The store is a Logstore for logs and a MetricStore for metrics. The actual value returned prevails.</p>
         * 
         * <strong>example:</strong>
         * <p>managed-collector-logs-0123456789abcdef</p>
         */
        @NameInMap("store")
        public String store;

        public static ListManagedCollectorsResponseBodyItemsTelemetryMetrics build(java.util.Map<String, ?> map) throws Exception {
            ListManagedCollectorsResponseBodyItemsTelemetryMetrics self = new ListManagedCollectorsResponseBodyItemsTelemetryMetrics();
            return TeaModel.build(map, self);
        }

        public ListManagedCollectorsResponseBodyItemsTelemetryMetrics setDeliveryStatus(String deliveryStatus) {
            this.deliveryStatus = deliveryStatus;
            return this;
        }
        public String getDeliveryStatus() {
            return this.deliveryStatus;
        }

        public ListManagedCollectorsResponseBodyItemsTelemetryMetrics setLastDeliveredAt(String lastDeliveredAt) {
            this.lastDeliveredAt = lastDeliveredAt;
            return this;
        }
        public String getLastDeliveredAt() {
            return this.lastDeliveredAt;
        }

        public ListManagedCollectorsResponseBodyItemsTelemetryMetrics setReason(String reason) {
            this.reason = reason;
            return this;
        }
        public String getReason() {
            return this.reason;
        }

        public ListManagedCollectorsResponseBodyItemsTelemetryMetrics setStore(String store) {
            this.store = store;
            return this;
        }
        public String getStore() {
            return this.store;
        }

    }

    public static class ListManagedCollectorsResponseBodyItemsTelemetry extends TeaModel {
        /**
         * <p>Specifies whether to deliver Collector self-monitoring logs and metrics to the specified customer SLS project. A value of true indicates that the delivery is enabled. A value of false indicates that the delivery is disabled.</p>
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
        public ListManagedCollectorsResponseBodyItemsTelemetryLogs logs;

        /**
         * <p>The target storage, status, success time, and diagnostic reason for the delivery of monitoring metrics for self-monitoring.</p>
         */
        @NameInMap("metrics")
        public ListManagedCollectorsResponseBodyItemsTelemetryMetrics metrics;

        /**
         * <p>The name of the target SLS project for customer self-monitoring logs and metrics. When delivery is enabled, use an existing and authorized project under the current account.</p>
         * 
         * <strong>example:</strong>
         * <p>collector-telemetry-example</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The region ID of the target SLS project for self-monitoring. This must match the actual region of the specified project.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("regionId")
        public String regionId;

        public static ListManagedCollectorsResponseBodyItemsTelemetry build(java.util.Map<String, ?> map) throws Exception {
            ListManagedCollectorsResponseBodyItemsTelemetry self = new ListManagedCollectorsResponseBodyItemsTelemetry();
            return TeaModel.build(map, self);
        }

        public ListManagedCollectorsResponseBodyItemsTelemetry setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public ListManagedCollectorsResponseBodyItemsTelemetry setLogs(ListManagedCollectorsResponseBodyItemsTelemetryLogs logs) {
            this.logs = logs;
            return this;
        }
        public ListManagedCollectorsResponseBodyItemsTelemetryLogs getLogs() {
            return this.logs;
        }

        public ListManagedCollectorsResponseBodyItemsTelemetry setMetrics(ListManagedCollectorsResponseBodyItemsTelemetryMetrics metrics) {
            this.metrics = metrics;
            return this;
        }
        public ListManagedCollectorsResponseBodyItemsTelemetryMetrics getMetrics() {
            return this.metrics;
        }

        public ListManagedCollectorsResponseBodyItemsTelemetry setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public ListManagedCollectorsResponseBodyItemsTelemetry setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

    }

    public static class ListManagedCollectorsResponseBodyItems extends TeaModel {
        /**
         * <p>Indicates whether the current active configuration references and enables the platform ARMS trace exporter. A value of true indicates that the exporter is enabled. A value of false indicates that the exporter is disabled. This value does not indicate whether the target workspace has successfully received and stored the data.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("armsExportEnabled")
        public Boolean armsExportEnabled;

        /**
         * <p>The identity of the managed Collector instance. This value is returned by the create operation. Use the same instance identity for query, update, and delete operations.</p>
         * 
         * <strong>example:</strong>
         * <p>mc-0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("collectorId")
        public String collectorId;

        /**
         * <p>The open-source version number of the Collector. Valid values are returned by the ListManagedCollectorRuntimeVersions operation in the current region. When switching versions, submit the complete configYaml that matches the target version at the same time.</p>
         * 
         * <strong>example:</strong>
         * <p>0.165.0</p>
         */
        @NameInMap("collectorVersion")
        public String collectorVersion;

        /**
         * <p>The active native YAML configuration provided by the customer. This is returned only by the GetManagedCollector operation when includeConfig is set to true and an active configuration exists. List queries do not return the configuration content.</p>
         * 
         * <strong>example:</strong>
         * <p>receivers:\n  otlp:\n    protocols:\n      grpc: {}\n      http: {}\nprocessors:\n  batch: {}\nservice:\n  pipelines:\n    traces:\n      receivers: [otlp]\n      processors: [batch]\n      exporters: [otlp_grpc/arms]\n</p>
         */
        @NameInMap("configYaml")
        public String configYaml;

        /**
         * <p>The private access address, protocol ports, and TLS server name provided by the instance to the customer VPC.</p>
         */
        @NameInMap("endpoint")
        public ListManagedCollectorsResponseBodyItemsEndpoint endpoint;

        /**
         * <p>The accepted revision, processing result, and desensitized reason for the latest runtime configuration change.</p>
         */
        @NameInMap("lastChange")
        public ListManagedCollectorsResponseBodyItemsLastChange lastChange;

        /**
         * <p>The name of the managed Collector instance.</p>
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
        public ListManagedCollectorsResponseBodyItemsNetwork network;

        /**
         * <p>The Alibaba Cloud region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The instance revision number, which indicates the revision of instance changes accepted by the control plane. When updating the instance, pass the current value obtained from a query to expectedVersion.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("revision")
        public Long revision;

        /**
         * <p>Instance status of the instance. Valid values: Creating, Running, Updating, Failed, Deleting, and Deleted. Instance status after an operation is accepted does not indicate that the asynchronous deployment or cleanup is complete.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The configuration or result of delivering Collector self-monitoring logs and metrics to the customer Simple Log Service (SLS) project.</p>
         */
        @NameInMap("telemetry")
        public ListManagedCollectorsResponseBodyItemsTelemetry telemetry;

        /**
         * <p>The ID of the virtual private cloud (VPC). The VPC must be the same as the VPC to which the vSwitch and security group belong, and the region must be the same as the region of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-uf6abcdefghijklmnopqr</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        /**
         * <p>The name of the workspace. The workspace must exist in the current account and the requested region. To use the default workspace, set this parameter to default.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static ListManagedCollectorsResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListManagedCollectorsResponseBodyItems self = new ListManagedCollectorsResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListManagedCollectorsResponseBodyItems setArmsExportEnabled(Boolean armsExportEnabled) {
            this.armsExportEnabled = armsExportEnabled;
            return this;
        }
        public Boolean getArmsExportEnabled() {
            return this.armsExportEnabled;
        }

        public ListManagedCollectorsResponseBodyItems setCollectorId(String collectorId) {
            this.collectorId = collectorId;
            return this;
        }
        public String getCollectorId() {
            return this.collectorId;
        }

        public ListManagedCollectorsResponseBodyItems setCollectorVersion(String collectorVersion) {
            this.collectorVersion = collectorVersion;
            return this;
        }
        public String getCollectorVersion() {
            return this.collectorVersion;
        }

        public ListManagedCollectorsResponseBodyItems setConfigYaml(String configYaml) {
            this.configYaml = configYaml;
            return this;
        }
        public String getConfigYaml() {
            return this.configYaml;
        }

        public ListManagedCollectorsResponseBodyItems setEndpoint(ListManagedCollectorsResponseBodyItemsEndpoint endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public ListManagedCollectorsResponseBodyItemsEndpoint getEndpoint() {
            return this.endpoint;
        }

        public ListManagedCollectorsResponseBodyItems setLastChange(ListManagedCollectorsResponseBodyItemsLastChange lastChange) {
            this.lastChange = lastChange;
            return this;
        }
        public ListManagedCollectorsResponseBodyItemsLastChange getLastChange() {
            return this.lastChange;
        }

        public ListManagedCollectorsResponseBodyItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListManagedCollectorsResponseBodyItems setNetwork(ListManagedCollectorsResponseBodyItemsNetwork network) {
            this.network = network;
            return this;
        }
        public ListManagedCollectorsResponseBodyItemsNetwork getNetwork() {
            return this.network;
        }

        public ListManagedCollectorsResponseBodyItems setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListManagedCollectorsResponseBodyItems setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

        public ListManagedCollectorsResponseBodyItems setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListManagedCollectorsResponseBodyItems setTelemetry(ListManagedCollectorsResponseBodyItemsTelemetry telemetry) {
            this.telemetry = telemetry;
            return this;
        }
        public ListManagedCollectorsResponseBodyItemsTelemetry getTelemetry() {
            return this.telemetry;
        }

        public ListManagedCollectorsResponseBodyItems setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

        public ListManagedCollectorsResponseBodyItems setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

}
