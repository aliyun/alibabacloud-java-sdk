// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class UpdateModelApiRequest extends TeaModel {
    /**
     * <p>The access prefix of the API. The default value is / when created. If this parameter is omitted during an update, the original value is retained.</p>
     * 
     * <strong>example:</strong>
     * <p>/beta</p>
     */
    @NameInMap("basePath")
    public String basePath;

    /**
     * <p>The description of the model API. If this parameter is omitted during an update, the original value is retained.</p>
     * 
     * <strong>example:</strong>
     * <p>Model API for business integration</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>Specifies whether to enable the direct supply fallback. If this parameter is omitted during an update, the original value is retained. An explicit value of false disables the feature.</p>
     * 
     * <strong>if can be null:</strong>
     * <p>false</p>
     */
    @NameInMap("directSupplyFallbackEnabled")
    public Boolean directSupplyFallbackEnabled;

    /**
     * <p>The IDs of the selected custom or instance default domain names. This parameter must be explicitly non-empty when created. If this parameter is omitted during an update, the original value is retained. When submitted, the entire list is replaced and cannot be empty.</p>
     * 
     * <strong>if can be null:</strong>
     * <p>false</p>
     */
    @NameInMap("domainIds")
    public java.util.List<String> domainIds;

    /**
     * <p>Specifies whether to enable consumer API key authentication. If this parameter is omitted during an update, the original value is retained. The type is fixed to Apikey or Custom.</p>
     */
    @NameInMap("enableAuth")
    public Boolean enableAuth;

    /**
     * <p>The timeout period for waiting for the backend to return the first byte.</p>
     * 
     * <strong>example:</strong>
     * <p>30000</p>
     */
    @NameInMap("firstByteTimeout")
    public Integer firstByteTimeout;

    /**
     * <p>The model selection. This parameter is required when created. If this parameter is omitted during an update, the original value is retained. When submitted, the entire list is replaced.</p>
     * 
     * <strong>if can be null:</strong>
     * <p>false</p>
     */
    @NameInMap("modelSelection")
    public ModelSelection modelSelection;

    /**
     * <p>The model selection delta. This parameter is supported only by the new version of ModelAPI in minimalist mode. It merges the incremental operations of models and model groups in the current request into the current open scope. This parameter is mutually exclusive with modelSelection and cannot be null or an empty delta. The standard update and release process is followed.</p>
     * 
     * <strong>if can be null:</strong>
     * <p>false</p>
     */
    @NameInMap("modelSelectionDelta")
    public ModelSelectionDelta modelSelectionDelta;

    /**
     * <p>The name of the model API. If this parameter is omitted or set to null, the original value is retained. When submitted, the value must not be empty after leading and trailing whitespaces are trimmed, must be up to 128 UTF-8 bytes in length, and cannot contain at signs (@) or forward slashes (/). Changing the name does not change the API ID or access prefix.</p>
     * 
     * <strong>example:</strong>
     * <p>beta-model-api</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The policy configurations, which apply only to AI request logs and AI security protection. If this parameter is omitted during an update, the original value is retained. When submitted, the two types of inline policies are entirely replaced. An empty array clears both types. Independent token quotas are not affected.</p>
     * 
     * <strong>if can be null:</strong>
     * <p>false</p>
     */
    @NameInMap("policyConfigs")
    public java.util.List<ModelApiPolicyConfig> policyConfigs;

    public static UpdateModelApiRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateModelApiRequest self = new UpdateModelApiRequest();
        return TeaModel.build(map, self);
    }

    public UpdateModelApiRequest setBasePath(String basePath) {
        this.basePath = basePath;
        return this;
    }
    public String getBasePath() {
        return this.basePath;
    }

    public UpdateModelApiRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateModelApiRequest setDirectSupplyFallbackEnabled(Boolean directSupplyFallbackEnabled) {
        this.directSupplyFallbackEnabled = directSupplyFallbackEnabled;
        return this;
    }
    public Boolean getDirectSupplyFallbackEnabled() {
        return this.directSupplyFallbackEnabled;
    }

    public UpdateModelApiRequest setDomainIds(java.util.List<String> domainIds) {
        this.domainIds = domainIds;
        return this;
    }
    public java.util.List<String> getDomainIds() {
        return this.domainIds;
    }

    public UpdateModelApiRequest setEnableAuth(Boolean enableAuth) {
        this.enableAuth = enableAuth;
        return this;
    }
    public Boolean getEnableAuth() {
        return this.enableAuth;
    }

    public UpdateModelApiRequest setFirstByteTimeout(Integer firstByteTimeout) {
        this.firstByteTimeout = firstByteTimeout;
        return this;
    }
    public Integer getFirstByteTimeout() {
        return this.firstByteTimeout;
    }

    public UpdateModelApiRequest setModelSelection(ModelSelection modelSelection) {
        this.modelSelection = modelSelection;
        return this;
    }
    public ModelSelection getModelSelection() {
        return this.modelSelection;
    }

    public UpdateModelApiRequest setModelSelectionDelta(ModelSelectionDelta modelSelectionDelta) {
        this.modelSelectionDelta = modelSelectionDelta;
        return this;
    }
    public ModelSelectionDelta getModelSelectionDelta() {
        return this.modelSelectionDelta;
    }

    public UpdateModelApiRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateModelApiRequest setPolicyConfigs(java.util.List<ModelApiPolicyConfig> policyConfigs) {
        this.policyConfigs = policyConfigs;
        return this;
    }
    public java.util.List<ModelApiPolicyConfig> getPolicyConfigs() {
        return this.policyConfigs;
    }

}
