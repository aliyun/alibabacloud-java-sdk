// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class DescribeAvailableModelsRequest extends TeaModel {
    /**
     * <p>The deployment form used for filtering. Valid values: shared and dedicated. This parameter is independent of the ModelType asset type.</p>
     * 
     * <strong>example:</strong>
     * <p>dedicated</p>
     */
    @NameInMap("DeployForm")
    public String deployForm;

    /**
     * <p>The Kubernetes cluster type, such as aideploy.</p>
     * 
     * <strong>example:</strong>
     * <p>aideploy</p>
     */
    @NameInMap("KubeType")
    public String kubeType;

    /**
     * <p>The model name for exact matching. For custom models, you can also query by the registered asset name CustomModelName.</p>
     * 
     * <strong>example:</strong>
     * <p>my-qwen3</p>
     */
    @NameInMap("ModelName")
    public String modelName;

    /**
     * <p>The model type. Valid values: custom and public. If this parameter is not specified, all models are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>custom</p>
     */
    @NameInMap("ModelType")
    public String modelType;

    /**
     * <p>Specifies whether to query only the pricing catalog. If this parameter is set to true, ModelName must be specified, and ModelType must be set to public or custom. If this parameter is explicitly set to false, the value is passed through as is. If this parameter is omitted, no default value is injected.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("PricingOnly")
    public Boolean pricingOnly;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The model fine-tuning architecture. If this parameter is omitted, the platform uses the default value.</p>
     * 
     * <strong>example:</strong>
     * <p>swift</p>
     */
    @NameInMap("TuneArch")
    public String tuneArch;

    public static DescribeAvailableModelsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeAvailableModelsRequest self = new DescribeAvailableModelsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeAvailableModelsRequest setDeployForm(String deployForm) {
        this.deployForm = deployForm;
        return this;
    }
    public String getDeployForm() {
        return this.deployForm;
    }

    public DescribeAvailableModelsRequest setKubeType(String kubeType) {
        this.kubeType = kubeType;
        return this;
    }
    public String getKubeType() {
        return this.kubeType;
    }

    public DescribeAvailableModelsRequest setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }
    public String getModelName() {
        return this.modelName;
    }

    public DescribeAvailableModelsRequest setModelType(String modelType) {
        this.modelType = modelType;
        return this;
    }
    public String getModelType() {
        return this.modelType;
    }

    public DescribeAvailableModelsRequest setPricingOnly(Boolean pricingOnly) {
        this.pricingOnly = pricingOnly;
        return this;
    }
    public Boolean getPricingOnly() {
        return this.pricingOnly;
    }

    public DescribeAvailableModelsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeAvailableModelsRequest setTuneArch(String tuneArch) {
        this.tuneArch = tuneArch;
        return this;
    }
    public String getTuneArch() {
        return this.tuneArch;
    }

}
