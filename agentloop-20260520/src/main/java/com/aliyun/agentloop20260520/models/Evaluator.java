// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class Evaluator extends TeaModel {
    /**
     * <p>The runtime configuration of the evaluator. For inline LLM evaluators, configurations such as prompt must be included. This parameter is usually not specified when referencing an existing evaluator, unless runtime parameters such as the version need to be specified.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;version&quot;:&quot;1.0.0&quot;}</p>
     */
    @NameInMap("config")
    public java.util.Map<String, ?> config;

    /**
     * <p>The reference name of a registered evaluator. If specified, the evaluator definition is loaded based on this reference first. Both built-in and custom evaluators are supported.</p>
     * 
     * <strong>example:</strong>
     * <p>Builtin.agent_task_completion</p>
     */
    @NameInMap("evaluatorRef")
    public String evaluatorRef;

    /**
     * <p>The evaluator-level data filtering conditions. These conditions take effect together with the task-level dataFilter.query.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;query&quot;:&quot;serviceName=&quot;checkout-service&quot;&quot;}</p>
     */
    @NameInMap("filters")
    public java.util.Map<String, ?> filters;

    /**
     * <p>The name of the evaluator. This parameter is required for inline evaluators when evaluatorRef is not specified. The evaluatorRef or name must be unique within the same task.</p>
     * 
     * <strong>example:</strong>
     * <p>agent_task_completion</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The field name of the evaluation result. This parameter is required for inline evaluators. If not specified when referencing an existing evaluator, the metricName in the evaluator definition is used.</p>
     * 
     * <strong>example:</strong>
     * <p>agent_task_completion</p>
     */
    @NameInMap("resultName")
    public String resultName;

    /**
     * <p>The type of the evaluation result. This parameter is required for inline evaluators. If not specified when referencing an existing evaluator, the default value is score.</p>
     * 
     * <strong>example:</strong>
     * <p>score</p>
     */
    @NameInMap("resultType")
    public String resultType;

    /**
     * <p>The type of the evaluator. Default value: LLM. Inline CODE evaluators are not supported. For the CODE type, reference an existing evaluator by using evaluatorRef.</p>
     * 
     * <strong>example:</strong>
     * <p>AGENT</p>
     */
    @NameInMap("type")
    public String type;

    /**
     * <p>The mapping relationship of variable extraction rules, which maps evaluator variables to a portion of the evaluation data field content. This is applicable when the variable value is a small segment of the field content rather than the entire field. This parameter shares the same variable name key space with variableMapping. You can only choose one of them for the same variable. Duplicate configurations cause an error. When referencing an existing evaluator, the variable names must exist in the evaluator definition. You can call ListTraceFieldExtractionsPreview to run a test and verify the configuration before saving it.</p>
     */
    @NameInMap("variableExtractorMapping")
    public java.util.Map<String, EvaluatorVariableExtractorMappingValue> variableExtractorMapping;

    /**
     * <p>The variable mapping relationship, which maps evaluator variables to evaluation data fields. This parameter is required for inline LLM or AGENT evaluators. When referencing an existing evaluator, the variable names must exist in the evaluator definition.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;input&quot;:&quot;trace.input&quot;,&quot;output&quot;:&quot;trace.output&quot;,&quot;agent_trajectory&quot;:&quot;trace.agent_trajectory&quot;}</p>
     */
    @NameInMap("variableMapping")
    public java.util.Map<String, String> variableMapping;

    /**
     * <p>The fixed literal mapping of evaluator variables. The key is the variable name declared in the variables of the evaluator configuration, and the value is the string passed directly to the evaluator. For multi-select variables, encode the values of the selected options as a JSON array string, such as <code>{&quot;check_items&quot;:&quot;[\&quot;PIC-01\&quot;,\&quot;DLG-02\&quot;]&quot;}</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;check_items&quot;:&quot;[&quot;PIC-01&quot;,&quot;DLG-02&quot;]&quot;}</p>
     */
    @NameInMap("variableValueMapping")
    public java.util.Map<String, String> variableValueMapping;

    public static Evaluator build(java.util.Map<String, ?> map) throws Exception {
        Evaluator self = new Evaluator();
        return TeaModel.build(map, self);
    }

    public Evaluator setConfig(java.util.Map<String, ?> config) {
        this.config = config;
        return this;
    }
    public java.util.Map<String, ?> getConfig() {
        return this.config;
    }

    public Evaluator setEvaluatorRef(String evaluatorRef) {
        this.evaluatorRef = evaluatorRef;
        return this;
    }
    public String getEvaluatorRef() {
        return this.evaluatorRef;
    }

    public Evaluator setFilters(java.util.Map<String, ?> filters) {
        this.filters = filters;
        return this;
    }
    public java.util.Map<String, ?> getFilters() {
        return this.filters;
    }

    public Evaluator setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public Evaluator setResultName(String resultName) {
        this.resultName = resultName;
        return this;
    }
    public String getResultName() {
        return this.resultName;
    }

    public Evaluator setResultType(String resultType) {
        this.resultType = resultType;
        return this;
    }
    public String getResultType() {
        return this.resultType;
    }

    public Evaluator setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public Evaluator setVariableExtractorMapping(java.util.Map<String, EvaluatorVariableExtractorMappingValue> variableExtractorMapping) {
        this.variableExtractorMapping = variableExtractorMapping;
        return this;
    }
    public java.util.Map<String, EvaluatorVariableExtractorMappingValue> getVariableExtractorMapping() {
        return this.variableExtractorMapping;
    }

    public Evaluator setVariableMapping(java.util.Map<String, String> variableMapping) {
        this.variableMapping = variableMapping;
        return this;
    }
    public java.util.Map<String, String> getVariableMapping() {
        return this.variableMapping;
    }

    public Evaluator setVariableValueMapping(java.util.Map<String, String> variableValueMapping) {
        this.variableValueMapping = variableValueMapping;
        return this;
    }
    public java.util.Map<String, String> getVariableValueMapping() {
        return this.variableValueMapping;
    }

}
