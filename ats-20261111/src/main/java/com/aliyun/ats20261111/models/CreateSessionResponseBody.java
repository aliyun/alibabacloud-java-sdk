// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class CreateSessionResponseBody extends TeaModel {
    /**
     * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Data")
    public CreateSessionResponseBodyData data;

    /**
     * <p>请求的唯一标识，可用于定位本次调用。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateSessionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateSessionResponseBody self = new CreateSessionResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateSessionResponseBody setData(CreateSessionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateSessionResponseBodyData getData() {
        return this.data;
    }

    public CreateSessionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class CreateSessionResponseBodyData extends TeaModel {
        /**
         * <p>是否归档。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Archived")
        public Boolean archived;

        /**
         * <p>会话归档时间。仅在已归档且有时间记录时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-11T00:00:00Z</p>
         */
        @NameInMap("ArchivedAt")
        public String archivedAt;

        /**
         * <p>创建时刻，示例使用 ISO 8601 格式。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-11T00:00:00Z</p>
         */
        @NameInMap("CreatedAt")
        public String createdAt;

        /**
         * <p>当前生命周期版本标签。归档或删除前原样回传，保留标签内的引号。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;lifecycle-1&quot;</p>
         */
        @NameInMap("LifecycleETag")
        public String lifecycleETag;

        /**
         * <p>会话的新任务使用的模型档位。无法确定时省略。</p>
         * 
         * <strong>example:</strong>
         * <p>fast</p>
         */
        @NameInMap("ModelTier")
        public String modelTier;

        /**
         * <p>修订版本。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Revision")
        public Long revision;

        /**
         * <p>会话 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>b2a5b118-684c-513f-80c0-5265081790a8</p>
         */
        @NameInMap("SessionId")
        public String sessionId;

        /**
         * <p>会话的新任务使用的思考选项。无法确定时省略。</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("ThinkingOption")
        public String thinkingOption;

        /**
         * <p>标题。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>登录回归</p>
         */
        @NameInMap("Title")
        public String title;

        /**
         * <p>更新时刻，示例使用 ISO 8601 格式。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-11T00:00:00Z</p>
         */
        @NameInMap("UpdatedAt")
        public String updatedAt;

        public static CreateSessionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateSessionResponseBodyData self = new CreateSessionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateSessionResponseBodyData setArchived(Boolean archived) {
            this.archived = archived;
            return this;
        }
        public Boolean getArchived() {
            return this.archived;
        }

        public CreateSessionResponseBodyData setArchivedAt(String archivedAt) {
            this.archivedAt = archivedAt;
            return this;
        }
        public String getArchivedAt() {
            return this.archivedAt;
        }

        public CreateSessionResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public CreateSessionResponseBodyData setLifecycleETag(String lifecycleETag) {
            this.lifecycleETag = lifecycleETag;
            return this;
        }
        public String getLifecycleETag() {
            return this.lifecycleETag;
        }

        public CreateSessionResponseBodyData setModelTier(String modelTier) {
            this.modelTier = modelTier;
            return this;
        }
        public String getModelTier() {
            return this.modelTier;
        }

        public CreateSessionResponseBodyData setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

        public CreateSessionResponseBodyData setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public CreateSessionResponseBodyData setThinkingOption(String thinkingOption) {
            this.thinkingOption = thinkingOption;
            return this;
        }
        public String getThinkingOption() {
            return this.thinkingOption;
        }

        public CreateSessionResponseBodyData setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

        public CreateSessionResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

}
