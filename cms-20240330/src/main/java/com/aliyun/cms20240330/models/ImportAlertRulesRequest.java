// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ImportAlertRulesRequest extends TeaModel {
    /**
     * <p>The text of the alert rules to be imported. When format is set to json, pass the JSON array text of rules in the CloudMonitor 2.0 export format. When format is set to prometheusYaml, pass the PrometheusRule YAML text to import the alert rules within it.</p>
     * 
     * <strong>example:</strong>
     * <p>metadata:
     *   name: test-rule-set
     * spec:
     *   groups:
     *     - name: node-alerts
     *       interval: 2m
     *       rules:
     *         - alert: HighCpuUsage
     *           expr: node_cpu_usage &gt; 90
     *           for: 5m
     *           labels:
     *             severity: critical</p>
     */
    @NameInMap("body")
    public String body;

    /**
     * <p>The format of the import rules text. json indicates a CloudMonitor 2.0 rule JSON array, and prometheusYaml indicates PrometheusRule YAML. Default value: json.</p>
     * 
     * <strong>example:</strong>
     * <p>prometheusYaml</p>
     */
    @NameInMap("format")
    public String format;

    /**
     * <p>The processing method for alert rules with the same name in the destination workspace. The default value append creates new rules and allows duplicate names. When sync is used, a new rule is created if no rule with the same name exists. If only one rule with the same name exists, it is overwritten and the original notification configuration is retained. If multiple rules with the same name exist, the import is skipped and a prompt is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>append</p>
     */
    @NameInMap("importMode")
    public String importMode;

    /**
     * <p>The common configuration JSON text used only when format is set to prometheusYaml. All imported rules share this configuration. datasource specifies the Prometheus data source, where type is PROMETHEUS_DS and instanceId is the instance ID. bizSource specifies the business source of the rules.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;datasource&quot;:{&quot;type&quot;:&quot;PROMETHEUS_DS&quot;,&quot;instanceId&quot;:&quot;prom-demo&quot;,&quot;regionId&quot;:&quot;cn-hangzhou&quot;},&quot;bizSource&quot;:&quot;managed_service_for_prometheus&quot;}</p>
     */
    @NameInMap("ruleConfig")
    public String ruleConfig;

    /**
     * <p>The identifier of the destination workspace. If omitted, the default workspace of the current account in the requested region is used.</p>
     * 
     * <strong>example:</strong>
     * <p>default-cms-1234567890123456-cn-hangzhou</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static ImportAlertRulesRequest build(java.util.Map<String, ?> map) throws Exception {
        ImportAlertRulesRequest self = new ImportAlertRulesRequest();
        return TeaModel.build(map, self);
    }

    public ImportAlertRulesRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

    public ImportAlertRulesRequest setFormat(String format) {
        this.format = format;
        return this;
    }
    public String getFormat() {
        return this.format;
    }

    public ImportAlertRulesRequest setImportMode(String importMode) {
        this.importMode = importMode;
        return this;
    }
    public String getImportMode() {
        return this.importMode;
    }

    public ImportAlertRulesRequest setRuleConfig(String ruleConfig) {
        this.ruleConfig = ruleConfig;
        return this;
    }
    public String getRuleConfig() {
        return this.ruleConfig;
    }

    public ImportAlertRulesRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
