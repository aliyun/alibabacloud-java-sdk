// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class ModifySearchServerlessConfRequest extends TeaModel {
    /**
     * <p>The ID of the parent PolarDB primary cluster. This ID is used to locate the associated Search cluster and is not the Search cluster ID. This operation only manages Search and does not synchronize with DB serverless.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pc-bp10gr51qasnl****</p>
     */
    @NameInMap("DBClusterId")
    public String DBClusterId;

    /**
     * <p>The upper limit of additional elastic resources for a single node, in PCUs. This limit does not include defined specifications. The value must be a non-negative number, a multiple of 0.5, greater than or equal to ScaleMin, and less than or equal to the TraditionalScaleMaxThreshold value returned by DescribeSearchServerlessConf. If the feature is enabled and this parameter is not specified, the original value is retained. If the feature is disabled and you want to enable it, you must specify both this parameter and ScaleMin. If you explicitly specify 0 for both this parameter and ScaleMin, a shutdown is performed if the feature is enabled, or the shutdown state is maintained if it is already in a shutdown state.</p>
     * 
     * <strong>example:</strong>
     * <p>16</p>
     */
    @NameInMap("ScaleMax")
    public String scaleMax;

    /**
     * <p>The lower limit of additional elastic resources for a single node, in PCUs. This limit does not include defined specifications. The value must be a non-negative number, a multiple of 0.5, and less than or equal to ScaleMax. If the feature is enabled and this parameter is not specified, the original value is retained. If the feature is disabled and you want to enable it, you must specify both this parameter and ScaleMax. If you explicitly specify 0 for both this parameter and ScaleMax, a shutdown is performed if the feature is enabled, or the shutdown state is maintained if it is already in a shutdown state.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("ScaleMin")
    public String scaleMin;

    /**
     * <p>The CPU scale-up threshold, in percentage. The value must be an integer from 0 to 100. The value must be at least 30 percentage points higher than the CPU scale-down threshold. If the feature is enabled and this parameter is not specified, the original value is retained. If the feature is being enabled and this parameter is not specified, the default configurations of the Search enabling flow are used. The default value is 80. The threshold is evaluated based on the elastic rule window and does not indicate that the scale-up is immediately completed when the threshold is reached.</p>
     * 
     * <strong>example:</strong>
     * <p>80</p>
     */
    @NameInMap("ServerlessRuleCpuEnlargeThreshold")
    public Integer serverlessRuleCpuEnlargeThreshold;

    /**
     * <p>The CPU scale-down threshold, in percentage. The value must be an integer from 0 to 100. The value must be at least 30 percentage points lower than the CPU scale-up threshold. If the feature is enabled and this parameter is not specified, the original value is retained. If the feature is being enabled and this parameter is not specified, the default configurations of the Search enabling flow are used. The default value is 50. The threshold is evaluated based on the elastic rule window and does not indicate that the scale-down is immediately completed when the threshold is reached.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("ServerlessRuleCpuShrinkThreshold")
    public Integer serverlessRuleCpuShrinkThreshold;

    /**
     * <p>The elastic sensitivity of Search. Valid values: normal (standard) and flexible (sensitive). If the feature is enabled and this parameter is not specified, the original value is retained. If the feature is being enabled and this parameter is not specified, the default configurations of the Search enabling flow are used. This value is saved independently of the database, and automatic synchronization with the database is not performed.</p>
     * 
     * <strong>example:</strong>
     * <p>normal</p>
     */
    @NameInMap("ServerlessRuleMode")
    public String serverlessRuleMode;

    public static ModifySearchServerlessConfRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifySearchServerlessConfRequest self = new ModifySearchServerlessConfRequest();
        return TeaModel.build(map, self);
    }

    public ModifySearchServerlessConfRequest setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public ModifySearchServerlessConfRequest setScaleMax(String scaleMax) {
        this.scaleMax = scaleMax;
        return this;
    }
    public String getScaleMax() {
        return this.scaleMax;
    }

    public ModifySearchServerlessConfRequest setScaleMin(String scaleMin) {
        this.scaleMin = scaleMin;
        return this;
    }
    public String getScaleMin() {
        return this.scaleMin;
    }

    public ModifySearchServerlessConfRequest setServerlessRuleCpuEnlargeThreshold(Integer serverlessRuleCpuEnlargeThreshold) {
        this.serverlessRuleCpuEnlargeThreshold = serverlessRuleCpuEnlargeThreshold;
        return this;
    }
    public Integer getServerlessRuleCpuEnlargeThreshold() {
        return this.serverlessRuleCpuEnlargeThreshold;
    }

    public ModifySearchServerlessConfRequest setServerlessRuleCpuShrinkThreshold(Integer serverlessRuleCpuShrinkThreshold) {
        this.serverlessRuleCpuShrinkThreshold = serverlessRuleCpuShrinkThreshold;
        return this;
    }
    public Integer getServerlessRuleCpuShrinkThreshold() {
        return this.serverlessRuleCpuShrinkThreshold;
    }

    public ModifySearchServerlessConfRequest setServerlessRuleMode(String serverlessRuleMode) {
        this.serverlessRuleMode = serverlessRuleMode;
        return this;
    }
    public String getServerlessRuleMode() {
        return this.serverlessRuleMode;
    }

}
