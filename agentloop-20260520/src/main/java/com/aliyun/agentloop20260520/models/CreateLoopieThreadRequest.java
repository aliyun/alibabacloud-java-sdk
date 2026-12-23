// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class CreateLoopieThreadRequest extends TeaModel {
    /**
     * <p><strong>[Deprecated]</strong> This parameter does not take effect. Specify the AgentSpace to which the session belongs by using attributes.agentspace.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-space</p>
     */
    @NameInMap("agentspace")
    public String agentspace;

    /**
     * <p>The attributes of the session. For a global assistant session, you must set agentspace to the name of the AgentSpace, entry_type to global_assistant, and business_region to the ID of the region where your business is located.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;agentspace&quot;:&quot;demo-space&quot;,&quot;entry_type&quot;:&quot;global_assistant&quot;,&quot;business_region&quot;:&quot;cn-beijing&quot;}</p>
     */
    @NameInMap("attributes")
    public java.util.Map<String, String> attributes;

    /**
     * <p>The title of the session, which helps identify the session in the session list.</p>
     * 
     * <strong>example:</strong>
     * <p>Analyze evaluation results</p>
     */
    @NameInMap("title")
    public String title;

    /**
     * <p>Optional. The workspace and Simple Log Service project associated with the session. You do not need to specify this parameter when you use the global assistant.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;workspace&quot;:&quot;demo-workspace&quot;,&quot;project&quot;:&quot;demo-project&quot;}</p>
     */
    @NameInMap("variables")
    public CreateLoopieThreadRequestVariables variables;

    public static CreateLoopieThreadRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateLoopieThreadRequest self = new CreateLoopieThreadRequest();
        return TeaModel.build(map, self);
    }

    public CreateLoopieThreadRequest setAgentspace(String agentspace) {
        this.agentspace = agentspace;
        return this;
    }
    public String getAgentspace() {
        return this.agentspace;
    }

    public CreateLoopieThreadRequest setAttributes(java.util.Map<String, String> attributes) {
        this.attributes = attributes;
        return this;
    }
    public java.util.Map<String, String> getAttributes() {
        return this.attributes;
    }

    public CreateLoopieThreadRequest setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

    public CreateLoopieThreadRequest setVariables(CreateLoopieThreadRequestVariables variables) {
        this.variables = variables;
        return this;
    }
    public CreateLoopieThreadRequestVariables getVariables() {
        return this.variables;
    }

    public static class CreateLoopieThreadRequestVariables extends TeaModel {
        /**
         * <p>The name of the Simple Log Service project.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-project</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The name of the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-workspace</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static CreateLoopieThreadRequestVariables build(java.util.Map<String, ?> map) throws Exception {
            CreateLoopieThreadRequestVariables self = new CreateLoopieThreadRequestVariables();
            return TeaModel.build(map, self);
        }

        public CreateLoopieThreadRequestVariables setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public CreateLoopieThreadRequestVariables setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

}
