// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateManagedCollectorRequest extends TeaModel {
    /**
     * <p>The idempotency token, which is required for create and update requests that are not dry runs. The token must be 1 to 64 printable ASCII characters in length. Use the original value when you retry the same request, and use a new value for different configuration changes.</p>
     * 
     * <strong>example:</strong>
     * <p>collector-create-20261210-001</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    /**
     * <p>The open-source version number of the Collector. Valid values are returned by ListManagedCollectorRuntimeVersions in the current region. When you switch versions, submit the complete configYaml that matches the target version at the same time.</p>
     * 
     * <strong>example:</strong>
     * <p>0.165.0</p>
     */
    @NameInMap("collectorVersion")
    public String collectorVersion;

    /**
     * <p>The complete native YAML string used by this version of the Collector. The UTF-8 encoded string cannot exceed 256 KiB. The OTLP receiver protocols must be consistent with the selected protocols. The trace pipeline can reference the platform-injected otlp_grpc or arms exporter.</p>
     * 
     * <strong>example:</strong>
     * <p>receivers:\n  otlp:\n    protocols:\n      grpc: {}\n      http: {}\nprocessors:\n  batch: {}\nservice:\n  pipelines:\n    traces:\n      receivers: [otlp]\n      processors: [batch]\n      exporters: [otlp_grpc/arms]\n</p>
     */
    @NameInMap("configYaml")
    public String configYaml;

    /**
     * <p>Specifies whether to perform only a control plane dry run. If you set this parameter to true, only the dry run result is returned, and no instance is created or updated. If you set this parameter to false, the actual changes are processed. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("dryRun")
    public Boolean dryRun;

    /**
     * <p>The instance revision number for concurrency validation. Call GetManagedCollector to obtain the collector.revision value and pass it as is. The update request is rejected if the revision does not match.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("expectedVersion")
    public Long expectedVersion;

    /**
     * <p>The set of enabled OTLP receiver protocols. The set can include grpc and http, which correspond to ports 4317 and 4318, respectively.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;grpc&quot;, &quot;http&quot;]</p>
     */
    @NameInMap("protocols")
    public java.util.List<String> protocols;

    /**
     * <p>Specifies whether to restore the previous running configuration. If you set this parameter to true, do not submit new values for collectorVersion, configYaml, protocols, or tlsSecretRef at the same time. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("restorePrevious")
    public Boolean restorePrevious;

    /**
     * <p>The configuration or result of delivering Collector self-monitoring logs and metrics to a customer Simple Log Service (SLS) project.</p>
     */
    @NameInMap("telemetry")
    public UpdateManagedCollectorRequestTelemetry telemetry;

    /**
     * <p>The reference name of the authorized mutual TLS credentials for the OTLP receiver. Use a reference that can be resolved by the platform. Do not submit the certificate or private key content in this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>collector-tls</p>
     */
    @NameInMap("tlsSecretRef")
    public String tlsSecretRef;

    public static UpdateManagedCollectorRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateManagedCollectorRequest self = new UpdateManagedCollectorRequest();
        return TeaModel.build(map, self);
    }

    public UpdateManagedCollectorRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public UpdateManagedCollectorRequest setCollectorVersion(String collectorVersion) {
        this.collectorVersion = collectorVersion;
        return this;
    }
    public String getCollectorVersion() {
        return this.collectorVersion;
    }

    public UpdateManagedCollectorRequest setConfigYaml(String configYaml) {
        this.configYaml = configYaml;
        return this;
    }
    public String getConfigYaml() {
        return this.configYaml;
    }

    public UpdateManagedCollectorRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public UpdateManagedCollectorRequest setExpectedVersion(Long expectedVersion) {
        this.expectedVersion = expectedVersion;
        return this;
    }
    public Long getExpectedVersion() {
        return this.expectedVersion;
    }

    public UpdateManagedCollectorRequest setProtocols(java.util.List<String> protocols) {
        this.protocols = protocols;
        return this;
    }
    public java.util.List<String> getProtocols() {
        return this.protocols;
    }

    public UpdateManagedCollectorRequest setRestorePrevious(Boolean restorePrevious) {
        this.restorePrevious = restorePrevious;
        return this;
    }
    public Boolean getRestorePrevious() {
        return this.restorePrevious;
    }

    public UpdateManagedCollectorRequest setTelemetry(UpdateManagedCollectorRequestTelemetry telemetry) {
        this.telemetry = telemetry;
        return this;
    }
    public UpdateManagedCollectorRequestTelemetry getTelemetry() {
        return this.telemetry;
    }

    public UpdateManagedCollectorRequest setTlsSecretRef(String tlsSecretRef) {
        this.tlsSecretRef = tlsSecretRef;
        return this;
    }
    public String getTlsSecretRef() {
        return this.tlsSecretRef;
    }

    public static class UpdateManagedCollectorRequestTelemetry extends TeaModel {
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
         * <p>The region ID of the destination SLS project for self-monitoring. This value must be consistent with the actual region of the specified project.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("regionId")
        public String regionId;

        public static UpdateManagedCollectorRequestTelemetry build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedCollectorRequestTelemetry self = new UpdateManagedCollectorRequestTelemetry();
            return TeaModel.build(map, self);
        }

        public UpdateManagedCollectorRequestTelemetry setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public UpdateManagedCollectorRequestTelemetry setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public UpdateManagedCollectorRequestTelemetry setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

    }

}
