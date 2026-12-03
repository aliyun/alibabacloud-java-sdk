// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class GetReportShrinkRequest extends TeaModel {
    /**
     * <p>报告 ID。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dd16db5f-5870-5714-ba84-04815d924c4b</p>
     */
    @NameInMap("ReportId")
    public String reportId;

    /**
     * <p>修订版本。</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Revision")
    public Long revision;

    /**
     * <p>任务引用。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("TaskRef")
    public String taskRefShrink;

    /**
     * <p>工作空间 ID。使用目标工作空间的标识，可从 ListWorkspaces 的返回结果获取。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>de608ced-5ecb-5e84-bb6a-ce3147af80f9</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static GetReportShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        GetReportShrinkRequest self = new GetReportShrinkRequest();
        return TeaModel.build(map, self);
    }

    public GetReportShrinkRequest setReportId(String reportId) {
        this.reportId = reportId;
        return this;
    }
    public String getReportId() {
        return this.reportId;
    }

    public GetReportShrinkRequest setRevision(Long revision) {
        this.revision = revision;
        return this;
    }
    public Long getRevision() {
        return this.revision;
    }

    public GetReportShrinkRequest setTaskRefShrink(String taskRefShrink) {
        this.taskRefShrink = taskRefShrink;
        return this;
    }
    public String getTaskRefShrink() {
        return this.taskRefShrink;
    }

    public GetReportShrinkRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
