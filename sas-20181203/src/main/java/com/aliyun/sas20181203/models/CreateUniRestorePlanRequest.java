// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateUniRestorePlanRequest extends TeaModel {
    /**
     * <p>The name of the database.</p>
     * 
     * <strong>example:</strong>
     * <p>qtc</p>
     */
    @NameInMap("Database")
    public String database;

    /**
     * <p>The unique identifier of the database backup client on the target server for restoration.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeUniBackupDatabase~~">DescribeUniBackupDatabase</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>ac457b30598d11ed800000163e02****</p>
     */
    @NameInMap("InstanceUuid")
    public String instanceUuid;

    /**
     * <p>The ID of the database anti-ransomware backup policy.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeUniBackupPolicies~~">DescribeUniBackupPolicies</a> operation to obtain this parameter.</p>
     * </blockquote>
     * <p>Before you call this operation, complete the following steps in sequence:</p>
     * <ol>
     * <li>Install the Security Center agent on the ECS instance and deploy a MySQL, Oracle, or MSSQL database.</li>
     * <li>Call the StartDiscoverDatabaseTask operation to discover the database.</li>
     * <li>Call the CreateUniBackupPolicy operation to create a backup policy and obtain the PolicyId.</li>
     * <li>Wait for the policy to complete at least one successful backup.</li>
     * </ol>
     * <p>Dependency sequence: Database and agent preparation → Database discovery → Backup policy creation → Successful backup → Restoration plan creation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123</p>
     */
    @NameInMap("PolicyId")
    public Long policyId;

    /**
     * <p>The <strong>reset_scn</strong> value of the selected record in the queried restorable points in time for an Oracle database backup.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeUniRecoverableList~~">DescribeUniRecoverableList</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>925702.0</p>
     */
    @NameInMap("ResetScn")
    public String resetScn;

    /**
     * <p>The <strong>reset_time</strong> value of the selected record in the queried restorable points in time for an Oracle database backup.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeUniRecoverableList~~">DescribeUniRecoverableList</a> operation to obtain this parameter. The format is YYYY-MM-DD HH:mm:ss.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>2022-10-29 01:06:24</p>
     */
    @NameInMap("ResetTime")
    public String resetTime;

    /**
     * <p>The ID of the member accounts (Alibaba Cloud account) in the resource folder.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The database restoration information when the restored database type is MSSQL. The value is a JSON string that contains the following fields:</p>
     * <ul>
     * <li><strong>name</strong>: The name of the database.</li>
     * <li><strong>files</strong>: The path of the database files.<blockquote>
     * <p>You can call the <a href="~~DescribeUniRecoverableList~~">DescribeUniRecoverableList</a> operation to obtain this parameter.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;files&quot;: {&quot;qtc&quot;:&quot;F:\\database\\qtc.mdf&quot;,&quot;qtc_log&quot;:&quot;F:\\database\\qtc_0.ldf&quot;},
     * &quot;name&quot;:&quot;qtc&quot;}</p>
     */
    @NameInMap("RestoreInfo")
    public String restoreInfo;

    /**
     * <p>The restoration point in time.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeRestorePlans~~">DescribeRestorePlans</a> operation to obtain this parameter. The value is a UNIX timestamp in milliseconds.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1656957664000</p>
     */
    @NameInMap("TimePoint")
    public Long timePoint;

    public static CreateUniRestorePlanRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateUniRestorePlanRequest self = new CreateUniRestorePlanRequest();
        return TeaModel.build(map, self);
    }

    public CreateUniRestorePlanRequest setDatabase(String database) {
        this.database = database;
        return this;
    }
    public String getDatabase() {
        return this.database;
    }

    public CreateUniRestorePlanRequest setInstanceUuid(String instanceUuid) {
        this.instanceUuid = instanceUuid;
        return this;
    }
    public String getInstanceUuid() {
        return this.instanceUuid;
    }

    public CreateUniRestorePlanRequest setPolicyId(Long policyId) {
        this.policyId = policyId;
        return this;
    }
    public Long getPolicyId() {
        return this.policyId;
    }

    public CreateUniRestorePlanRequest setResetScn(String resetScn) {
        this.resetScn = resetScn;
        return this;
    }
    public String getResetScn() {
        return this.resetScn;
    }

    public CreateUniRestorePlanRequest setResetTime(String resetTime) {
        this.resetTime = resetTime;
        return this;
    }
    public String getResetTime() {
        return this.resetTime;
    }

    public CreateUniRestorePlanRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public CreateUniRestorePlanRequest setRestoreInfo(String restoreInfo) {
        this.restoreInfo = restoreInfo;
        return this;
    }
    public String getRestoreInfo() {
        return this.restoreInfo;
    }

    public CreateUniRestorePlanRequest setTimePoint(Long timePoint) {
        this.timePoint = timePoint;
        return this;
    }
    public Long getTimePoint() {
        return this.timePoint;
    }

}
