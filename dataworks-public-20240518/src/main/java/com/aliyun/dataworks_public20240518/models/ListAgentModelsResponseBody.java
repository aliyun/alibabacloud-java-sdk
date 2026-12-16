// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListAgentModelsResponseBody extends TeaModel {
    /**
     * <p>The recommended value for regular chat models available to the current caller and region. This is not the saved default model for the workspace, nor the current model for the session. This field is not returned when no regular models are available.</p>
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
     * <p>The authorized and enabled chat and Fast candidates on the current page.</p>
     */
    @NameInMap("Models")
    public java.util.List<ListAgentModelsResponseBodyModels> models;

    /**
     * <p>This field is omitted on the last page.</p>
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
         * <p>Specifies whether thinking can be disabled. Returned only when this capability is confirmed. A value of true allows using none to disable thinking, and a value of false indicates that thinking cannot be disabled. Absence of this field indicates that it is undeclared and cannot be inferred as false.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("CanDisable")
        public Boolean canDisable;

        /**
         * <p>Returned only when an authoritative default tier is declared, and the value must be one of the values in Efforts. Absence of this field does not mean that thinking is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>medium</p>
         */
        @NameInMap("DefaultEffort")
        public String defaultEffort;

        /**
         * <p>Returns only the tiers actually supported by the current model. For models that are known to support thinking but can only toggle it on or off, this field can be omitted or return an empty array. none and default are control values, not depth tiers.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;low&quot;,&quot;medium&quot;,&quot;xhigh&quot;]</p>
         */
        @NameInMap("Efforts")
        public java.util.List<String> efforts;

        /**
         * <p>A value of known indicates that the capability is confirmed. A value of unknown indicates that an authoritative declaration is currently missing. In this case, only Status is returned, and no inference is made about support or tiers.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>known</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>Specifies whether thinking is supported. Returned when the status is known. A value of false indicates that thinking is confirmed to be unsupported. This field is not returned when the status is unknown.</p>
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
         * <p>The model display name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Qwen3.8 Max</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>Returns the isDefaultFastModel Boolean value of the model in the current governance directory as is, without additionally inferring independent Fast models. This flag does not indicate that the model is exclusively for Fast use, nor does it indicate that it cannot be used for regular sessions.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsDefaultFastModel")
        public Boolean isDefaultFastModel;

        /**
         * <p>The model identifier. You can directly specify a known valid model to create a session without calling this list first. The actual availability is subject to validation by the session API.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3.8-max</p>
         */
        @NameInMap("ModelId")
        public String modelId;

        /**
         * <p>Returned based on the current model, invocation protocol, and capability declaration. Unknown does not mean unsupported.</p>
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
