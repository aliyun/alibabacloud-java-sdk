// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.das20200116.models;

import com.aliyun.tea.*;

public class GetInstanceInspectionsResponseBody extends TeaModel {
    /**
     * <p>The returned status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The details.</p>
     */
    @NameInMap("Data")
    public GetInstanceInspectionsResponseBodyData data;

    /**
     * <p>The returned message.</p>
     * <blockquote>
     * <p>If the request is successful, Successful is returned. If the request fails, an error message such as an error code is returned.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>Successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>B6D17591-B48B-4D31-9CD6-9B9796B2****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Specifies whether the request was successful. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Successful.</li>
     * <li><strong>false</strong>: Failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public String success;

    public static GetInstanceInspectionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetInstanceInspectionsResponseBody self = new GetInstanceInspectionsResponseBody();
        return TeaModel.build(map, self);
    }

    public GetInstanceInspectionsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetInstanceInspectionsResponseBody setData(GetInstanceInspectionsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetInstanceInspectionsResponseBodyData getData() {
        return this.data;
    }

    public GetInstanceInspectionsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetInstanceInspectionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetInstanceInspectionsResponseBody setSuccess(String success) {
        this.success = success;
        return this;
    }
    public String getSuccess() {
        return this.success;
    }

    public static class GetInstanceInspectionsResponseBodyDataListAutoFunction extends TeaModel {
        /**
         * <p>The auto index creation and deletion status. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Disabled.</li>
         * <li><strong>1</strong>: Enabled.</li>
         * <li><strong>2</strong>: Not supported.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("AutoIndex")
        public Integer autoIndex;

        /**
         * <p>The automatic SQL throttling status. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Disabled.</li>
         * <li><strong>1</strong>: Enabled.</li>
         * <li><strong>2</strong>: Not supported.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("AutoLimitedSql")
        public Integer autoLimitedSql;

        /**
         * <p>The automatic fragment reclamation status. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Disabled.</li>
         * <li><strong>1</strong>: Enabled.</li>
         * <li><strong>2</strong>: Not supported.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("AutoResourceOptimize")
        public Integer autoResourceOptimize;

        /**
         * <p>The automatic elastic scaling status. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Disabled.</li>
         * <li><strong>1</strong>: Enabled.</li>
         * <li><strong>2</strong>: Not supported.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("AutoScale")
        public Integer autoScale;

        /**
         * <p>The event subscription status. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Disabled.</li>
         * <li><strong>1</strong>: Enabled.</li>
         * <li><strong>2</strong>: Not supported.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("EventSubscription")
        public Integer eventSubscription;

        public static GetInstanceInspectionsResponseBodyDataListAutoFunction build(java.util.Map<String, ?> map) throws Exception {
            GetInstanceInspectionsResponseBodyDataListAutoFunction self = new GetInstanceInspectionsResponseBodyDataListAutoFunction();
            return TeaModel.build(map, self);
        }

        public GetInstanceInspectionsResponseBodyDataListAutoFunction setAutoIndex(Integer autoIndex) {
            this.autoIndex = autoIndex;
            return this;
        }
        public Integer getAutoIndex() {
            return this.autoIndex;
        }

        public GetInstanceInspectionsResponseBodyDataListAutoFunction setAutoLimitedSql(Integer autoLimitedSql) {
            this.autoLimitedSql = autoLimitedSql;
            return this;
        }
        public Integer getAutoLimitedSql() {
            return this.autoLimitedSql;
        }

        public GetInstanceInspectionsResponseBodyDataListAutoFunction setAutoResourceOptimize(Integer autoResourceOptimize) {
            this.autoResourceOptimize = autoResourceOptimize;
            return this;
        }
        public Integer getAutoResourceOptimize() {
            return this.autoResourceOptimize;
        }

        public GetInstanceInspectionsResponseBodyDataListAutoFunction setAutoScale(Integer autoScale) {
            this.autoScale = autoScale;
            return this;
        }
        public Integer getAutoScale() {
            return this.autoScale;
        }

        public GetInstanceInspectionsResponseBodyDataListAutoFunction setEventSubscription(Integer eventSubscription) {
            this.eventSubscription = eventSubscription;
            return this;
        }
        public Integer getEventSubscription() {
            return this.eventSubscription;
        }

    }

    public static class GetInstanceInspectionsResponseBodyDataListInstance extends TeaModel {
        /**
         * <p>The account ID. You can obtain the logon account ID on the <strong>Security Settings</strong> page of <strong>Account Management</strong> in the Alibaba Cloud Management Console.</p>
         * 
         * <strong>example:</strong>
         * <p>108398049688****</p>
         */
        @NameInMap("AccountId")
        public String accountId;

