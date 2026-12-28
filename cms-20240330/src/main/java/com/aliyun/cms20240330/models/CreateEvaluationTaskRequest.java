// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateEvaluationTaskRequest extends TeaModel {
    /**
     * <p>The source channel of the evaluation task.</p>
     * 
     * <strong>example:</strong>
     * <p>console</p>
     */
    @NameInMap("channel")
    public String channel;

    /**
     * <p>The configuration items of the evaluation task, passed as key-value pairs. The value of a configuration item is a string. In the example, <code>dataScope</code> indicates the level of trace evaluation.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;dataScope&quot;:&quot;trace&quot;}</p>
     */
    @NameInMap("config")
    public java.util.Map<String, String> config;

    /**
     * <p>Filters the data to be evaluated to limit the scope of data involved in the current evaluation. Trace evaluation can be filtered by service name. The example is represented as a JSON string.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;query&quot;:&quot;serviceName=&quot;checkout-service&quot;&quot;,&quot;maxRecords&quot;:10,&quot;samplingRate&quot;:100}</p>
     */
    @NameInMap("dataFilter")
    public String dataFilter;

    /**
     * <p>The type of data to be evaluated. <code>trace</code> indicates application trace data.</p>
     * 
     * <strong>example:</strong>
     * <p>trace</p>
     */
    @NameInMap("dataType")
    public String dataType;

    /**
     * <p>The description of the evaluation task, which can be used to record the evaluation purpose.</p>
     * 
     * <strong>example:</strong>
     * <p>Evaluate the response quality of customer service Q&amp;A</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The list of evaluators to execute the current evaluation. Each element configures one evaluator.</p>
     */
    @NameInMap("evaluators")
    public java.util.List<Evaluator> evaluators;

    /**
     * <p>The run strategies of the evaluation task, used to configure when to evaluate the selected data. Continuous evaluation processes new data at configured intervals. The example is represented as a JSON string.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;continuous&quot;:{&quot;enabled&quot;:true,&quot;intervalUnit&quot;:&quot;HOUR&quot;,&quot;intervalValue&quot;:1,&quot;dataDelayMinutes&quot;:5}}</p>
     */
    @NameInMap("runStrategies")
    public String runStrategies;

    /**
     * <p>The tags of the evaluation task, passed as key-value pairs with string values. For example, you can use the key <code>env</code> and the value <code>dev</code> to indicate the development environment.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;env&quot;:&quot;dev&quot;}</p>
     */
    @NameInMap("tags")
    public java.util.Map<String, String> tags;

    /**
     * <p>The execution mode adopted by the evaluation task.</p>
     * 
     * <strong>example:</strong>
     * <p>batch</p>
     */
    @NameInMap("taskMode")
    public String taskMode;

    /**
     * <p>The name of the evaluation task, used to identify the task in the task list.</p>
     * 
     * <strong>example:</strong>
     * <p>support-qa-quality</p>
     */
    @NameInMap("taskName")
    public String taskName;

    public static CreateEvaluationTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateEvaluationTaskRequest self = new CreateEvaluationTaskRequest();
        return TeaModel.build(map, self);
    }

    public CreateEvaluationTaskRequest setChannel(String channel) {
        this.channel = channel;
        return this;
    }
    public String getChannel() {
        return this.channel;
    }

    public CreateEvaluationTaskRequest setConfig(java.util.Map<String, String> config) {
        this.config = config;
        return this;
    }
    public java.util.Map<String, String> getConfig() {
        return this.config;
    }

    public CreateEvaluationTaskRequest setDataFilter(String dataFilter) {
        this.dataFilter = dataFilter;
        return this;
    }
    public String getDataFilter() {
        return this.dataFilter;
    }

    public CreateEvaluationTaskRequest setDataType(String dataType) {
        this.dataType = dataType;
        return this;
    }
    public String getDataType() {
        return this.dataType;
    }

    public CreateEvaluationTaskRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateEvaluationTaskRequest setEvaluators(java.util.List<Evaluator> evaluators) {
        this.evaluators = evaluators;
        return this;
    }
    public java.util.List<Evaluator> getEvaluators() {
        return this.evaluators;
    }

    public CreateEvaluationTaskRequest setRunStrategies(String runStrategies) {
        this.runStrategies = runStrategies;
        return this;
    }
    public String getRunStrategies() {
        return this.runStrategies;
    }

    public CreateEvaluationTaskRequest setTags(java.util.Map<String, String> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.Map<String, String> getTags() {
        return this.tags;
    }

    public CreateEvaluationTaskRequest setTaskMode(String taskMode) {
        this.taskMode = taskMode;
        return this;
    }
    public String getTaskMode() {
        return this.taskMode;
    }

    public CreateEvaluationTaskRequest setTaskName(String taskName) {
        this.taskName = taskName;
        return this;
    }
    public String getTaskName() {
        return this.taskName;
    }

}
