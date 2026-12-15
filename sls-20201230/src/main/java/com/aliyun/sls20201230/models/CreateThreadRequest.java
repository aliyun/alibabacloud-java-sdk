// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CreateThreadRequest extends TeaModel {
    /**
     * <p>The custom attributes of the thread. Both keys and values are strings. You can use them to tag the thread or carry business context.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;date&quot;:&quot;2026-08&quot;}</p>
     */
    @NameInMap("attributes")
    public java.util.Map<String, String> attributes;

    /**
     * <p>The thread title. You do not need to specify this parameter during creation. The service automatically generates and maintains the thread title based on the conversation content. To customize the title, call UpdateThread after the thread is created.</p>
     * 
     * <strong>example:</strong>
     * <p>Troubleshoot abnormal order volume</p>
     */
    @NameInMap("title")
    public String title;

    /**
     * <p>The context variables of the thread, which are used to restrict the thread to the specified Simple Log Service resources.</p>
     */
    @NameInMap("variables")
    public CreateThreadRequestVariables variables;

    public static CreateThreadRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateThreadRequest self = new CreateThreadRequest();
        return TeaModel.build(map, self);
    }

    public CreateThreadRequest setAttributes(java.util.Map<String, String> attributes) {
        this.attributes = attributes;
        return this;
    }
    public java.util.Map<String, String> getAttributes() {
        return this.attributes;
    }

    public CreateThreadRequest setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

    public CreateThreadRequest setVariables(CreateThreadRequestVariables variables) {
        this.variables = variables;
        return this;
    }
    public CreateThreadRequestVariables getVariables() {
        return this.variables;
    }

    public static class CreateThreadRequestVariables extends TeaModel {
        /**
         * <p>The name of the Simple Log Service project associated with the thread.</p>
         * 
         * <strong>example:</strong>
         * <p>etl-dev</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The name of the workspace associated with the thread.</p>
         * 
         * <strong>example:</strong>
         * <p>order-workspace</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static CreateThreadRequestVariables build(java.util.Map<String, ?> map) throws Exception {
            CreateThreadRequestVariables self = new CreateThreadRequestVariables();
            return TeaModel.build(map, self);
        }

        public CreateThreadRequestVariables setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public CreateThreadRequestVariables setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

}
