// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListDataQualityScansResponseBody extends TeaModel {
    /**
     * <p>The pagination information.</p>
     */
    @NameInMap("PageInfo")
    public ListDataQualityScansResponseBodyPageInfo pageInfo;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0bc14115***159376359</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListDataQualityScansResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListDataQualityScansResponseBody self = new ListDataQualityScansResponseBody();
        return TeaModel.build(map, self);
    }

    public ListDataQualityScansResponseBody setPageInfo(ListDataQualityScansResponseBodyPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }
    public ListDataQualityScansResponseBodyPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public ListDataQualityScansResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListDataQualityScansResponseBodyPageInfoDataQualityScansComputeResourceRuntime extends TeaModel {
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
         * <p>The advanced parameter settings when the Hive engine is used. Currently, only the queue can be configured by using mapreduce.job.queuename.</p>
         * 
         * <strong>example:</strong>
         * <p>mapreduce.job.queuename=dq_queue</p>
         */
        @NameInMap("HiveConf")
        public String hiveConf;

        /**
         * <p>The advanced parameter settings when the Spark engine is used. Currently, only the queue can be configured by using spark.yarn.queue.</p>
         * 
         * <strong>example:</strong>
         * <p>spark.yarn.queue=dq_queue</p>
         */
        @NameInMap("SparkConf")
        public String sparkConf;

        public static ListDataQualityScansResponseBodyPageInfoDataQualityScansComputeResourceRuntime build(java.util.Map<String, ?> map) throws Exception {
            ListDataQualityScansResponseBodyPageInfoDataQualityScansComputeResourceRuntime self = new ListDataQualityScansResponseBodyPageInfoDataQualityScansComputeResourceRuntime();
            return TeaModel.build(map, self);
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScansComputeResourceRuntime setEngine(String engine) {
            this.engine = engine;
            return this;
        }
        public String getEngine() {
            return this.engine;
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScansComputeResourceRuntime setHiveConf(String hiveConf) {
            this.hiveConf = hiveConf;
            return this;
        }
        public String getHiveConf() {
            return this.hiveConf;
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScansComputeResourceRuntime setSparkConf(String sparkConf) {
            this.sparkConf = sparkConf;
            return this;
        }
        public String getSparkConf() {
            return this.sparkConf;
        }

    }

    public static class ListDataQualityScansResponseBodyPageInfoDataQualityScansComputeResource extends TeaModel {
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
         * <p>emr_cluster_001</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The advanced settings for the runtime of the data quality check.</p>
         */
        @NameInMap("Runtime")
        public ListDataQualityScansResponseBodyPageInfoDataQualityScansComputeResourceRuntime runtime;

        public static ListDataQualityScansResponseBodyPageInfoDataQualityScansComputeResource build(java.util.Map<String, ?> map) throws Exception {
            ListDataQualityScansResponseBodyPageInfoDataQualityScansComputeResource self = new ListDataQualityScansResponseBodyPageInfoDataQualityScansComputeResource();
            return TeaModel.build(map, self);
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScansComputeResource setEnvType(String envType) {
            this.envType = envType;
            return this;
        }
        public String getEnvType() {
            return this.envType;
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScansComputeResource setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScansComputeResource setRuntime(ListDataQualityScansResponseBodyPageInfoDataQualityScansComputeResourceRuntime runtime) {
            this.runtime = runtime;
            return this;
        }
        public ListDataQualityScansResponseBodyPageInfoDataQualityScansComputeResourceRuntime getRuntime() {
            return this.runtime;
        }

    }

    public static class ListDataQualityScansResponseBodyPageInfoDataQualityScansHooks extends TeaModel {
        /**
         * <p>The trigger condition of the hook. When this condition is met, the hook is triggered. Currently, only one expression syntax is supported:</p>
         * <p>Specify multiple groups of rule severity levels and rule check statuses. For example, <code>results.any { r -&gt; r.status == \&quot;Fail\&quot; &amp;&amp; r.rule.severity == \&quot;Normal\&quot; || r.status == \&quot;Error\&quot; &amp;&amp; r.rule.severity == \&quot;High\&quot; || r.status == \&quot;Warn\&quot; &amp;&amp; r.rule.severity == \&quot;High\&quot; }</code> indicates that among the rules that execute, if the check result of a rule with the severity of Normal is Fail, the check result of a rule with the severity of High is Error, or the check result of a rule with the severity of High is Warn, the condition is met. The valid values of severity in the conditional expression are the same as those in the spec. The valid values of status are the same as those in DataQualityResult.</p>
         * 
         * <strong>example:</strong>
         * <p>results.any { r -&gt; r.status == &quot;Fail&quot; &amp;&amp; r.rule.severity == &quot;Normal&quot; || r.status == &quot;Error&quot; &amp;&amp; r.rule.severity == &quot;High&quot; || r.status == &quot;Warn&quot; &amp;&amp; r.rule.severity == &quot;High&quot; }</p>
         */
        @NameInMap("Condition")
        public String condition;

        /**
         * <p>The hook type. Valid values:</p>
         * <ul>
         * <li>BlockTaskInstance: blocks the scheduling of the task instance.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>BlockTaskInstance</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListDataQualityScansResponseBodyPageInfoDataQualityScansHooks build(java.util.Map<String, ?> map) throws Exception {
            ListDataQualityScansResponseBodyPageInfoDataQualityScansHooks self = new ListDataQualityScansResponseBodyPageInfoDataQualityScansHooks();
            return TeaModel.build(map, self);
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScansHooks setCondition(String condition) {
            this.condition = condition;
            return this;
        }
        public String getCondition() {
            return this.condition;
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScansHooks setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListDataQualityScansResponseBodyPageInfoDataQualityScansParameters extends TeaModel {
        /**
         * <p>The parameter name.</p>
         * 
         * <strong>example:</strong>
         * <p>dt</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The parameter value.</p>
         * 
         * <strong>example:</strong>
         * <p>$[yyyy-mm-dd-1]</p>
         */
        @NameInMap("Value")
        public String value;

        public static ListDataQualityScansResponseBodyPageInfoDataQualityScansParameters build(java.util.Map<String, ?> map) throws Exception {
            ListDataQualityScansResponseBodyPageInfoDataQualityScansParameters self = new ListDataQualityScansResponseBodyPageInfoDataQualityScansParameters();
            return TeaModel.build(map, self);
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScansParameters setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScansParameters setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class ListDataQualityScansResponseBodyPageInfoDataQualityScansRuntimeResource extends TeaModel {
        /**
         * <p>The number of compute units (CUs) consumed by the task runtime configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>0.25</p>
         */
        @NameInMap("Cu")
        public Float cu;

        /**
         * <p>The resource group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>Serverless_resource_group_xxxxx</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The image ID of the task runtime configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>i-xxxxx</p>
         */
        @NameInMap("Image")
        public String image;

        public static ListDataQualityScansResponseBodyPageInfoDataQualityScansRuntimeResource build(java.util.Map<String, ?> map) throws Exception {
            ListDataQualityScansResponseBodyPageInfoDataQualityScansRuntimeResource self = new ListDataQualityScansResponseBodyPageInfoDataQualityScansRuntimeResource();
            return TeaModel.build(map, self);
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScansRuntimeResource setCu(Float cu) {
            this.cu = cu;
            return this;
        }
        public Float getCu() {
            return this.cu;
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScansRuntimeResource setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScansRuntimeResource setImage(String image) {
            this.image = image;
            return this;
        }
        public String getImage() {
            return this.image;
        }

    }

    public static class ListDataQualityScansResponseBodyPageInfoDataQualityScansTrigger extends TeaModel {
        /**
         * <p>The IDs of the scheduled tasks that trigger the data quality check when the trigger method is set to BySchedule.</p>
         */
        @NameInMap("TaskIds")
        public java.util.List<Long> taskIds;

        /**
         * <p>The trigger method of the data quality check. Valid values:</p>
         * <ul>
         * <li>ByManual: manual trigger. This is the default value.</li>
         * <li>BySchedule: scheduled task instance trigger.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>BySchedule</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListDataQualityScansResponseBodyPageInfoDataQualityScansTrigger build(java.util.Map<String, ?> map) throws Exception {
            ListDataQualityScansResponseBodyPageInfoDataQualityScansTrigger self = new ListDataQualityScansResponseBodyPageInfoDataQualityScansTrigger();
            return TeaModel.build(map, self);
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScansTrigger setTaskIds(java.util.List<Long> taskIds) {
            this.taskIds = taskIds;
            return this;
        }
        public java.util.List<Long> getTaskIds() {
            return this.taskIds;
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScansTrigger setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListDataQualityScansResponseBodyPageInfoDataQualityScans extends TeaModel {
        /**
         * <p>The compute engine used when the data quality check runs. This parameter can be empty. If it is not specified, the data source connection specified in the spec is used.</p>
         */
        @NameInMap("ComputeResource")
        public ListDataQualityScansResponseBodyPageInfoDataQualityScansComputeResource computeResource;

        /**
         * <p>The creation time of the data quality check. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1694512304000</p>
         */
        @NameInMap("CreateTime")
        public Long createTime;

        /**
         * <p>The user who created the data quality check.</p>
         * 
         * <strong>example:</strong>
         * <p>7892346529452</p>
         */
        @NameInMap("CreateUser")
        public String createUser;

        /**
         * <p>The description of the data quality check task. The description can be up to 65,535 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>This is a hourly run data quality evaluation plan.</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The hook configurations after the data quality check finishes running.</p>
         */
        @NameInMap("Hooks")
        public java.util.List<ListDataQualityScansResponseBodyPageInfoDataQualityScansHooks> hooks;

        /**
         * <p>The data quality check ID.</p>
         * 
         * <strong>example:</strong>
         * <p>26433</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The update time of the data quality check. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1731550150000</p>
         */
        @NameInMap("ModifyTime")
        public Long modifyTime;

        /**
         * <p>The user ID of the user who last updated the data quality check.</p>
         * 
         * <strong>example:</strong>
         * <p>23782382795249</p>
         */
        @NameInMap("ModifyUser")
        public String modifyUser;

        /**
         * <p>The name of the data quality check task. The name can contain digits, letters, Chinese characters, and half-width or full-width punctuation marks. It can be up to 255 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Hourly partition quality monitoring</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The user ID of the owner of the data quality check.</p>
         * 
         * <strong>example:</strong>
         * <p>23782382795249</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The execution parameters of the data quality check.</p>
         */
        @NameInMap("Parameters")
        public java.util.List<ListDataQualityScansResponseBodyPageInfoDataQualityScansParameters> parameters;

        /**
         * <p>The project ID.</p>
         * 
         * <strong>example:</strong>
         * <p>59094</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        /**
         * <p>The resource group used when the data quality check runs.</p>
         */
        @NameInMap("RuntimeResource")
        public ListDataQualityScansResponseBodyPageInfoDataQualityScansRuntimeResource runtimeResource;

        /**
         * <p>The trigger settings of the data quality check.</p>
         */
        @NameInMap("Trigger")
        public ListDataQualityScansResponseBodyPageInfoDataQualityScansTrigger trigger;

        public static ListDataQualityScansResponseBodyPageInfoDataQualityScans build(java.util.Map<String, ?> map) throws Exception {
            ListDataQualityScansResponseBodyPageInfoDataQualityScans self = new ListDataQualityScansResponseBodyPageInfoDataQualityScans();
            return TeaModel.build(map, self);
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScans setComputeResource(ListDataQualityScansResponseBodyPageInfoDataQualityScansComputeResource computeResource) {
            this.computeResource = computeResource;
            return this;
        }
        public ListDataQualityScansResponseBodyPageInfoDataQualityScansComputeResource getComputeResource() {
            return this.computeResource;
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScans setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScans setCreateUser(String createUser) {
            this.createUser = createUser;
            return this;
        }
        public String getCreateUser() {
            return this.createUser;
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScans setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScans setHooks(java.util.List<ListDataQualityScansResponseBodyPageInfoDataQualityScansHooks> hooks) {
            this.hooks = hooks;
            return this;
        }
        public java.util.List<ListDataQualityScansResponseBodyPageInfoDataQualityScansHooks> getHooks() {
            return this.hooks;
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScans setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScans setModifyTime(Long modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }
        public Long getModifyTime() {
            return this.modifyTime;
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScans setModifyUser(String modifyUser) {
            this.modifyUser = modifyUser;
            return this;
        }
        public String getModifyUser() {
            return this.modifyUser;
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScans setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScans setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScans setParameters(java.util.List<ListDataQualityScansResponseBodyPageInfoDataQualityScansParameters> parameters) {
            this.parameters = parameters;
            return this;
        }
        public java.util.List<ListDataQualityScansResponseBodyPageInfoDataQualityScansParameters> getParameters() {
            return this.parameters;
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScans setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScans setRuntimeResource(ListDataQualityScansResponseBodyPageInfoDataQualityScansRuntimeResource runtimeResource) {
            this.runtimeResource = runtimeResource;
            return this;
        }
        public ListDataQualityScansResponseBodyPageInfoDataQualityScansRuntimeResource getRuntimeResource() {
            return this.runtimeResource;
        }

        public ListDataQualityScansResponseBodyPageInfoDataQualityScans setTrigger(ListDataQualityScansResponseBodyPageInfoDataQualityScansTrigger trigger) {
            this.trigger = trigger;
            return this;
        }
        public ListDataQualityScansResponseBodyPageInfoDataQualityScansTrigger getTrigger() {
            return this.trigger;
        }

    }

    public static class ListDataQualityScansResponseBodyPageInfo extends TeaModel {
        /**
         * <p>The list of data quality checks.</p>
         */
        @NameInMap("DataQualityScans")
        public java.util.List<ListDataQualityScansResponseBodyPageInfoDataQualityScans> dataQualityScans;

        /**
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNumber")
        public Integer pageNumber;

        /**
         * <p>The number of entries per page. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of data quality checks that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListDataQualityScansResponseBodyPageInfo build(java.util.Map<String, ?> map) throws Exception {
            ListDataQualityScansResponseBodyPageInfo self = new ListDataQualityScansResponseBodyPageInfo();
            return TeaModel.build(map, self);
        }

        public ListDataQualityScansResponseBodyPageInfo setDataQualityScans(java.util.List<ListDataQualityScansResponseBodyPageInfoDataQualityScans> dataQualityScans) {
            this.dataQualityScans = dataQualityScans;
            return this;
        }
        public java.util.List<ListDataQualityScansResponseBodyPageInfoDataQualityScans> getDataQualityScans() {
            return this.dataQualityScans;
        }

        public ListDataQualityScansResponseBodyPageInfo setPageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Integer getPageNumber() {
            return this.pageNumber;
        }

        public ListDataQualityScansResponseBodyPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListDataQualityScansResponseBodyPageInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
