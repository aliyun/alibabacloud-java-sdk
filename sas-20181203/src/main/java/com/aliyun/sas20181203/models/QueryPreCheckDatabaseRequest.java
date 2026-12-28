// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class QueryPreCheckDatabaseRequest extends TeaModel {
    /**
     * <p>The unique identifier of the database backup client on the server.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeUniBackupDatabase~~">DescribeUniBackupDatabase</a> operation to obtain this parameter.</p>
     * </blockquote>
     * <p>You must specify at least one of TaskId and InstanceUuid. If neither is specified, the API returns HTTP 400 with the error code -106.</p>
     * 
     * <strong>example:</strong>
     * <p>ebc895506c6911ed800000163e0e****</p>
     */
    @NameInMap("InstanceUuid")
    public String instanceUuid;

    /**
     * <p>The ID of the member account in the resource directory (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The ID of the database precheck task.</p>
     * <blockquote>
     * <p>You can call the <a href="~~StartPreCheckDatabase~~">StartPreCheckDatabase</a> operation to obtain this parameter.</p>
     * </blockquote>
     * <p>You must specify at least one of TaskId and InstanceUuid. If neither is specified, the API returns HTTP 400 with the error code -106.</p>
     * <p>Call DescribeUniBackupDatabase to obtain the InstanceUuid, and then pass it to StartPreCheckDatabase. The CreateMark returned by StartPreCheckDatabase is the TaskId required for this operation.</p>
     * 
     * <strong>example:</strong>
     * <p>t-000bc9nqwxsbyvod****</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    /**
     * <p>The region ID of the database server.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("UniRegionId")
    public String uniRegionId;

    public static QueryPreCheckDatabaseRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryPreCheckDatabaseRequest self = new QueryPreCheckDatabaseRequest();
        return TeaModel.build(map, self);
    }

    public QueryPreCheckDatabaseRequest setInstanceUuid(String instanceUuid) {
        this.instanceUuid = instanceUuid;
        return this;
    }
    public String getInstanceUuid() {
        return this.instanceUuid;
    }

    public QueryPreCheckDatabaseRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public QueryPreCheckDatabaseRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public QueryPreCheckDatabaseRequest setUniRegionId(String uniRegionId) {
        this.uniRegionId = uniRegionId;
        return this;
    }
    public String getUniRegionId() {
        return this.uniRegionId;
    }

}
