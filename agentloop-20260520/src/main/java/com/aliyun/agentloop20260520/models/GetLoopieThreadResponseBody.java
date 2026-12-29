// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class GetLoopieThreadResponseBody extends TeaModel {
    /**
     * <p>The thread attributes. For a global assistant thread, the entry_type is global_assistant. The agentspace and business_region fields represent the business workspace and region, respectively.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;agentspace&quot;:&quot;demo-space&quot;,&quot;entry_type&quot;:&quot;global_assistant&quot;,&quot;business_region&quot;:&quot;cn-beijing&quot;}</p>
     */
    @NameInMap("attributes")
    public java.util.Map<String, String> attributes;

    /**
     * <p>The time when the thread was created.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-01T08:00:00Z</p>
     */
    @NameInMap("createTime")
    public String createTime;

    /**
     * <p>The unique identifier of the request, which is used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>7B6B5D4C-3F28-4AE2-9BCF-98B4A7A3C211</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The thread status, such as active or archived. The status of a thread with completed conversations may be archived. If the status is not set, this field may be empty.</p>
     * 
     * <strong>example:</strong>
     * <p>active</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The thread ID.</p>
     * 
     * <strong>example:</strong>
     * <p>thread-abc123</p>
     */
    @NameInMap("threadId")
    public String threadId;

    /**
     * <p>The thread title.</p>
     * 
     * <strong>example:</strong>
     * <p>Query dataset</p>
     */
    @NameInMap("title")
    public String title;

    /**
     * <p>The time when the thread was last updated.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-01T08:05:00Z</p>
     */
    @NameInMap("updateTime")
    public String updateTime;

    /**
     * <p>The project and workspace information associated with the thread.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;project&quot;:&quot;demo-project&quot;,&quot;workspace&quot;:&quot;demo-workspace&quot;}</p>
     */
    @NameInMap("variables")
    public GetLoopieThreadResponseBodyVariables variables;

    /**
     * <p>The thread version number. The server generates this value when a thread is created or updated. The value may be a 19-digit integer. Read this value as a 64-bit signed integer.</p>
     * 
     * <strong>example:</strong>
     * <p>1796112300000000000</p>
     */
    @NameInMap("version")
    public Long version;

    public static GetLoopieThreadResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetLoopieThreadResponseBody self = new GetLoopieThreadResponseBody();
        return TeaModel.build(map, self);
    }

    public GetLoopieThreadResponseBody setAttributes(java.util.Map<String, String> attributes) {
        this.attributes = attributes;
        return this;
    }
    public java.util.Map<String, String> getAttributes() {
        return this.attributes;
    }

    public GetLoopieThreadResponseBody setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public GetLoopieThreadResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetLoopieThreadResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public GetLoopieThreadResponseBody setThreadId(String threadId) {
        this.threadId = threadId;
        return this;
    }
    public String getThreadId() {
        return this.threadId;
    }

    public GetLoopieThreadResponseBody setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

    public GetLoopieThreadResponseBody setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    public String getUpdateTime() {
        return this.updateTime;
    }

    public GetLoopieThreadResponseBody setVariables(GetLoopieThreadResponseBodyVariables variables) {
        this.variables = variables;
        return this;
    }
    public GetLoopieThreadResponseBodyVariables getVariables() {
        return this.variables;
    }

    public GetLoopieThreadResponseBody setVersion(Long version) {
        this.version = version;
        return this;
    }
    public Long getVersion() {
        return this.version;
    }

    public static class GetLoopieThreadResponseBodyVariables extends TeaModel {
        /**
         * <p>The project name.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-project</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The workspace name.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-workspace</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static GetLoopieThreadResponseBodyVariables build(java.util.Map<String, ?> map) throws Exception {
            GetLoopieThreadResponseBodyVariables self = new GetLoopieThreadResponseBodyVariables();
            return TeaModel.build(map, self);
        }

        public GetLoopieThreadResponseBodyVariables setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public GetLoopieThreadResponseBodyVariables setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

}
