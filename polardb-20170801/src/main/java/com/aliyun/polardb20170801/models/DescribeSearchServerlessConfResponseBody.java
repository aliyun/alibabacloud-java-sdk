// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class DescribeSearchServerlessConfResponseBody extends TeaModel {
    /**
     * <p>The ID of the PolarDB primary cluster to which the Search cluster belongs. This corresponds to the DBClusterId parameter in the request.</p>
     * 
     * <strong>example:</strong>
     * <p>pc-bp10gr51qasnl****</p>
     */
    @NameInMap("DBClusterId")
    public String DBClusterId;

    /**
     * <p>The ID of the Search cluster queried through the association with the PolarDB primary cluster.</p>
     * 
     * <strong>example:</strong>
     * <p>psc-2zeibw6eox3m****</p>
     */
    @NameInMap("DBSearchClusterId")
    public String DBSearchClusterId;

    /**
     * <p>The unique identifier of the request, which is used to locate the request. This is not a background task ID.</p>
     * 
     * <strong>example:</strong>
     * <p>5E71541A-6007-4DCC-A38A-F872C31FEB45</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The upper limit of additional elastic PCUs per node, in PCUs. This value does not include defined specifications. If the feature is enabled, this value indicates the current saved upper limit of additional elastic PCUs. If the feature is disabled, this value indicates the maximum allowed additional elastic PCUs for the instance, which serves as a reference for enabling the feature. A non-zero value does not indicate that the feature is enabled. Use TraditionalScaleMaxThreshold to validate the upper limit setting during modification.</p>
     * 
     * <strong>example:</strong>
     * <p>16</p>
     */
    @NameInMap("ScaleMax")
    public String scaleMax;

    /**
     * <p>The lower limit of additional elastic PCUs per node, in PCUs. This value does not include defined specifications. If the feature is enabled, this value indicates the current saved lower limit of additional elastic PCUs. If the feature is disabled, this value is 0. You cannot determine whether the feature is enabled based solely on this value.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("ScaleMin")
    public String scaleMin;

    /**
     * <p>The current saved CPU scale-up threshold of Search, in percentage. This field may not be returned if the feature is disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>80</p>
     */
    @NameInMap("ServerlessRuleCpuEnlargeThreshold")
    public Integer serverlessRuleCpuEnlargeThreshold;

    /**
     * <p>The current saved CPU scale-down threshold of Search, in percentage. This field may not be returned if the feature is disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("ServerlessRuleCpuShrinkThreshold")
    public Integer serverlessRuleCpuShrinkThreshold;

    /**
     * <p>The current saved elastic sensitivity of Search. Valid values: normal: Standard. flexible: Sensitive. This field may not be returned if the feature is disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>normal</p>
     */
    @NameInMap("ServerlessRuleMode")
    public String serverlessRuleMode;

    /**
     * <p>The enabling status of Search Serverless. A value of 1 indicates that the feature is enabled. A value of 0 indicates that the feature is disabled or not enabled. This field does not indicate the current PCU usage or the execution status of background tasks.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Switchs")
    public String switchs;

    /**
     * <p>The maximum allowed additional elastic PCUs for the current instance, in PCUs. This value does not include defined specifications. This value is returned regardless of whether the feature is enabled or disabled. It is used to validate ScaleMax and does not represent the current configuration value or actual usage. The value is dynamically determined based on global configurations, customer UID policies, and instance configurations. Instance configurations have the highest priority.</p>
     * 
     * <strong>example:</strong>
     * <p>28</p>
     */
    @NameInMap("TraditionalScaleMaxThreshold")
    public String traditionalScaleMaxThreshold;

    public static DescribeSearchServerlessConfResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSearchServerlessConfResponseBody self = new DescribeSearchServerlessConfResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSearchServerlessConfResponseBody setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public DescribeSearchServerlessConfResponseBody setDBSearchClusterId(String DBSearchClusterId) {
        this.DBSearchClusterId = DBSearchClusterId;
        return this;
    }
    public String getDBSearchClusterId() {
        return this.DBSearchClusterId;
    }

    public DescribeSearchServerlessConfResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeSearchServerlessConfResponseBody setScaleMax(String scaleMax) {
        this.scaleMax = scaleMax;
        return this;
    }
    public String getScaleMax() {
        return this.scaleMax;
    }

    public DescribeSearchServerlessConfResponseBody setScaleMin(String scaleMin) {
        this.scaleMin = scaleMin;
        return this;
    }
    public String getScaleMin() {
        return this.scaleMin;
    }

    public DescribeSearchServerlessConfResponseBody setServerlessRuleCpuEnlargeThreshold(Integer serverlessRuleCpuEnlargeThreshold) {
        this.serverlessRuleCpuEnlargeThreshold = serverlessRuleCpuEnlargeThreshold;
        return this;
    }
    public Integer getServerlessRuleCpuEnlargeThreshold() {
        return this.serverlessRuleCpuEnlargeThreshold;
    }

    public DescribeSearchServerlessConfResponseBody setServerlessRuleCpuShrinkThreshold(Integer serverlessRuleCpuShrinkThreshold) {
        this.serverlessRuleCpuShrinkThreshold = serverlessRuleCpuShrinkThreshold;
        return this;
    }
    public Integer getServerlessRuleCpuShrinkThreshold() {
        return this.serverlessRuleCpuShrinkThreshold;
    }

    public DescribeSearchServerlessConfResponseBody setServerlessRuleMode(String serverlessRuleMode) {
        this.serverlessRuleMode = serverlessRuleMode;
        return this;
    }
    public String getServerlessRuleMode() {
        return this.serverlessRuleMode;
    }

    public DescribeSearchServerlessConfResponseBody setSwitchs(String switchs) {
        this.switchs = switchs;
        return this;
    }
    public String getSwitchs() {
        return this.switchs;
    }

    public DescribeSearchServerlessConfResponseBody setTraditionalScaleMaxThreshold(String traditionalScaleMaxThreshold) {
        this.traditionalScaleMaxThreshold = traditionalScaleMaxThreshold;
        return this;
    }
    public String getTraditionalScaleMaxThreshold() {
        return this.traditionalScaleMaxThreshold;
    }

}