        /**
         * <p>The access mode of the instance. Valid values:</p>
         * <ul>
         * <li><strong>standard</strong>: standard access mode.</li>
         * <li><strong>safe</strong>: database proxy mode.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        @NameInMap("Category")
        public String category;

        /**
         * <p>The CPU specifications. For example, a value of 8 indicates 8 CPU cores.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("Cpu")
        public String cpu;

        /**
         * <p>The database engine. Valid values:</p>
         * <ul>
         * <li><strong>MySQL</strong></li>
         * <li><strong>Redis</strong></li>
         * <li><strong>PolarDBMySQL</strong></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>MySQL</p>
         */
        @NameInMap("Engine")
        public String engine;

        /**
         * <p>The database engine version.</p>
         * 
         * <strong>example:</strong>
         * <p>8.0</p>
         */
        @NameInMap("EngineVersion")
        public String engineVersion;

        /**
         * <p>The instance name.</p>
         * 
         * <strong>example:</strong>
         * <p>test-01</p>
         */
        @NameInMap("InstanceAlias")
        public String instanceAlias;

        /**
         * <p>The database service to which the instance belongs. Valid values:</p>
         * <ul>
         * <li><strong>RDS</strong>: cloud instances.</li>
         * <li><strong>ECS</strong>: self-managed instances on ECS instances.</li>
         * <li><strong>IDC</strong>: self-managed instances in data centers.<blockquote>
         * <p>IDC refers to a user data center.</p>
         * </blockquote>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>RDS</p>
         */
        @NameInMap("InstanceArea")
        public String instanceArea;

        /**
         * <p>The instance type.</p>
         * 
         * <strong>example:</strong>
         * <p>rds.mysql.s2.xlarge</p>
         */
        @NameInMap("InstanceClass")
        public String instanceClass;

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-bp10usoc1erj7****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The memory size of the database. Unit: MB.</p>
         * 
         * <strong>example:</strong>
         * <p>32768</p>
         */
        @NameInMap("Memory")
        public Integer memory;

        /**
         * <p>The network type of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>VPC</p>
         */
        @NameInMap("NetworkType")
        public String networkType;

        /**
         * <p>The node ID of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-bp10usoc1erj7****</p>
         */
        @NameInMap("NodeId")
        public String nodeId;

        /**
         * <p>The region ID of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>The storage capacity. Unit: GB.</p>
         * 
         * <strong>example:</strong>
         * <p>150</p>
         */
        @NameInMap("Storage")
        public Integer storage;

        /**
         * <p>The UUID of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>hdm_3063db6792965c080a4bcb6e6304****</p>
         */
        @NameInMap("Uuid")
        public String uuid;

