// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.das20200116.models;

import com.aliyun.tea.*;

public class CreateCloudBenchTasksRequest extends TeaModel {
    /**
     * <p>The total number of stress testing tasks to create. Valid values: <strong>0</strong> to <strong>30</strong>. Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Amount")
    public String amount;

    /**
     * <p>The ID of the backup set. You can obtain the ID by calling the <a href="https://help.aliyun.com/document_detail/26273.html">DescribeBackups</a> operation.</p>
     * 
     * <strong>example:</strong>
     * <p>229132</p>
     */
    @NameInMap("BackupId")
    public String backupId;

    /**
     * <p>The time of the backup. Specify the time in the ISO 8601 standard in the yyyy-MM-ddTHH:mm:ssZ format. The time must be in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2021-04-23T13:22:14Z</p>
     */
    @NameInMap("BackupTime")
    public String backupTime;

    /**
     * <p>The type of the stress testing machine. Valid values:</p>
     * <ul>
     * <li><strong>ECS</strong>: You must prepare a <a href="https://help.aliyun.com/document_detail/64905.html">database gateway</a> by yourself.</li>
     * <li><strong>DAS_ECS</strong>: An ECS instance automatically purchased and deployed by DAS.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ECS</p>
     */
    @NameInMap("ClientType")
    public String clientType;

    /**
     * <p>The description of the stress testing task.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-das-bench-0501</p>
     * 
     * <strong>if can be null:</strong>
     * <p>false</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The endpoint of the target instance. Only ApsaraDB RDS for MySQL and PolarDB for MySQL instances are supported.</p>
     * <blockquote>
     * <p>This parameter is valid only when <strong>DstType</strong> is set to <strong>ConnectionString</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>rm-de21209****.mysql.rds.aliyuncs.com</p>
     */
    @NameInMap("DstConnectionString")
    public String dstConnectionString;

    /**
     * <p>The ID of the target instance. Only ApsaraDB RDS for MySQL and PolarDB for MySQL instances are supported. You can invoke the <a href="https://help.aliyun.com/document_detail/202857.html">GetInstanceInspections</a> operation to obtain the instance ID.</p>
     * <blockquote>
     * <p>This parameter is required when <strong>DstType</strong> is set to <strong>Instance</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>rm-2ze1jdv45i7l6****</p>
     */
    @NameInMap("DstInstanceId")
    public String dstInstanceId;

    /**
     * <p>The port of the target instance.</p>
     * <blockquote>
     * <p>This parameter is valid only when <strong>DstType</strong> is set to <strong>ConnectionString</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>3306</p>
     */
    @NameInMap("DstPort")
    public String dstPort;

    /**
     * <p>The privileged account of the target instance.</p>
     * 
     * <strong>example:</strong>
     * <p>root</p>
     */
    @NameInMap("DstSuperAccount")
    public String dstSuperAccount;

    /**
     * <p>The password of the privileged account of the target instance.</p>
     * 
     * <strong>example:</strong>
     * <p>test123</p>
     */
    @NameInMap("DstSuperPassword")
    public String dstSuperPassword;

    /**
     * <p>The type of the target instance. Valid values:</p>
     * <ul>
     * <li><strong>Instance</strong> (default): The instance ID.</li>
     * <li><strong>ConnectionString</strong>: The endpoint of the instance.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Instance</p>
     */
    @NameInMap("DstType")
    public String dstType;

    /**
     * <p>The specifications of the DTS migration task. You can invoke the <a href="https://help.aliyun.com/document_detail/230669.html">DescribeCloudbenchTask</a> operation to obtain the specifications.</p>
     * <blockquote>
     * <p>The stress testing task requires migrating the benchmark data from the source instance to the target instance first. This parameter is required when you create a DTS task.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>medium</p>
     */
    @NameInMap("DtsJobClass")
    public String dtsJobClass;

    /**
     * <p>The ID of the DTS migration task. You can obtain the ID by calling the <a href="https://help.aliyun.com/document_detail/208399.html">ConfigureDtsJob</a> operation.</p>
     * <blockquote>
     * <p>This parameter is required when a DTS task has been created in the DTS console.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>23127</p>
     */
    @NameInMap("DtsJobId")
    public String dtsJobId;

    /**
     * <p>The state of the stress testing task after it ends. Valid values:</p>
     * <ul>
     * <li><strong>WAIT_TARGET</strong>: Prepare the target instance for stress testing.</li>
     * <li><strong>WAIT_DBGATEWAY</strong>: Prepare the stress testing deployment.</li>
     * <li><strong>WAIT_SQL</strong>: Prepare full SQL statements.</li>
     * <li><strong>WAIT_LOGIC</strong>: Prepare to start traffic replay.</li>
     * </ul>
     * <blockquote>
     * <p>After the stress testing task reaches the state specified by EndState, the task directly enters the completed state.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>WAIT_TARGET</p>
     */
    @NameInMap("EndState")
    public String endState;

