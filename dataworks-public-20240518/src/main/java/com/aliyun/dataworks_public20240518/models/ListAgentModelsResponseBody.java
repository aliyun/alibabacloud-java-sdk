// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListAgentModelsResponseBody extends TeaModel {
    /**
     * <p>The recommended regular chat model available to the current caller in the current region. This recommendation is independent of the workspace&quot;s saved default model and the session&quot;s current model. The field is omitted if no regular chat model is available.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen3.8-max</p>
     */
    @NameInMap("DefaultModelId")
    public String defaultModelId;

    /**
     * <p>The actual maximum page size.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The chat and Fast candidate models on this page that are enabled and authorized for use.</p>
     */
    @NameInMap("Models")
    public java.util.List<ListAgentModelsResponseBodyModels> models;

    /**
     * <p>The token for the next page. This field is omitted on the last page.</p>
     * 
     * <strong>example:</strong>
     * <p>cXdlbjMuOC1tYXg</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>01A0B455-286E-5169-8EEF-D81513AB28ED</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListAgentModelsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAgentModelsResponseBody self = new ListAgentModelsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAgentModelsResponseBody setDefaultModelId(String defaultModelId) {
        this.defaultModelId = defaultModelId;
        return this;
    }
    public String getDefaultModelId() {
        return this.defaultModelId;
    }

    public ListAgentModelsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAgentModelsResponseBody setModels(java.util.List<ListAgentModelsResponseBodyModels> models) {
        this.models = models;
        return this;
    }
    public java.util.List<ListAgentModelsResponseBodyModels> getModels() {
        return this.models;
    }

    public ListAgentModelsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAgentModelsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAgentModelsResponseBodyModelsReasoning extends TeaModel {
        /**
         * <p>This field is returned only when the capability is confirmed. A value of <code>true</code> means you can use <code>none</code> to disable reasoning. A value of <code>false</code> means reasoning cannot be disabled. If the field is omitted, the capability is undeclared.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("CanDisable")
        public Boolean canDisable;

        /**
         * <p>The default reasoning effort level. This field is returned only when an authoritative declaration specifies a default level, and its value is one of the entries in <code>Efforts</code>. If the field is omitted, you cannot infer whether reasoning is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>medium</p>
         */
        @NameInMap("DefaultEffort")
        public String defaultEffort;

        /**
         * <p>The reasoning effort levels supported by the current model. For models that support reasoning only as an on or off setting, the field may be omitted or returned as an empty array. The control values <code>none</code> and <code>default</code> are excluded from the effort levels.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;low&quot;,&quot;medium&quot;,&quot;xhigh&quot;]</p>
         */
        @NameInMap("Efforts")
        public java.util.List<String> efforts;

        /**
         * <p>The capability confirmation status. A value of <code>known</code> means the capability is confirmed. A value of <code>unknown</code> means no authoritative declaration is available. In that case, the response returns only <code>Status</code> for the reasoning capability, leaving support and effort levels undetermined.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>known</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>Indicates whether the model supports reasoning. This field is returned when <code>Status</code> is <code>known</code>. A value of <code>false</code> means the model is confirmed to lack reasoning support. The field is omitted when <code>Status</code> is <code>unknown</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Supported")
        public Boolean supported;

        public static ListAgentModelsResponseBodyModelsReasoning build(java.util.Map<String, ?> map) throws Exception {
            ListAgentModelsResponseBodyModelsReasoning self = new ListAgentModelsResponseBodyModelsReasoning();
            return TeaModel.build(map, self);
        }

        public ListAgentModelsResponseBodyModelsReasoning setCanDisable(Boolean canDisable) {
            this.canDisable = canDisable;
            return this;
        }
        public Boolean getCanDisable() {
            return this.canDisable;
        }

        public ListAgentModelsResponseBodyModelsReasoning setDefaultEffort(String defaultEffort) {
            this.defaultEffort = defaultEffort;
            return this;
        }
        public String getDefaultEffort() {
            return this.defaultEffort;
        }

        public ListAgentModelsResponseBodyModelsReasoning setEfforts(java.util.List<String> efforts) {
            this.efforts = efforts;
            return this;
        }
        public java.util.List<String> getEfforts() {
            return this.efforts;
        }

        public ListAgentModelsResponseBodyModelsReasoning setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListAgentModelsResponseBodyModelsReasoning setSupported(Boolean supported) {
            this.supported = supported;
            return this;
        }
        public Boolean getSupported() {
            return this.supported;
        }

    }

    public static class ListAgentModelsResponseBodyModels extends TeaModel {
        /**
         * <p>The display name of the model.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Qwen3.8 Max</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>The model&quot;s <code>isDefaultFastModel</code> Boolean value, taken directly from the current governance directory. The API does not infer a separate Fast model. This flag alone does not determine whether the model can be used in regular sessions.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsDefaultFastModel")
        public Boolean isDefaultFastModel;

        /**
         * <p>The model identifier. You can specify a known valid model when creating a session without calling this operation first. The session API validates whether the model is available for use.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3.8-max</p>
         */
        @NameInMap("ModelId")
        public String modelId;

        /**
         * <p>Reasoning capabilities for the current model, invocation protocol, and declared capabilities. When support is unknown, whether the model supports reasoning is unconfirmed.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Reasoning")
        public ListAgentModelsResponseBodyModelsReasoning reasoning;

        public static ListAgentModelsResponseBodyModels build(java.util.Map<String, ?> map) throws Exception {
            ListAgentModelsResponseBodyModels self = new ListAgentModelsResponseBodyModels();
            return TeaModel.build(map, self);
        }

        public ListAgentModelsResponseBodyModels setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public ListAgentModelsResponseBodyModels setIsDefaultFastModel(Boolean isDefaultFastModel) {
            this.isDefaultFastModel = isDefaultFastModel;
            return this;
        }
        public Boolean getIsDefaultFastModel() {
            return this.isDefaultFastModel;
        }

        public ListAgentModelsResponseBodyModels setModelId(String modelId) {
            this.modelId = modelId;
            return this;
        }
        public String getModelId() {
            return this.modelId;
        }

        public ListAgentModelsResponseBodyModels setReasoning(ListAgentModelsResponseBodyModelsReasoning reasoning) {
            this.reasoning = reasoning;
            return this;
        }
        public ListAgentModelsResponseBodyModelsReasoning getReasoning() {
            return this.reasoning;
        }

    }

}
