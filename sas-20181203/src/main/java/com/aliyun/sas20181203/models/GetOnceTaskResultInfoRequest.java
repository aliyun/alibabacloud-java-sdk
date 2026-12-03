// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetOnceTaskResultInfoRequest extends TeaModel {
    /**
     * <p>The ID of the member accounts in the resource folder. The member accounts are Alibaba Cloud accounts.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>176618589410****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The ID of the scan task.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>9dfa3a7eb9547781632785b49003****</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    /**
     * <p>The node name. Valid values:</p>
     * <ul>
     * <li><strong>CLIENT_PROBLEM_CHECK</strong>: Client troubleshooting node.</li>
     * <li><strong>CLIENT_DEV_OPS</strong>: Cloud O&amp;M node.</li>
     * <li><strong>ASSET_SECURITY_CHECK</strong>: Asset collection node.</li>
     * <li><strong>ASSETS_COLLECTION</strong>: Asset Fingerprints collection node.</li>
     * <li><strong>IMAGE_SCAN</strong>: Container image scan node.</li>
     * <li><strong>AI_SECURITY_CHECK</strong>: AI asset synchronization node.</li>
     * <li><strong>IDC_PROBE_SCAN</strong>: IDC probe scan node.</li>
     * <li><strong>ATTACK_SURFACE_SCAN</strong>: Attack surface border asset scan node.</li>
     * <li><strong>ASSET_EXPOSURE_SCAN</strong>: Asset exposure scan node.</li>
     * <li><strong>VUL_CHECK_TASK</strong>: Vulnerability scanning node.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ASSETS_COLLECTION</p>
     */
    @NameInMap("TaskName")
    public String taskName;

    /**
     * <p>The node type. Valid values:</p>
     * <ul>
     * <li><strong>CLIENT_PROBLEM_CHECK</strong>: Client troubleshooting node.</li>
     * <li><strong>CLIENT_DEV_OPS</strong>: Cloud O&amp;M node.</li>
     * <li><strong>ASSET_SECURITY_CHECK</strong>: Asset collection node.</li>
     * <li><strong>ASSETS_COLLECTION</strong>: Asset Fingerprints collection node.</li>
     * <li><strong>IMAGE_SCAN</strong>: Container image scan node.</li>
     * <li><strong>AI_SECURITY_CHECK</strong>: AI asset synchronization node.</li>
     * <li><strong>IDC_PROBE_SCAN</strong>: IDC probe scan node.</li>
     * <li><strong>ATTACK_SURFACE_SCAN</strong>: Attack surface border asset scan node.</li>
     * <li><strong>ASSET_EXPOSURE_SCAN</strong>: Asset exposure scan node.</li>
     * <li><strong>VUL_CHECK_TASK</strong>: Vulnerability scanning node.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ASSETS_COLLECTION</p>
     */
    @NameInMap("TaskType")
    public String taskType;

    public static GetOnceTaskResultInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        GetOnceTaskResultInfoRequest self = new GetOnceTaskResultInfoRequest();
        return TeaModel.build(map, self);
    }

    public GetOnceTaskResultInfoRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public GetOnceTaskResultInfoRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public GetOnceTaskResultInfoRequest setTaskName(String taskName) {
        this.taskName = taskName;
        return this;
    }
    public String getTaskName() {
        return this.taskName;
    }

    public GetOnceTaskResultInfoRequest setTaskType(String taskType) {
        this.taskType = taskType;
        return this;
    }
    public String getTaskType() {
        return this.taskType;
    }

}
