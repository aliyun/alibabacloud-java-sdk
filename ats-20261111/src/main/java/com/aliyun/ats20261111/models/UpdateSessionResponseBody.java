// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class UpdateSessionResponseBody extends TeaModel {
    /**
     * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Data")
    public UpdateSessionResponseBodyData data;

    /**
     * <p>请求的唯一标识，可用于定位本次调用。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UpdateSessionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateSessionResponseBody self = new UpdateSessionResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateSessionResponseBody setData(UpdateSessionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateSessionResponseBodyData getData() {
        return this.data;
    }

    public UpdateSessionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class UpdateSessionResponseBodyData extends TeaModel {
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

        public static UpdateSessionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateSessionResponseBodyData self = new UpdateSessionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateSessionResponseBodyData setArchived(Boolean archived) {
            this.archived = archived;
            return this;
        }
        public Boolean getArchived() {
            return this.archived;
        }

        public UpdateSessionResponseBodyData setArchivedAt(String archivedAt) {
            this.archivedAt = archivedAt;
            return this;
        }
        public String getArchivedAt() {
            return this.archivedAt;
        }

        public UpdateSessionResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public UpdateSessionResponseBodyData setLifecycleETag(String lifecycleETag) {
            this.lifecycleETag = lifecycleETag;
            return this;
        }
        public String getLifecycleETag() {
            return this.lifecycleETag;
        }

        public UpdateSessionResponseBodyData setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

        public UpdateSessionResponseBodyData setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public UpdateSessionResponseBodyData setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

        public UpdateSessionResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

}
