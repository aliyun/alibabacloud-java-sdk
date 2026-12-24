// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class UpdateExperimentPlanRequest extends TeaModel {
    /**
     * <p>The experiment-level common configuration. evaluation.scoringCount specifies the number of evaluations per data entry. Valid values: 1, 3, and 5. Default value: 1. If config is omitted during an update, the original value is retained. If an empty object is passed, the default settings are restored.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;evaluation&quot;:{&quot;scoringCount&quot;:3}}</p>
     */
    @NameInMap("config")
    public java.util.Map<String, ?> config;

    /**
     * <p>The ID of the associated dataset.</p>
     * 
     * <strong>example:</strong>
     * <p>rca_benckmark_eval</p>
     */
    @NameInMap("datasetId")
    public String datasetId;

    /**
     * <p>Optional.</p>
     * 
     * <strong>example:</strong>
     * <p>agentspace-project</p>
     */
    @NameInMap("datasetProject")
    public String datasetProject;

    /**
     * <p>Optional. If omitted, the original value is retained. If an empty string or an explicit null is specified, the system reverts to the current real-time data.</p>
     * 
     * <strong>example:</strong>
     * <p>v1</p>
     */
    @NameInMap("datasetVersion")
    public String datasetVersion;

    /**
     * <p>The description.</p>
     * 
     * <strong>example:</strong>
     * <p>rca_benchmark_eval_experiment offline experiment</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The list of evaluators. If omitted, the list is not modified. If an empty array is passed, the list is cleared.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;evaluatorRef&quot;: &quot;Builtin.agent_task_completion&quot;}]</p>
     */
    @NameInMap("evaluators")
    public java.util.List<Evaluator> evaluators;

    /**
     * <p>The type of the experiment.</p>
     * 
     * <strong>example:</strong>
     * <p>OFFLINE</p>
     */
    @NameInMap("experimentType")
    public String experimentType;

    /**
     * <p>The list of experiment configurations. When passed, the entire list is replaced. The number of items must be 1 to 5.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;label&quot;: &quot;A&quot;, &quot;name&quot;: &quot;baseline&quot;, &quot;modelName&quot;: &quot;qwen-max&quot;}]</p>
     */
    @NameInMap("experiments")
    public java.util.List<ExperimentConfig> experiments;

    /**
     * <p>Optional.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;question&quot;: &quot;How do I get a refund?&quot;}</p>
     */
    @NameInMap("input")
    public java.util.Map<String, ?> input;

    /**
     * <p>The name of the associated data processing pipeline. This parameter is optional. If it is not passed, the pipeline is not updated. If an empty character string is passed, the pipeline is dissociated. After association, when an experiment under this plan executes and completes writing experiment results to the Logstore, it filters by the traceId of the current experiment trace and invokes PreviewPipeline to write the results processed by the pipeline together.</p>
     * 
     * <strong>example:</strong>
     * <p>my-pipeline</p>
     */
    @NameInMap("pipelineName")
    public String pipelineName;

    /**
     * <p>The name of the experiment plan.</p>
     * 
     * <strong>example:</strong>
     * <p>rca_benchmark_eval_experiment</p>
     */
    @NameInMap("planName")
    public String planName;

    /**
     * <p>The custom query SQL clause in partial dataset mode.</p>
     * 
     * <strong>example:</strong>
     * <p>level &gt; 2</p>
     */
    @NameInMap("querySql")
    public String querySql;

    /**
     * <p>The list of selected data item IDs in partial dataset mode. If an empty array is passed, the list is cleared.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("selectedItemIds")
    public java.util.List<String> selectedItemIds;

    public static UpdateExperimentPlanRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateExperimentPlanRequest self = new UpdateExperimentPlanRequest();
        return TeaModel.build(map, self);
    }

    public UpdateExperimentPlanRequest setConfig(java.util.Map<String, ?> config) {
        this.config = config;
        return this;
    }
    public java.util.Map<String, ?> getConfig() {
        return this.config;
    }

    public UpdateExperimentPlanRequest setDatasetId(String datasetId) {
        this.datasetId = datasetId;
        return this;
    }
    public String getDatasetId() {
        return this.datasetId;
    }

    public UpdateExperimentPlanRequest setDatasetProject(String datasetProject) {
        this.datasetProject = datasetProject;
        return this;
    }
    public String getDatasetProject() {
        return this.datasetProject;
    }

    public UpdateExperimentPlanRequest setDatasetVersion(String datasetVersion) {
        this.datasetVersion = datasetVersion;
        return this;
    }
    public String getDatasetVersion() {
        return this.datasetVersion;
    }

    public UpdateExperimentPlanRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateExperimentPlanRequest setEvaluators(java.util.List<Evaluator> evaluators) {
        this.evaluators = evaluators;
        return this;
    }
    public java.util.List<Evaluator> getEvaluators() {
        return this.evaluators;
    }

    public UpdateExperimentPlanRequest setExperimentType(String experimentType) {
        this.experimentType = experimentType;
        return this;
    }
    public String getExperimentType() {
        return this.experimentType;
    }

    public UpdateExperimentPlanRequest setExperiments(java.util.List<ExperimentConfig> experiments) {
        this.experiments = experiments;
        return this;
    }
    public java.util.List<ExperimentConfig> getExperiments() {
        return this.experiments;
    }

    public UpdateExperimentPlanRequest setInput(java.util.Map<String, ?> input) {
        this.input = input;
        return this;
    }
    public java.util.Map<String, ?> getInput() {
        return this.input;
    }

    public UpdateExperimentPlanRequest setPipelineName(String pipelineName) {
        this.pipelineName = pipelineName;
        return this;
    }
    public String getPipelineName() {
        return this.pipelineName;
    }

    public UpdateExperimentPlanRequest setPlanName(String planName) {
        this.planName = planName;
        return this;
    }
    public String getPlanName() {
        return this.planName;
    }

    public UpdateExperimentPlanRequest setQuerySql(String querySql) {
        this.querySql = querySql;
        return this;
    }
    public String getQuerySql() {
        return this.querySql;
    }

    public UpdateExperimentPlanRequest setSelectedItemIds(java.util.List<String> selectedItemIds) {
        this.selectedItemIds = selectedItemIds;
        return this;
    }
    public java.util.List<String> getSelectedItemIds() {
        return this.selectedItemIds;
    }

}