        /**
         * <p>The VPC ID of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1knt7m55z9exoo7****</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        public static GetInstanceInspectionsResponseBodyDataListInstance build(java.util.Map<String, ?> map) throws Exception {
            GetInstanceInspectionsResponseBodyDataListInstance self = new GetInstanceInspectionsResponseBodyDataListInstance();
            return TeaModel.build(map, self);
        }

        public GetInstanceInspectionsResponseBodyDataListInstance setAccountId(String accountId) {
            this.accountId = accountId;
            return this;
        }
        public String getAccountId() {
            return this.accountId;
        }

        public GetInstanceInspectionsResponseBodyDataListInstance setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public GetInstanceInspectionsResponseBodyDataListInstance setCpu(String cpu) {
            this.cpu = cpu;
            return this;
        }
        public String getCpu() {
            return this.cpu;
        }

        public GetInstanceInspectionsResponseBodyDataListInstance setEngine(String engine) {
            this.engine = engine;
            return this;
        }
        public String getEngine() {
            return this.engine;
        }

        public GetInstanceInspectionsResponseBodyDataListInstance setEngineVersion(String engineVersion) {
            this.engineVersion = engineVersion;
            return this;
        }
        public String getEngineVersion() {
            return this.engineVersion;
        }

        public GetInstanceInspectionsResponseBodyDataListInstance setInstanceAlias(String instanceAlias) {
            this.instanceAlias = instanceAlias;
            return this;
        }
        public String getInstanceAlias() {
            return this.instanceAlias;
        }

        public GetInstanceInspectionsResponseBodyDataListInstance setInstanceArea(String instanceArea) {
            this.instanceArea = instanceArea;
            return this;
        }
        public String getInstanceArea() {
            return this.instanceArea;
        }

        public GetInstanceInspectionsResponseBodyDataListInstance setInstanceClass(String instanceClass) {
            this.instanceClass = instanceClass;
            return this;
        }
        public String getInstanceClass() {
            return this.instanceClass;
        }

        public GetInstanceInspectionsResponseBodyDataListInstance setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public GetInstanceInspectionsResponseBodyDataListInstance setMemory(Integer memory) {
            this.memory = memory;
            return this;
        }
        public Integer getMemory() {
            return this.memory;
        }

        public GetInstanceInspectionsResponseBodyDataListInstance setNetworkType(String networkType) {
            this.networkType = networkType;
            return this;
        }
        public String getNetworkType() {
            return this.networkType;
        }

        public GetInstanceInspectionsResponseBodyDataListInstance setNodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }
        public String getNodeId() {
            return this.nodeId;
        }

        public GetInstanceInspectionsResponseBodyDataListInstance setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public GetInstanceInspectionsResponseBodyDataListInstance setStorage(Integer storage) {
            this.storage = storage;
            return this;
        }
        public Integer getStorage() {
            return this.storage;
        }

        public GetInstanceInspectionsResponseBodyDataListInstance setUuid(String uuid) {
            this.uuid = uuid;
            return this;
        }
        public String getUuid() {
            return this.uuid;
        }

        public GetInstanceInspectionsResponseBodyDataListInstance setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class GetInstanceInspectionsResponseBodyDataList extends TeaModel {
        /**
         * <p>The enabling status of autonomy features.</p>
         */
        @NameInMap("AutoFunction")
        public GetInstanceInspectionsResponseBodyDataListAutoFunction autoFunction;

        /**
         * <p>The returned data.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("Data")
        public java.util.Map<String, ?> data;

        /**
         * <p>The DAS Enterprise Edition status. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Disabled.</li>
         * <li><strong>1</strong>: Enabled.</li>
         * <li><strong>2</strong>: Not supported.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("EnableDasPro")
        public Integer enableDasPro;

        /**
         * <p>The end time of the task. The value is a UNIX timestamp in milliseconds.</p>
         * <blockquote>
         * <p>The end time must be later than the start time.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1608888296001</p>
         */
        @NameInMap("EndTime")
        public Long endTime;

        /**
         * <p>The creation time of the task. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1603247192000</p>
         */
        @NameInMap("GmtCreate")
        public Long gmtCreate;

        /**
         * <p>The instance information.</p>
         */
        @NameInMap("Instance")
        public GetInstanceInspectionsResponseBodyDataListInstance instance;

        /**
         * <p>The inspection score.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Score")
        public Integer score;

        /**
         * <p>The details of score deductions.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;BigTable&quot;: {
         *         &quot;score&quot;: -8,
         *         &quot;metric&quot;: &quot;BigTable&quot;,
         *         &quot;module&quot;: &quot;InstanceStorage&quot;
         *     },
         *     &quot;SlowLogDanger&quot;: {
         *         &quot;score&quot;: -30,
         *         &quot;metric&quot;: &quot;SlowLogDanger&quot;,
         *         &quot;module&quot;: &quot;InstanceSql&quot;
         *     },
         *     &quot;ThreadRunningWarning&quot;: {
         *         &quot;score&quot;: -3,
         *         &quot;metric&quot;: &quot;ThreadRunningWarning&quot;,
         *         &quot;module&quot;: &quot;ThreadRunning&quot;
         *     }
         * }</p>
         */
        @NameInMap("ScoreMap")
        public java.util.Map<String, ?> scoreMap;

        /**
         * <p>The start time of the task. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1608888296000</p>
         */
        @NameInMap("StartTime")
        public Long startTime;