    /**
     * <p>The VPC ID of the database gateway.</p>
     * <blockquote>
     * <p>This parameter is required when <strong>ClientType</strong> is set to <strong>ECS</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>vpc-t4nsnwvpbc1h76ja4****</p>
     */
    @NameInMap("GatewayVpcId")
    public String gatewayVpcId;

    /**
     * <p>The IP address or domain name of the database gateway.</p>
     * <blockquote>
     * <p>This parameter is required when <strong>ClientType</strong> is set to <strong>ECS</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>172.30.XX.XX</p>
     */
    @NameInMap("GatewayVpcIp")
    public String gatewayVpcIp;

    /**
     * <p>The replay speed of the traffic from the source instance on the target instance. The replay speed must be a positive integer. Valid values: <strong>1</strong> to <strong>30</strong>. Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Rate")
    public String rate;

    /**
     * <p>The duration of the stress testing task, in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>86400000</p>
     */
    @NameInMap("RequestDuration")
    public String requestDuration;

    /**
     * <p>The end time of the stress testing task. The time is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1608888296001</p>
     */
    @NameInMap("RequestEndTime")
    public String requestEndTime;

    /**
     * <p>The start time of the stress testing task. The time is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1608888296000</p>
     */
    @NameInMap("RequestStartTime")
    public String requestStartTime;

    /**
     * <p>The duration of the generated stress testing, in milliseconds.</p>
     * <blockquote>
     * <p>This parameter is required when <strong>TaskType</strong> is set to <strong>smart pressure test</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>86400000</p>
     */
    @NameInMap("SmartPressureTime")
    public String smartPressureTime;

    /**
     * <p>Instance ID of the source instance. Only ApsaraDB RDS for MySQL and PolarDB for MySQL instances are supported. You can obtain instance ID by calling the <a href="https://help.aliyun.com/document_detail/202857.html">GetInstanceInspections</a> operation.</p>
     * <blockquote>
     * <p>This parameter is required when <strong>DstType</strong> is set to <strong>Instance</strong>.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-2ze1jdv45i7l6****</p>
     */
    @NameInMap("SrcInstanceId")
    public String srcInstanceId;

    /**
     * <p>A reserved parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("SrcPublicIp")
    public String srcPublicIp;

    /**
     * <p>The privileged account of the source instance. Valid value: <strong>admin</strong>.</p>
     * <blockquote>
     * <p>This parameter is required when <strong>DstType</strong> is set to <strong>Instance</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>admin</p>
     */
    @NameInMap("SrcSuperAccount")
    public String srcSuperAccount;

    /**
     * <p>The password of the privileged account of the source instance.</p>
     * <blockquote>
     * <p>This parameter is required when <strong>DstType</strong> is set to <strong>Instance</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>test123</p>
     */
    @NameInMap("SrcSuperPassword")
    public String srcSuperPassword;

    /**
     * <p>The type of the stress testing task. Valid values:</p>
     * <ul>
     * <li><strong>pressure test</strong> (default): Intelligent stress testing. Traffic captured from the target instance is replayed on the destination instance at the maximum speed supported by the destination instance specifications.</li>
     * <li><strong>smart pressure test</strong>: Generated stress testing. Traffic captured from the target instance over a short period is analyzed and learned to generate traffic that maintains the same business model and traffic distribution as the original traffic for continuous stress testing. This reduces the time required to collect data from the target instance and lowers storage costs and performance overhead.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pressure test</p>
     */
    @NameInMap("TaskType")
    public String taskType;

    /**
     * <p>The temporary directory generated for stress testing.</p>
     * 
     * <strong>example:</strong>
     * <p>/tmp/bench/</p>
     */
    @NameInMap("WorkDir")
    public String workDir;

    public static CreateCloudBenchTasksRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateCloudBenchTasksRequest self = new CreateCloudBenchTasksRequest();
        return TeaModel.build(map, self);
    }

    public CreateCloudBenchTasksRequest setAmount(String amount) {
        this.amount = amount;
        return this;
    }
    public String getAmount() {
        return this.amount;
    }

    public CreateCloudBenchTasksRequest setBackupId(String backupId) {
        this.backupId = backupId;
        return this;
    }
    public String getBackupId() {
        return this.backupId;
    }

    public CreateCloudBenchTasksRequest setBackupTime(String backupTime) {
        this.backupTime = backupTime;
        return this;
    }
    public String getBackupTime() {
        return this.backupTime;
    }

    public CreateCloudBenchTasksRequest setClientType(String clientType) {
        this.clientType = clientType;
        return this;
    }
    public String getClientType() {
        return this.clientType;
    }

    public CreateCloudBenchTasksRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateCloudBenchTasksRequest setDstConnectionString(String dstConnectionString) {
        this.dstConnectionString = dstConnectionString;
        return this;
    }
    public String getDstConnectionString() {
        return this.dstConnectionString;
    }

    public CreateCloudBenchTasksRequest setDstInstanceId(String dstInstanceId) {
        this.dstInstanceId = dstInstanceId;
        return this;
    }
    public String getDstInstanceId() {
        return this.dstInstanceId;
    }

    public CreateCloudBenchTasksRequest setDstPort(String dstPort) {
        this.dstPort = dstPort;
        return this;
    }
    public String getDstPort() {
        return this.dstPort;
    }

    public CreateCloudBenchTasksRequest setDstSuperAccount(String dstSuperAccount) {
        this.dstSuperAccount = dstSuperAccount;
        return this;
    }
    public String getDstSuperAccount() {
        return this.dstSuperAccount;
    }

    public CreateCloudBenchTasksRequest setDstSuperPassword(String dstSuperPassword) {
        this.dstSuperPassword = dstSuperPassword;
        return this;
    }
    public String getDstSuperPassword() {
        return this.dstSuperPassword;
    }

    public CreateCloudBenchTasksRequest setDstType(String dstType) {
        this.dstType = dstType;
        return this;
    }
    public String getDstType() {
        return this.dstType;
    }

    public CreateCloudBenchTasksRequest setDtsJobClass(String dtsJobClass) {
        this.dtsJobClass = dtsJobClass;
        return this;
    }
    public String getDtsJobClass() {
        return this.dtsJobClass;
    }

    public CreateCloudBenchTasksRequest setDtsJobId(String dtsJobId) {
        this.dtsJobId = dtsJobId;
        return this;
    }
    public String getDtsJobId() {
        return this.dtsJobId;
    }

    public CreateCloudBenchTasksRequest setEndState(String endState) {
        this.endState = endState;
        return this;
    }
    public String getEndState() {
        return this.endState;
    }

    public CreateCloudBenchTasksRequest setGatewayVpcId(String gatewayVpcId) {
        this.gatewayVpcId = gatewayVpcId;
        return this;
    }
    public String getGatewayVpcId() {
        return this.gatewayVpcId;
    }

    public CreateCloudBenchTasksRequest setGatewayVpcIp(String gatewayVpcIp) {
        this.gatewayVpcIp = gatewayVpcIp;
        return this;
    }
    public String getGatewayVpcIp() {
        return this.gatewayVpcIp;
    }

    public CreateCloudBenchTasksRequest setRate(String rate) {
        this.rate = rate;
        return this;
    }
    public String getRate() {
        return this.rate;
    }

    public CreateCloudBenchTasksRequest setRequestDuration(String requestDuration) {
        this.requestDuration = requestDuration;
        return this;
    }
    public String getRequestDuration() {
        return this.requestDuration;
    }

    public CreateCloudBenchTasksRequest setRequestEndTime(String requestEndTime) {
        this.requestEndTime = requestEndTime;
        return this;
    }
    public String getRequestEndTime() {
        return this.requestEndTime;
    }

    public CreateCloudBenchTasksRequest setRequestStartTime(String requestStartTime) {
        this.requestStartTime = requestStartTime;
        return this;
    }
    public String getRequestStartTime() {
        return this.requestStartTime;
    }

    public CreateCloudBenchTasksRequest setSmartPressureTime(String smartPressureTime) {
        this.smartPressureTime = smartPressureTime;
        return this;
    }
    public String getSmartPressureTime() {
        return this.smartPressureTime;
    }

    public CreateCloudBenchTasksRequest setSrcInstanceId(String srcInstanceId) {
        this.srcInstanceId = srcInstanceId;
        return this;
    }
    public String getSrcInstanceId() {
        return this.srcInstanceId;
    }

    public CreateCloudBenchTasksRequest setSrcPublicIp(String srcPublicIp) {
        this.srcPublicIp = srcPublicIp;
        return this;
    }
    public String getSrcPublicIp() {
        return this.srcPublicIp;
    }

    public CreateCloudBenchTasksRequest setSrcSuperAccount(String srcSuperAccount) {
        this.srcSuperAccount = srcSuperAccount;
        return this;
    }
    public String getSrcSuperAccount() {
        return this.srcSuperAccount;
    }

    public CreateCloudBenchTasksRequest setSrcSuperPassword(String srcSuperPassword) {
        this.srcSuperPassword = srcSuperPassword;
        return this;
    }
    public String getSrcSuperPassword() {
        return this.srcSuperPassword;
    }

    public CreateCloudBenchTasksRequest setTaskType(String taskType) {
        this.taskType = taskType;
        return this;
    }
    public String getTaskType() {
        return this.taskType;
    }

    public CreateCloudBenchTasksRequest setWorkDir(String workDir) {
        this.workDir = workDir;
        return this;
    }
    public String getWorkDir() {
        return this.workDir;
    }

}
