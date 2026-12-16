// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetDataQualityScanResponseBody extends TeaModel {
    /**
     * <p>The details of the data quality scan.</p>
     */
    @NameInMap("DataQualityScan")
    public GetDataQualityScanResponseBodyDataQualityScan dataQualityScan;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>204EAF68-CCE3-5112-8DA0-E7A60F02XXXX</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetDataQualityScanResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetDataQualityScanResponseBody self = new GetDataQualityScanResponseBody();
        return TeaModel.build(map, self);
    }

    public GetDataQualityScanResponseBody setDataQualityScan(GetDataQualityScanResponseBodyDataQualityScan dataQualityScan) {
        this.dataQualityScan = dataQualityScan;
        return this;
    }
    public GetDataQualityScanResponseBodyDataQualityScan getDataQualityScan() {
        return this.dataQualityScan;
    }

    public GetDataQualityScanResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetDataQualityScanResponseBodyDataQualityScanComputeResourceRuntime extends TeaModel {
        /**
         * <p>The type of the engine used. Only the E-MapReduce (EMR) compute engine supports this setting. Valid values:</p>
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
         * <p>The additional parameter settings when the Hive engine is used. Currently, only the queue can be configured by using mapreduce.job.queuename.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;mapreduce.job.queuename&quot;: &quot;dq_queue&quot;}</p>
         */
        @NameInMap("HiveConf")
        public java.util.Map<String, ?> hiveConf;

        /**
         * <p>The additional parameter settings when the Spark engine is used. Currently, only the queue can be configured by using spark.yarn.queue.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;spark.yarn.queue&quot;: &quot;dq_queue&quot;}</p>
         */
        @NameInMap("SparkConf")
        public java.util.Map<String, ?> sparkConf;

        public static GetDataQualityScanResponseBodyDataQualityScanComputeResourceRuntime build(java.util.Map<String, ?> map) throws Exception {
            GetDataQualityScanResponseBodyDataQualityScanComputeResourceRuntime self = new GetDataQualityScanResponseBodyDataQualityScanComputeResourceRuntime();
            return TeaModel.build(map, self);
        }

        public GetDataQualityScanResponseBodyDataQualityScanComputeResourceRuntime setEngine(String engine) {
            this.engine = engine;
            return this;
        }
        public String getEngine() {
            return this.engine;
        }

        public GetDataQualityScanResponseBodyDataQualityScanComputeResourceRuntime setHiveConf(java.util.Map<String, ?> hiveConf) {
            this.hiveConf = hiveConf;
            return this;
        }
        public java.util.Map<String, ?> getHiveConf() {
            return this.hiveConf;
        }

        public GetDataQualityScanResponseBodyDataQualityScanComputeResourceRuntime setSparkConf(java.util.Map<String, ?> sparkConf) {
            this.sparkConf = sparkConf;
            return this;
        }
        public java.util.Map<String, ?> getSparkConf() {
            return this.sparkConf;
        }

    }

    public static class GetDataQualityScanResponseBodyDataQualityScanComputeResource extends TeaModel {
        /**
         * <p>The workspace environment to which the compute engine belongs. Valid values:</p>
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
         * <p>polardb_to_holo</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The additional settings for the data quality scan at runtime.</p>
         */
        @NameInMap("Runtime")
        public GetDataQualityScanResponseBodyDataQualityScanComputeResourceRuntime runtime;

        public static GetDataQualityScanResponseBodyDataQualityScanComputeResource build(java.util.Map<String, ?> map) throws Exception {
            GetDataQualityScanResponseBodyDataQualityScanComputeResource self = new GetDataQualityScanResponseBodyDataQualityScanComputeResource();
            return TeaModel.build(map, self);
        }

        public GetDataQualityScanResponseBodyDataQualityScanComputeResource setEnvType(String envType) {
            this.envType = envType;
            return this;
        }
        public String getEnvType() {
            return this.envType;
        }

        public GetDataQualityScanResponseBodyDataQualityScanComputeResource setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDataQualityScanResponseBodyDataQualityScanComputeResource setRuntime(GetDataQualityScanResponseBodyDataQualityScanComputeResourceRuntime runtime) {
            this.runtime = runtime;
            return this;
        }
        public GetDataQualityScanResponseBodyDataQualityScanComputeResourceRuntime getRuntime() {
            return this.runtime;
        }

    }

    public static class GetDataQualityScanResponseBodyDataQualityScanHooks extends TeaModel {
        /**
         * <p>The trigger condition of the hook. When this condition is met, the hook is triggered. Currently, only one expression syntax is supported:</p>
         * <ul>
         * <li>Specify multiple groups of rule severity levels and rule check statuses. For example, <code>results.any { r -&gt; r.status == \&quot;Fail\&quot; &amp;&amp; r.rule.severity == \&quot;Normal\&quot; || r.status == \&quot;Error\&quot; &amp;&amp; r.rule.severity == \&quot;High\&quot; || r.status == \&quot;Warn\&quot; &amp;&amp; r.rule.severity == \&quot;High\&quot; }</code> indicates that when you execute the rules, if the check result of a rule with the severity of Normal is Fail, the check result of a rule with the severity of High is Error, or the check result of a rule with the severity of High is Warn, the condition is met. The enumerations of severity in the conditional expression are consistent with those in the spec, and the enumerations of status are consistent with those in DataQualityResult.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>results.any { r -&gt; r.status == &quot;Fail&quot; &amp;&amp; r.rule.severity == &quot;Normal&quot; || r.status == &quot;Error&quot; &amp;&amp; r.rule.severity == &quot;High&quot; || r.status == &quot;Warn&quot; &amp;&amp; r.rule.severity == &quot;High&quot; }</p>
         */
        @NameInMap("Condition")
        public String condition;

        /**
         * <p>The type of the hook. Valid values:</p>
         * <ul>
         * <li>BlockTaskInstance: blocks the scheduling of the node instance.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>BlockTaskInstance</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetDataQualityScanResponseBodyDataQualityScanHooks build(java.util.Map<String, ?> map) throws Exception {
            GetDataQualityScanResponseBodyDataQualityScanHooks self = new GetDataQualityScanResponseBodyDataQualityScanHooks();
            return TeaModel.build(map, self);
        }

        public GetDataQualityScanResponseBodyDataQualityScanHooks setCondition(String condition) {
            this.condition = condition;
            return this;
        }
        public String getCondition() {
            return this.condition;
        }

        public GetDataQualityScanResponseBodyDataQualityScanHooks setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetDataQualityScanResponseBodyDataQualityScanParameters extends TeaModel {
        /**
         * <p>The name of the parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>e2e_autolabel</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The value of the parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Value")
        public String value;

        public static GetDataQualityScanResponseBodyDataQualityScanParameters build(java.util.Map<String, ?> map) throws Exception {
            GetDataQualityScanResponseBodyDataQualityScanParameters self = new GetDataQualityScanResponseBodyDataQualityScanParameters();
            return TeaModel.build(map, self);
        }

        public GetDataQualityScanResponseBodyDataQualityScanParameters setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDataQualityScanResponseBodyDataQualityScanParameters setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class GetDataQualityScanResponseBodyDataQualityScanRuntimeResource extends TeaModel {
        /**
         * <p>The reserved compute units (CUs) of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Cu")
        public Float cu;

        /**
         * <p>The ID of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>122878</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The ID of the image used for the runtime configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>hp-tlp-e2e-repo-registry-vpc.cn-heyuan-acdr-1.cr.aliyuncs.com/hp-service/worker:9b28b6d-202506091008</p>
         */
        @NameInMap("Image")
        public String image;

        public static GetDataQualityScanResponseBodyDataQualityScanRuntimeResource build(java.util.Map<String, ?> map) throws Exception {
            GetDataQualityScanResponseBodyDataQualityScanRuntimeResource self = new GetDataQualityScanResponseBodyDataQualityScanRuntimeResource();
            return TeaModel.build(map, self);
        }

        public GetDataQualityScanResponseBodyDataQualityScanRuntimeResource setCu(Float cu) {
            this.cu = cu;
            return this;
        }
        public Float getCu() {
            return this.cu;
        }

        public GetDataQualityScanResponseBodyDataQualityScanRuntimeResource setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetDataQualityScanResponseBodyDataQualityScanRuntimeResource setImage(String image) {
            this.image = image;
            return this;
        }
        public String getImage() {
            return this.image;
        }

    }

    public static class GetDataQualityScanResponseBodyDataQualityScanTrigger extends TeaModel {
        /**
         * <p>The IDs of the scheduled nodes that trigger the data quality scan when the trigger method is set to BySchedule.</p>
         */
        @NameInMap("TaskIds")
        public java.util.List<Long> taskIds;

        /**
         * <p>The trigger method of the data quality scan. Valid values:</p>
         * <ul>
         * <li>ByManual: manually triggered, which is the default value.</li>
         * <li>BySchedule: triggered by a scheduled node instance.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>BySchedule</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetDataQualityScanResponseBodyDataQualityScanTrigger build(java.util.Map<String, ?> map) throws Exception {
            GetDataQualityScanResponseBodyDataQualityScanTrigger self = new GetDataQualityScanResponseBodyDataQualityScanTrigger();
            return TeaModel.build(map, self);
        }

        public GetDataQualityScanResponseBodyDataQualityScanTrigger setTaskIds(java.util.List<Long> taskIds) {
            this.taskIds = taskIds;
            return this;
        }
        public java.util.List<Long> getTaskIds() {
            return this.taskIds;
        }

        public GetDataQualityScanResponseBodyDataQualityScanTrigger setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetDataQualityScanResponseBodyDataQualityScan extends TeaModel {
        /**
         * <p>The compute engine used when the data quality scan runs. This parameter can be left empty. If it is not specified, the data source connection specified in the spec is used.</p>
         */
        @NameInMap("ComputeResource")
        public GetDataQualityScanResponseBodyDataQualityScanComputeResource computeResource;

        /**
         * <p>The time when the data quality scan was created. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1731550150000</p>
         */
        @NameInMap("CreateTime")
        public Long createTime;

        /**
         * <p>The ID of the user who created the data quality scan.</p>
         * 
         * <strong>example:</strong>
         * <p>2374924198591250</p>
         */
        @NameInMap("CreateUser")
        public String createUser;

        /**
         * <p>The description of the data quality scan.</p>
         * 
         * <strong>example:</strong>
         * <p>aily data quality scanning of ods tables.</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The hook configuration after the data quality scan finishes running.</p>
         */
        @NameInMap("Hooks")
        public java.util.List<GetDataQualityScanResponseBodyDataQualityScanHooks> hooks;

        /**
         * <p>The ID of the data quality scan.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The time when the data quality scan was last modified. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1731550150000</p>
         */
        @NameInMap("ModifyTime")
        public Long modifyTime;

        /**
         * <p>The ID of the user who last modified the data quality scan.</p>
         * 
         * <strong>example:</strong>
         * <p>23482597582479</p>
         */
        @NameInMap("ModifyUser")
        public String modifyUser;

        /**
         * <p>The name of the data quality scan.</p>
         * 
         * <strong>example:</strong>
         * <p>data_quality_scan_001</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The ID of the owner of the data quality scan.</p>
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
        public java.util.List<GetDataQualityScanResponseBodyDataQualityScanParameters> parameters;

        /**
         * <p>The ID of the DataWorks workspace to which the data quality scan belongs. You can obtain the workspace ID by calling the <a href="https://help.aliyun.com/document_detail/2780068.html">ListProjects</a> operation.</p>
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
        public GetDataQualityScanResponseBodyDataQualityScanRuntimeResource runtimeResource;

        /**
         * <p>The spec code of the data quality scan. For more information, see <a href="https://help.aliyun.com/document_detail/2963394.html">Data quality spec configuration</a>.</p>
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
         * <p>The trigger configuration of the data quality scan.</p>
         */
        @NameInMap("Trigger")
        public GetDataQualityScanResponseBodyDataQualityScanTrigger trigger;

        public static GetDataQualityScanResponseBodyDataQualityScan build(java.util.Map<String, ?> map) throws Exception {
            GetDataQualityScanResponseBodyDataQualityScan self = new GetDataQualityScanResponseBodyDataQualityScan();
            return TeaModel.build(map, self);
        }

        public GetDataQualityScanResponseBodyDataQualityScan setComputeResource(GetDataQualityScanResponseBodyDataQualityScanComputeResource computeResource) {
            this.computeResource = computeResource;
            return this;
        }
        public GetDataQualityScanResponseBodyDataQualityScanComputeResource getComputeResource() {
            return this.computeResource;
        }

        public GetDataQualityScanResponseBodyDataQualityScan setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public GetDataQualityScanResponseBodyDataQualityScan setCreateUser(String createUser) {
            this.createUser = createUser;
            return this;
        }
        public String getCreateUser() {
            return this.createUser;
        }

        public GetDataQualityScanResponseBodyDataQualityScan setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetDataQualityScanResponseBodyDataQualityScan setHooks(java.util.List<GetDataQualityScanResponseBodyDataQualityScanHooks> hooks) {
            this.hooks = hooks;
            return this;
        }
        public java.util.List<GetDataQualityScanResponseBodyDataQualityScanHooks> getHooks() {
            return this.hooks;
        }

        public GetDataQualityScanResponseBodyDataQualityScan setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetDataQualityScanResponseBodyDataQualityScan setModifyTime(Long modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }
        public Long getModifyTime() {
            return this.modifyTime;
        }

        public GetDataQualityScanResponseBodyDataQualityScan setModifyUser(String modifyUser) {
            this.modifyUser = modifyUser;
            return this;
        }
        public String getModifyUser() {
            return this.modifyUser;
        }

        public GetDataQualityScanResponseBodyDataQualityScan setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDataQualityScanResponseBodyDataQualityScan setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetDataQualityScanResponseBodyDataQualityScan setParameters(java.util.List<GetDataQualityScanResponseBodyDataQualityScanParameters> parameters) {
            this.parameters = parameters;
            return this;
        }
        public java.util.List<GetDataQualityScanResponseBodyDataQualityScanParameters> getParameters() {
            return this.parameters;
        }

        public GetDataQualityScanResponseBodyDataQualityScan setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public GetDataQualityScanResponseBodyDataQualityScan setRuntimeResource(GetDataQualityScanResponseBodyDataQualityScanRuntimeResource runtimeResource) {
            this.runtimeResource = runtimeResource;
            return this;
        }
        public GetDataQualityScanResponseBodyDataQualityScanRuntimeResource getRuntimeResource() {
            return this.runtimeResource;
        }

        public GetDataQualityScanResponseBodyDataQualityScan setSpec(String spec) {
            this.spec = spec;
            return this;
        }
        public String getSpec() {
            return this.spec;
        }

        public GetDataQualityScanResponseBodyDataQualityScan setTrigger(GetDataQualityScanResponseBodyDataQualityScanTrigger trigger) {
            this.trigger = trigger;
            return this;
        }
        public GetDataQualityScanResponseBodyDataQualityScanTrigger getTrigger() {
            return this.trigger;
        }

    }

}
