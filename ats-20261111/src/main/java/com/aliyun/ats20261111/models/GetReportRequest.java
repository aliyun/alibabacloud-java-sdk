// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class GetReportRequest extends TeaModel {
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
    public GetReportRequestTaskRef taskRef;

    /**
     * <p>工作空间 ID。使用目标工作空间的标识，可从 ListWorkspaces 的返回结果获取。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>de608ced-5ecb-5e84-bb6a-ce3147af80f9</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static GetReportRequest build(java.util.Map<String, ?> map) throws Exception {
        GetReportRequest self = new GetReportRequest();
        return TeaModel.build(map, self);
    }

    public GetReportRequest setReportId(String reportId) {
        this.reportId = reportId;
        return this;
    }
    public String getReportId() {
        return this.reportId;
    }

    public GetReportRequest setRevision(Long revision) {
        this.revision = revision;
        return this;
    }
    public Long getRevision() {
        return this.revision;
    }

    public GetReportRequest setTaskRef(GetReportRequestTaskRef taskRef) {
        this.taskRef = taskRef;
        return this;
    }
    public GetReportRequestTaskRef getTaskRef() {
        return this.taskRef;
    }

    public GetReportRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static class GetReportRequestTaskRef extends TeaModel {
        /**
         * <p>业务任务 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>63921e09-38ec-515f-b50f-7c914f1f10e0</p>
         */
        @NameInMap("BusinessTaskId")
        public String businessTaskId;

        /**
         * <p>对话 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>f82b63b0-3703-54e8-9fde-1b967ef09b8e</p>
         */
        @NameInMap("ConversationId")
        public String conversationId;

        /**
         * <p>所引用资源的标识，须与引用类型匹配。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>类型。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>testing_task</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetReportRequestTaskRef build(java.util.Map<String, ?> map) throws Exception {
            GetReportRequestTaskRef self = new GetReportRequestTaskRef();
            return TeaModel.build(map, self);
        }

        public GetReportRequestTaskRef setBusinessTaskId(String businessTaskId) {
            this.businessTaskId = businessTaskId;
            return this;
        }
        public String getBusinessTaskId() {
            return this.businessTaskId;
        }

        public GetReportRequestTaskRef setConversationId(String conversationId) {
            this.conversationId = conversationId;
            return this;
        }
        public String getConversationId() {
            return this.conversationId;
        }

        public GetReportRequestTaskRef setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetReportRequestTaskRef setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
