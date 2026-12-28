// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateEvaluationTaskRequest extends TeaModel {
    /**
     * <p>The channel identifier associated with the evaluation task, which corresponds to the channel filter field in list queries.</p>
     * 
     * <strong>example:</strong>
     * <p>console</p>
     */
    @NameInMap("channel")
    public String channel;

    /**
     * <p>The configuration items of the evaluation task. The key is the configuration item name and the value is a string. In the example, <code>dataScope</code> is set to <code>trace</code>, indicating that the entire call chain is used as the evaluation scope.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;dataScope&quot;:&quot;trace&quot;}</p>
     */
    @NameInMap("config")
    public java.util.Map<String, String> config;

    /**
     * <p>The filter conditions for the evaluation data, used to limit the scope of data included in the evaluation. Passed as a JSON string. The example filters by service name and specifies the maximum number of records and the sampling ratio.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;query&quot;:&quot;serviceName=&quot;checkout-service&quot;&quot;,&quot;maxRecords&quot;:10,&quot;samplingRate&quot;:100}</p>
     */
    @NameInMap("dataFilter")
    public String dataFilter;

    /**
     * <p>The description of the evaluation task, used to record the purpose of the task.</p>
     * 
     * <strong>example:</strong>
     * <p>Evaluate the quality of customer service Q&amp;A responses</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The list of evaluators used by the evaluation task. Each item is the configuration of an evaluator.</p>
     */
    @NameInMap("evaluators")
    public java.util.List<Evaluator> evaluators;

    /**
     * <p>The run strategies for the evaluation task, used to set the execution method of the task. Passed as a JSON string. The example performs continuous evaluation on new data every hour with a data delay of 5 minutes.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;continuous&quot;:{&quot;enabled&quot;:true,&quot;intervalUnit&quot;:&quot;HOUR&quot;,&quot;intervalValue&quot;:1,&quot;dataDelayMinutes&quot;:5}}</p>
     */
    @NameInMap("runStrategies")
    public String runStrategies;

    /**
     * <p>The status of the evaluation task. The example value <code>Terminated</code> indicates that the task is manually terminated. Confirm your intent to terminate the task before passing this value.</p>
     * 
     * <strong>example:</strong>
     * <p>Terminated</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The tags of the evaluation task. The key is the tag name and the value is a string.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;scenario&quot;:&quot;customer-support&quot;}</p>
     */
    @NameInMap("tags")
    public java.util.Map<String, String> tags;

    public static UpdateEvaluationTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateEvaluationTaskRequest self = new UpdateEvaluationTaskRequest();
        return TeaModel.build(map, self);
    }

    public UpdateEvaluationTaskRequest setChannel(String channel) {
        this.channel = channel;
        return this;
    }
    public String getChannel() {
        return this.channel;
    }

    public UpdateEvaluationTaskRequest setConfig(java.util.Map<String, String> config) {
        this.config = config;
        return this;
    }
    public java.util.Map<String, String> getConfig() {
        return this.config;
    }

    public UpdateEvaluationTaskRequest setDataFilter(String dataFilter) {
        this.dataFilter = dataFilter;
        return this;
    }
    public String getDataFilter() {
        return this.dataFilter;
    }

    public UpdateEvaluationTaskRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateEvaluationTaskRequest setEvaluators(java.util.List<Evaluator> evaluators) {
        this.evaluators = evaluators;
        return this;
    }
    public java.util.List<Evaluator> getEvaluators() {
        return this.evaluators;
    }

    public UpdateEvaluationTaskRequest setRunStrategies(String runStrategies) {
        this.runStrategies = runStrategies;
        return this;
    }
    public String getRunStrategies() {
        return this.runStrategies;
    }

    public UpdateEvaluationTaskRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public UpdateEvaluationTaskRequest setTags(java.util.Map<String, String> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.Map<String, String> getTags() {
        return this.tags;
    }

}