        /**
         * <p>The inspection task status. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Pending execution.</li>
         * <li><strong>1</strong>: Executing.</li>
         * <li><strong>2</strong>: Inspection completed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("State")
        public Integer state;

        /**
         * <p>The initiation type of the inspection task. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Automatic.</li>
         * <li><strong>1</strong>: Manual.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("TaskType")
        public Integer taskType;

        public static GetInstanceInspectionsResponseBodyDataList build(java.util.Map<String, ?> map) throws Exception {
            GetInstanceInspectionsResponseBodyDataList self = new GetInstanceInspectionsResponseBodyDataList();
            return TeaModel.build(map, self);
        }

        public GetInstanceInspectionsResponseBodyDataList setAutoFunction(GetInstanceInspectionsResponseBodyDataListAutoFunction autoFunction) {
            this.autoFunction = autoFunction;
            return this;
        }
        public GetInstanceInspectionsResponseBodyDataListAutoFunction getAutoFunction() {
            return this.autoFunction;
        }

        public GetInstanceInspectionsResponseBodyDataList setData(java.util.Map<String, ?> data) {
            this.data = data;
            return this;
        }
        public java.util.Map<String, ?> getData() {
            return this.data;
        }

        public GetInstanceInspectionsResponseBodyDataList setEnableDasPro(Integer enableDasPro) {
            this.enableDasPro = enableDasPro;
            return this;
        }
        public Integer getEnableDasPro() {
            return this.enableDasPro;
        }

        public GetInstanceInspectionsResponseBodyDataList setEndTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }
        public Long getEndTime() {
            return this.endTime;
        }

        public GetInstanceInspectionsResponseBodyDataList setGmtCreate(Long gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        public GetInstanceInspectionsResponseBodyDataList setInstance(GetInstanceInspectionsResponseBodyDataListInstance instance) {
            this.instance = instance;
            return this;
        }
        public GetInstanceInspectionsResponseBodyDataListInstance getInstance() {
            return this.instance;
        }

        public GetInstanceInspectionsResponseBodyDataList setScore(Integer score) {
            this.score = score;
            return this;
        }
        public Integer getScore() {
            return this.score;
        }

        public GetInstanceInspectionsResponseBodyDataList setScoreMap(java.util.Map<String, ?> scoreMap) {
            this.scoreMap = scoreMap;
            return this;
        }
        public java.util.Map<String, ?> getScoreMap() {
            return this.scoreMap;
        }

        public GetInstanceInspectionsResponseBodyDataList setStartTime(Long startTime) {
            this.startTime = startTime;
            return this;
        }
        public Long getStartTime() {
            return this.startTime;
        }

        public GetInstanceInspectionsResponseBodyDataList setState(Integer state) {
            this.state = state;
            return this;
        }
        public Integer getState() {
            return this.state;
        }

        public GetInstanceInspectionsResponseBodyDataList setTaskType(Integer taskType) {
            this.taskType = taskType;
            return this;
        }
        public Integer getTaskType() {
            return this.taskType;
        }

    }

    public static class GetInstanceInspectionsResponseBodyData extends TeaModel {
        /**
         * <p>The list of details.</p>
         */
        @NameInMap("List")
        public java.util.List<GetInstanceInspectionsResponseBodyDataList> list;

        /**
         * <p>The page number. The value must be an integer greater than 0 and less than or equal to the maximum value of the Integer data type. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNo")
        public Long pageNo;

        /**
         * <p>The maximum number of entries per page. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Long pageSize;

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("Total")
        public Long total;

        public static GetInstanceInspectionsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetInstanceInspectionsResponseBodyData self = new GetInstanceInspectionsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetInstanceInspectionsResponseBodyData setList(java.util.List<GetInstanceInspectionsResponseBodyDataList> list) {
            this.list = list;
            return this;
        }
        public java.util.List<GetInstanceInspectionsResponseBodyDataList> getList() {
            return this.list;
        }

        public GetInstanceInspectionsResponseBodyData setPageNo(Long pageNo) {
            this.pageNo = pageNo;
            return this;
        }
        public Long getPageNo() {
            return this.pageNo;
        }

        public GetInstanceInspectionsResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public GetInstanceInspectionsResponseBodyData setTotal(Long total) {
            this.total = total;
            return this;
        }
        public Long getTotal() {
            return this.total;
        }

    }

}
