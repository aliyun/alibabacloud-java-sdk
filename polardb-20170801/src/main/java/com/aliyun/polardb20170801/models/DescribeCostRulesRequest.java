// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class DescribeCostRulesRequest extends TeaModel {
    /**
     * <p>The ID of the cost rule.</p>
     * 
     * <strong>example:</strong>
     * <p>cr-xxx</p>
     */
    @NameInMap("CostRuleId")
    public String costRuleId;

    /**
     * <p>The type of the effective target. Valid values:</p>
     * <ul>
     * <li>global</li>
     * <li>consumerGroup</li>
     * <li>consumer</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>global</p>
     */
    @NameInMap("EffectiveTargetType")
    public String effectiveTargetType;

    /**
     * <p>The value of the effective target.</p>
     * 
     * <strong>example:</strong>
     * <p>user</p>
     */
    @NameInMap("EffectiveTargetValue")
    public String effectiveTargetValue;

    /**
     * <p>The gateway instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pg-xxxxxxxx</p>
     */
    @NameInMap("GwClusterId")
    public String gwClusterId;

    /**
     * <p>The input token tier used for filtering. Rules that include this tier are returned. An empty string specifies the default tier. Valid values:</p>
     * <ul>
     * <li>0-32K</li>
     * <li>32K-64K</li>
     * <li>64K-128K</li>
     * <li>128K-256K</li>
     * <li>256K-512K</li>
     * <li>512K-1M</li>
     * <li>1M+</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0-32K</p>
     */
    @NameInMap("InputTokenTier")
    public String inputTokenTier;

    /**
     * <p>The name of the model, such as gpt-4 or qwen-turbo.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen3-max</p>
     */
    @NameInMap("ModelName")
    public String modelName;

    /**
     * <p>The prefix of the model name. You do not need to add wildcards. The percent sign (%) and underscore (_) are matched as regular characters. If both ModelPrefix and ModelName are specified, the intersection of the two conditions is used.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen3.5-</p>
     */
    @NameInMap("ModelPrefix")
    public String modelPrefix;

    /**
     * <p>The ID of the model service.</p>
     * 
     * <strong>example:</strong>
     * <p>ms-xxxxxx</p>
     */
    @NameInMap("ModelServiceId")
    public String modelServiceId;

    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. Valid values:</p>
     * <ul>
     * <li><strong>30</strong></li>
     * <li><strong>50</strong></li>
     * <li><strong>100</strong></li>
     * </ul>
     * <p>Default value: 30.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static DescribeCostRulesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeCostRulesRequest self = new DescribeCostRulesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeCostRulesRequest setCostRuleId(String costRuleId) {
        this.costRuleId = costRuleId;
        return this;
    }
    public String getCostRuleId() {
        return this.costRuleId;
    }

    public DescribeCostRulesRequest setEffectiveTargetType(String effectiveTargetType) {
        this.effectiveTargetType = effectiveTargetType;
        return this;
    }
    public String getEffectiveTargetType() {
        return this.effectiveTargetType;
    }

    public DescribeCostRulesRequest setEffectiveTargetValue(String effectiveTargetValue) {
        this.effectiveTargetValue = effectiveTargetValue;
        return this;
    }
    public String getEffectiveTargetValue() {
        return this.effectiveTargetValue;
    }

    public DescribeCostRulesRequest setGwClusterId(String gwClusterId) {
        this.gwClusterId = gwClusterId;
        return this;
    }
    public String getGwClusterId() {
        return this.gwClusterId;
    }

    public DescribeCostRulesRequest setInputTokenTier(String inputTokenTier) {
        this.inputTokenTier = inputTokenTier;
        return this;
    }
    public String getInputTokenTier() {
        return this.inputTokenTier;
    }

    public DescribeCostRulesRequest setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }
    public String getModelName() {
        return this.modelName;
    }

    public DescribeCostRulesRequest setModelPrefix(String modelPrefix) {
        this.modelPrefix = modelPrefix;
        return this;
    }
    public String getModelPrefix() {
        return this.modelPrefix;
    }

    public DescribeCostRulesRequest setModelServiceId(String modelServiceId) {
        this.modelServiceId = modelServiceId;
        return this;
    }
    public String getModelServiceId() {
        return this.modelServiceId;
    }

    public DescribeCostRulesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeCostRulesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeCostRulesRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
