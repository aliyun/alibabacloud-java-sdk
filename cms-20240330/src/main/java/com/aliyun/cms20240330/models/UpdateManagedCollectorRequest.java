// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateManagedCollectorRequest extends TeaModel {
    /**
     * <p>幂等令牌，非预检的创建和修改请求须提供。长度为 1 至 64 个可见 ASCII 字符；同一请求重试时沿用原值，不同配置变更使用新值。</p>
     * 
     * <strong>example:</strong>
     * <p>collector-create-20261210-001</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    /**
     * <p>Collector 开源版本号。可选值由当前地域的 ListManagedCollectorRuntimeVersions 返回；切换版本时同时提交与目标版本匹配的完整 configYaml。</p>
     * 
     * <strong>example:</strong>
     * <p>0.165.0</p>
     */
    @NameInMap("collectorVersion")
    public String collectorVersion;

    /**
     * <p>该版本 Collector 使用的完整原生 YAML 字符串，UTF-8 编码不超过 256 KiB。OTLP receiver 协议须与选定的 protocols 一致；Trace pipeline 可引用平台注入的 otlp_grpc/arms exporter。</p>
     * 
     * <strong>example:</strong>
     * <p>receivers:\n  otlp:\n    protocols:\n      grpc: {}\n      http: {}\nprocessors:\n  batch: {}\nservice:\n  pipelines:\n    traces:\n      receivers: [otlp]\n      processors: [batch]\n      exporters: [otlp_grpc/arms]\n</p>
     */
    @NameInMap("configYaml")
    public String configYaml;

    /**
     * <p>是否仅执行管控预检。true 只返回预检结果，不创建或更新实例；false 受理实际变更，默认 false。</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("dryRun")
    public Boolean dryRun;

    /**
     * <p>并发校验的实例修订号。先调用 GetManagedCollector 取得 collector.revision，再将该值原样传入；修订不匹配时本次修改不会受理。</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("expectedVersion")
    public Long expectedVersion;

    /**
     * <p>已开启的 OTLP 接收协议集合，可包含 grpc 和 http，分别对应 4317、4318 端口。</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;grpc&quot;, &quot;http&quot;]</p>
     */
    @NameInMap("protocols")
    public java.util.List<String> protocols;

    /**
     * <p>是否恢复上一版运行配置。true 时不与 collectorVersion、configYaml、protocols 或 tlsSecretRef 的新值同时提交；默认 false。</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("restorePrevious")
    public Boolean restorePrevious;

    /**
     * <p>Collector 自监控日志和指标向客户 SLS Project 投递的配置或结果。</p>
     */
    @NameInMap("telemetry")
    public UpdateManagedCollectorRequestTelemetry telemetry;

    /**
     * <p>已授权的 OTLP 接收端双向 TLS 凭证引用名称。使用平台可解析的引用，不在本参数中提交证书或私钥正文。</p>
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
         * <p>是否向指定客户 SLS Project 投递 Collector 自监控日志和指标。true 表示开启，false 表示关闭。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>客户自监控日志和指标的目标 SLS Project 名称。开启投递时使用当前账号下已存在、已授权的 Project。</p>
         * 
         * <strong>example:</strong>
         * <p>collector-telemetry-example</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>自监控目标 SLS Project 所在的地域 ID；应与指定 Project 的实际地域一致。</p>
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
