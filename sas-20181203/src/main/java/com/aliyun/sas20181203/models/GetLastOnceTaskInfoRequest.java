// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetLastOnceTaskInfoRequest extends TeaModel {
    /**
     * <p>The ID of the member accounts in the resource folder, which is an Alibaba Cloud account ID.</p>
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
     * <p>The source of the added task.</p>
     * 
     * <strong>example:</strong>
     * <p>console_batch</p>
     */
    @NameInMap("Source")
    public String source;

    /**
     * <p>The task name. Valid values:</p>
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
     * <li><strong>VUL_CHECK_TASK</strong>: vulnerability scanning node.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ASSETS_COLLECTION</p>
     */
    @NameInMap("TaskName")
    public String taskName;

    /**
     * <p>The task type. Valid values:</p>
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
     * <li><strong>VUL_CHECK_TASK</strong>: vulnerability scanning node.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ASSETS_COLLECTION</p>
     */
    @NameInMap("TaskType")
    public String taskType;

    public static GetLastOnceTaskInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        GetLastOnceTaskInfoRequest self = new GetLastOnceTaskInfoRequest();
        return TeaModel.build(map, self);
    }

    public GetLastOnceTaskInfoRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public GetLastOnceTaskInfoRequest setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public GetLastOnceTaskInfoRequest setTaskName(String taskName) {
        this.taskName = taskName;
        return this;
    }
    public String getTaskName() {
        return this.taskName;
    }

    public GetLastOnceTaskInfoRequest setTaskType(String taskType) {
        this.taskType = taskType;
        return this;
    }
    public String getTaskType() {
        return this.taskType;
    }

}
