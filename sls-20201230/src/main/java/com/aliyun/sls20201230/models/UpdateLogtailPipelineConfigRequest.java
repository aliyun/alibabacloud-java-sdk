// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class UpdateLogtailPipelineConfigRequest extends TeaModel {
    /**
     * <p>The list of aggregator plugins.</p>
     * <blockquote>
     * <p>Notice: Valid only when extended processing plugins are used. A maximum of one aggregator plugin is allowed.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[
     *     {
     *       &quot;type&quot;: &quot;aggregator_context&quot;
     *     }
     * ]</p>
     */
    @NameInMap("aggregators")
    public java.util.List<java.util.Map<String, ?>> aggregators;

    /**
     * <p>The name of the configuration.</p>
     * <blockquote>
     * <p>Notice: Must be consistent with the outer configName parameter.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-config</p>
     */
    @NameInMap("configName")
    public String configName;

    /**
     * <p>The list of output plugins.</p>
     * <blockquote>
     * <p>Notice: Currently, only one Simple Log Service output plugin is allowed.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     */
    @NameInMap("flushers")
    public java.util.List<java.util.Map<String, ?>> flushers;

    /**
     * <p>The global configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;topicType&quot;: &quot;filepath&quot;,
     *     &quot;topicFormat&quot;: &quot;/var/log/(.*).log&quot;,
     *     &quot;enableTimestampNanosecond&quot;: false
     *   }</p>
     */
    @NameInMap("global")
    public java.util.Map<String, ?> global;

    /**
     * <p>The list of input plugins.</p>
     * <blockquote>
     * <p>Notice: Currently, only one input plugin can be configured.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     */
    @NameInMap("inputs")
    public java.util.List<java.util.Map<String, ?>> inputs;

    /**
     * <p>The log sample. Multiple logs are supported.</p>
     * 
     * <strong>example:</strong>
     * <p>2022-06-14 11:13:29.796 | DEBUG    | <strong>main</strong>:<module>:1 - hello world</p>
     */
    @NameInMap("logSample")
    public String logSample;

    /**
     * <p>The list of processing plugins.</p>
     * <blockquote>
     * <p>Processing plugins are divided into native processing plugins and extended processing plugins. For more information, refer to <a href="https://help.aliyun.com/document_detail/64957.html">Processing plugins</a>.</p>
     * </blockquote>
     * <blockquote>
     * <p>Notice: </p>
     * </blockquote>
     * <blockquote>
     * <ul>
     * <li>Native plugins can only be used to collect text logs.</li>
     * <li>Adding native plugins and extended plugins at the same time is not supported.</li>
     * <li>When using native plugins, the following requirements must be met:<ul>
     * <li>The first processing plugin must be a regex parsing plugin, delimiter mode parsing plugin, JSON parsing plugin, NGINX mode parsing plugin, Apache mode parsing plugin, or IIS mode parsing plugin.</li>
     * <li>Only one time parsing plugin, one filtering plugin, and multiple desensitization plugins are allowed after the first processing plugin.</li>
     * </ul>
     * </li>
     * </ul>
     * </blockquote>
     */
    @NameInMap("processors")
    public java.util.List<java.util.Map<String, ?>> processors;

    /**
     * <p>The task configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;taskId&quot;:&quot;xxxxxxxxx&quot;}</p>
     */
    @NameInMap("task")
    public java.util.Map<String, ?> task;

    public static UpdateLogtailPipelineConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateLogtailPipelineConfigRequest self = new UpdateLogtailPipelineConfigRequest();
        return TeaModel.build(map, self);
    }

    public UpdateLogtailPipelineConfigRequest setAggregators(java.util.List<java.util.Map<String, ?>> aggregators) {
        this.aggregators = aggregators;
        return this;
    }
    public java.util.List<java.util.Map<String, ?>> getAggregators() {
        return this.aggregators;
    }

    public UpdateLogtailPipelineConfigRequest setConfigName(String configName) {
        this.configName = configName;
        return this;
    }
    public String getConfigName() {
        return this.configName;
    }

    public UpdateLogtailPipelineConfigRequest setFlushers(java.util.List<java.util.Map<String, ?>> flushers) {
        this.flushers = flushers;
        return this;
    }
    public java.util.List<java.util.Map<String, ?>> getFlushers() {
        return this.flushers;
    }

    public UpdateLogtailPipelineConfigRequest setGlobal(java.util.Map<String, ?> global) {
        this.global = global;
        return this;
    }
    public java.util.Map<String, ?> getGlobal() {
        return this.global;
    }

    public UpdateLogtailPipelineConfigRequest setInputs(java.util.List<java.util.Map<String, ?>> inputs) {
        this.inputs = inputs;
        return this;
    }
    public java.util.List<java.util.Map<String, ?>> getInputs() {
        return this.inputs;
    }

    public UpdateLogtailPipelineConfigRequest setLogSample(String logSample) {
        this.logSample = logSample;
        return this;
    }
    public String getLogSample() {
        return this.logSample;
    }

    public UpdateLogtailPipelineConfigRequest setProcessors(java.util.List<java.util.Map<String, ?>> processors) {
        this.processors = processors;
        return this;
    }
    public java.util.List<java.util.Map<String, ?>> getProcessors() {
        return this.processors;
    }

    public UpdateLogtailPipelineConfigRequest setTask(java.util.Map<String, ?> task) {
        this.task = task;
        return this;
    }
    public java.util.Map<String, ?> getTask() {
        return this.task;
    }

}
