// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class UpdateDataQualityScanRequest extends TeaModel {
    /**
     * <p>The compute engine used when the data quality scan runs. This parameter is optional. If you do not specify this parameter, the data source connection specified in the spec is used.</p>
     */
    @NameInMap("ComputeResource")
    public UpdateDataQualityScanRequestComputeResource computeResource;

    /**
     * <p>The description of the data quality scan.</p>
     * 
     * <strong>example:</strong>
     * <p>Daily data quality scanning of ods tables.</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The hook configurations that take effect after the data quality scan finishes running.</p>
     */
    @NameInMap("Hooks")
    public java.util.List<UpdateDataQualityScanRequestHooks> hooks;

    /**
     * <p>The ID of the data quality scan. You can obtain the ID from the <code>PageInfo.DataQualityScans[].Id</code> parameter returned by the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListDataQualityScans">ListDataQualityScans</a> operation.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The name of the data quality scan.</p>
     * 
     * <strong>example:</strong>
     * <p>data_quality_scan_001</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The user ID of the owner of the data quality scan.</p>
     * 
     * <strong>example:</strong>
     * <p>231263586109857423</p>
     */
    @NameInMap("Owner")
    public String owner;

    /**
     * <p>The execution parameters defined for the data quality scan.</p>
     */
    @NameInMap("Parameters")
    public java.util.List<UpdateDataQualityScanRequestParameters> parameters;

    /**
     * <p>The ID of the DataWorks workspace to which the data quality scan belongs. You can call the <a href="https://help.aliyun.com/document_detail/2852607.html">ListProjects</a> operation to obtain the workspace ID.</p>
     * 
     * <strong>example:</strong>
     * <p>101</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    /**
     * <p>The resource group used when the data quality scan runs.</p>
     */
    @NameInMap("RuntimeResource")
    public UpdateDataQualityScanRequestRuntimeResource runtimeResource;

    /**
     * <p>The spec code of the data quality scan. This parameter is required. For more information, see <a href="https://help.aliyun.com/document_detail/2963394.html">Data quality spec configuration guide</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;datasets&quot;: [
     *         {
     *             &quot;type&quot;: &quot;Table&quot;,
     *             &quot;dataSource&quot;: {
     *                 &quot;name&quot;: &quot;odps_first&quot;,
     *                 &quot;envType&quot;: &quot;Prod&quot;
     *             },
     *             &quot;tables&quot;: [
     *                 &quot;ods_d_user_info&quot;
     *             ],
     *             &quot;filter&quot;: &quot;pt = $[yyyymmdd-1]&quot;
     *         }
     *     ],
     *     &quot;rules&quot;: [
     *         {
     *             &quot;assertion&quot;: &quot;row_count &gt; 0&quot;
     *         }, {
     *             &quot;templateId&quot;: &quot;SYSTEM:field:null_value:fixed&quot;,
     *             &quot;pass&quot;: &quot;when = 0&quot;,
     *             &quot;name&quot;: &quot;The id cannot be empty.&quot;,
     *             &quot;severity&quot;: &quot;High&quot;,
     *              &quot;identity&quot;: &quot;a-customized-data-quality-rule-uuid&quot;
     *         }
     *     ]
     * }</p>
     */
    @NameInMap("Spec")
    public String spec;

    /**
     * <p>The trigger settings for the data quality scan.</p>
     */
    @NameInMap("Trigger")
    public UpdateDataQualityScanRequestTrigger trigger;

    public static UpdateDataQualityScanRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateDataQualityScanRequest self = new UpdateDataQualityScanRequest();
        return TeaModel.build(map, self);
    }

    public UpdateDataQualityScanRequest setComputeResource(UpdateDataQualityScanRequestComputeResource computeResource) {
        this.computeResource = computeResource;
        return this;
    }
    public UpdateDataQualityScanRequestComputeResource getComputeResource() {
        return this.computeResource;
    }

    public UpdateDataQualityScanRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateDataQualityScanRequest setHooks(java.util.List<UpdateDataQualityScanRequestHooks> hooks) {
        this.hooks = hooks;
        return this;
    }
    public java.util.List<UpdateDataQualityScanRequestHooks> getHooks() {
        return this.hooks;
    }

    public UpdateDataQualityScanRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public UpdateDataQualityScanRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateDataQualityScanRequest setOwner(String owner) {
        this.owner = owner;
        return this;
    }
    public String getOwner() {
        return this.owner;
    }

    public UpdateDataQualityScanRequest setParameters(java.util.List<UpdateDataQualityScanRequestParameters> parameters) {
        this.parameters = parameters;
        return this;
    }
    public java.util.List<UpdateDataQualityScanRequestParameters> getParameters() {
        return this.parameters;
    }

    public UpdateDataQualityScanRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public UpdateDataQualityScanRequest setRuntimeResource(UpdateDataQualityScanRequestRuntimeResource runtimeResource) {
        this.runtimeResource = runtimeResource;
        return this;
    }
    public UpdateDataQualityScanRequestRuntimeResource getRuntimeResource() {
        return this.runtimeResource;
    }

    public UpdateDataQualityScanRequest setSpec(String spec) {
        this.spec = spec;
        return this;
    }
    public String getSpec() {
        return this.spec;
    }

    public UpdateDataQualityScanRequest setTrigger(UpdateDataQualityScanRequestTrigger trigger) {
        this.trigger = trigger;
        return this;
    }
    public UpdateDataQualityScanRequestTrigger getTrigger() {
        return this.trigger;
    }

    public static class UpdateDataQualityScanRequestComputeResourceRuntime extends TeaModel {
        /**
         * <p>The type of the engine. Only the E-MapReduce (EMR) compute engine supports this setting. Valid values:</p>
         * <ul>
         * <li>Hive: Hive SQL</li>
         * <li>Spark: Spark SQL</li>
         * <li>Kyuubi</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Hive</p>
         */
        @NameInMap("Engine")
        public String engine;

        /**
         * <p>The advanced parameter settings for the Hive engine. Currently, you can only use mapreduce.job.queuename to specify a queue.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;mapreduce.job.queuename&quot;: &quot;dq_queue&quot;}</p>
         */
        @NameInMap("HiveConf")
        public java.util.Map<String, ?> hiveConf;

        /**
         * <p>The advanced parameter settings for the Spark engine. Currently, you can only use spark.yarn.queue to specify a queue.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;spark.yarn.queue&quot;: &quot;dq_queue&quot;}</p>
         */
        @NameInMap("SparkConf")
        public java.util.Map<String, ?> sparkConf;

        public static UpdateDataQualityScanRequestComputeResourceRuntime build(java.util.Map<String, ?> map) throws Exception {
            UpdateDataQualityScanRequestComputeResourceRuntime self = new UpdateDataQualityScanRequestComputeResourceRuntime();
            return TeaModel.build(map, self);
        }

        public UpdateDataQualityScanRequestComputeResourceRuntime setEngine(String engine) {
            this.engine = engine;
            return this;
        }
        public String getEngine() {
            return this.engine;
        }

        public UpdateDataQualityScanRequestComputeResourceRuntime setHiveConf(java.util.Map<String, ?> hiveConf) {
            this.hiveConf = hiveConf;
            return this;
        }
        public java.util.Map<String, ?> getHiveConf() {
            return this.hiveConf;
        }

        public UpdateDataQualityScanRequestComputeResourceRuntime setSparkConf(java.util.Map<String, ?> sparkConf) {
            this.sparkConf = sparkConf;
            return this;
        }
        public java.util.Map<String, ?> getSparkConf() {
            return this.sparkConf;
        }

    }

    public static class UpdateDataQualityScanRequestComputeResource extends TeaModel {
        /**
         * <p>The project environment to which the compute engine belongs. Valid values:</p>
         * <ul>
         * <li>Prod: production environment</li>
         * <li>Dev: development environment</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Prod</p>
         */
        @NameInMap("EnvType")
        public String envType;

        /**
         * <p>The name of the compute engine, which serves as a unique identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>auto_createAlertRule_Finished_1kUTk6</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The advanced settings for using the compute engine.</p>
         */
        @NameInMap("Runtime")
        public UpdateDataQualityScanRequestComputeResourceRuntime runtime;

        public static UpdateDataQualityScanRequestComputeResource build(java.util.Map<String, ?> map) throws Exception {
            UpdateDataQualityScanRequestComputeResource self = new UpdateDataQualityScanRequestComputeResource();
            return TeaModel.build(map, self);
        }

        public UpdateDataQualityScanRequestComputeResource setEnvType(String envType) {
            this.envType = envType;
            return this;
        }
        public String getEnvType() {
            return this.envType;
        }

        public UpdateDataQualityScanRequestComputeResource setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateDataQualityScanRequestComputeResource setRuntime(UpdateDataQualityScanRequestComputeResourceRuntime runtime) {
            this.runtime = runtime;
            return this;
        }
        public UpdateDataQualityScanRequestComputeResourceRuntime getRuntime() {
            return this.runtime;
        }

    }

    public static class UpdateDataQualityScanRequestHooks extends TeaModel {
        /**
         * <p>The trigger condition of the hook. When this condition is met, the hook is triggered. Currently, only one expression syntax is supported:</p>
         * <p>Specify multiple groups of rule severity levels and rule check statuses. For example, <code>results.any { r -&gt; r.status == \&quot;Fail\&quot; &amp;&amp; r.rule.severity == \&quot;Normal\&quot; || r.status == \&quot;Error\&quot; &amp;&amp; r.rule.severity == \&quot;High\&quot; || r.status == \&quot;Warn\&quot; &amp;&amp; r.rule.severity == \&quot;High\&quot; }</code> indicates that the condition is met if any of the executed rules meet the following criteria: a rule with a severity of Normal has a check status of Fail, a rule with a severity of High has a check status of Error, or a rule with a severity of High has a check status of Warn. The enum values for severity in the conditional expression are the same as those in the spec, and the enum values for status are the same as those in DataQualityResult.</p>
         * 
         * <strong>example:</strong>
         * <p>results.any { r -&gt; r.status == &quot;Fail&quot; &amp;&amp; r.rule.severity == &quot;Normal&quot; || r.status == &quot;Error&quot; &amp;&amp; r.rule.severity == &quot;High&quot; || r.status == &quot;Warn&quot; &amp;&amp; r.rule.severity == &quot;High&quot; }</p>
         */
        @NameInMap("Condition")
        public String condition;

        /**
         * <p>The type of the hook. Valid values:</p>
         * <ul>
         * <li>BlockTaskInstance: Blocks the scheduling of the task instance.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>BlockTaskInstance</p>
         */
        @NameInMap("Type")
        public String type;

        public static UpdateDataQualityScanRequestHooks build(java.util.Map<String, ?> map) throws Exception {
            UpdateDataQualityScanRequestHooks self = new UpdateDataQualityScanRequestHooks();
            return TeaModel.build(map, self);
        }

        public UpdateDataQualityScanRequestHooks setCondition(String condition) {
            this.condition = condition;
            return this;
        }
        public String getCondition() {
            return this.condition;
        }

        public UpdateDataQualityScanRequestHooks setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class UpdateDataQualityScanRequestParameters extends TeaModel {
        /**
         * <p>The name of the parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>dt</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The value of the parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>$[yyyy-mm-dd-1]</p>
         */
        @NameInMap("Value")
        public String value;

        public static UpdateDataQualityScanRequestParameters build(java.util.Map<String, ?> map) throws Exception {
            UpdateDataQualityScanRequestParameters self = new UpdateDataQualityScanRequestParameters();
            return TeaModel.build(map, self);
        }

        public UpdateDataQualityScanRequestParameters setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateDataQualityScanRequestParameters setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class UpdateDataQualityScanRequestRuntimeResource extends TeaModel {
        /**
         * <p>The number of compute units (CUs) consumed by the runtime configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>0.25</p>
         */
        @NameInMap("Cu")
        public Float cu;

        /**
         * <p>The ID of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>20315</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The ID of the image used in the task runtime configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>i-xxxxxx</p>
         */
        @NameInMap("Image")
        public String image;

        public static UpdateDataQualityScanRequestRuntimeResource build(java.util.Map<String, ?> map) throws Exception {
            UpdateDataQualityScanRequestRuntimeResource self = new UpdateDataQualityScanRequestRuntimeResource();
            return TeaModel.build(map, self);
        }

        public UpdateDataQualityScanRequestRuntimeResource setCu(Float cu) {
            this.cu = cu;
            return this;
        }
        public Float getCu() {
            return this.cu;
        }

        public UpdateDataQualityScanRequestRuntimeResource setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public UpdateDataQualityScanRequestRuntimeResource setImage(String image) {
            this.image = image;
            return this;
        }
        public String getImage() {
            return this.image;
        }

    }

    public static class UpdateDataQualityScanRequestTrigger extends TeaModel {
        /**
         * <p>The IDs of the scheduled tasks that trigger the data quality scan when the trigger method is set to BySchedule.</p>
         */
        @NameInMap("TaskIds")
        public java.util.List<Long> taskIds;

        /**
         * <p>The trigger method for the data quality scan. Valid values:</p>
         * <ul>
         * <li>ByManual: Triggered manually. This is the default value.</li>
         * <li>BySchedule: Triggered by a scheduled task instance.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>BySchedule</p>
         */
        @NameInMap("Type")
        public String type;

        public static UpdateDataQualityScanRequestTrigger build(java.util.Map<String, ?> map) throws Exception {
            UpdateDataQualityScanRequestTrigger self = new UpdateDataQualityScanRequestTrigger();
            return TeaModel.build(map, self);
        }

        public UpdateDataQualityScanRequestTrigger setTaskIds(java.util.List<Long> taskIds) {
            this.taskIds = taskIds;
            return this;
        }
        public java.util.List<Long> getTaskIds() {
            return this.taskIds;
        }

        public UpdateDataQualityScanRequestTrigger setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
