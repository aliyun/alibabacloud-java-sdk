// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiworkspace20210204.models;

import com.aliyun.tea.*;

public class GetConfigRequest extends TeaModel {
    /**
     * <p>The categorization of the configuration item. Valid values:</p>
     * <ul>
     * <li>CommonResourceConfig: general resource configuration</li>
     * <li>DLCAutoRecycle: automatic DLC revoke</li>
     * <li>DLCPriorityConfig: DLC priority settings</li>
     * <li>DSWPriorityConfig: DSW priority settings</li>
     * <li>QuotaMaximumDuration: maximum runtime of DLC nodes for a quota</li>
     * <li>CommonTagConfig: label settings
     * This parameter is required. If you do not specify this parameter, the API returns error code 100100001 (system error).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CommonResourceConfig</p>
     */
    @NameInMap("CategoryName")
    public String categoryName;

    /**
     * <p>The key of the configuration item. Valid values:</p>
     * <ul>
     * <li>tempStoragePath: temporary storage path, which can be used only when CategoryName is set to CommonResourceConfig</li>
     * <li>isAutoRecycle: automatic revoke configuration, which can be used only when CategoryName is set to DLCAutoRecycle</li>
     * <li>priorityConfig: priority configuration, which can be used only when CategoryName is set to DLCPriorityConfig or DSWPriorityConfig</li>
     * <li>quotaMaximumDuration: maximum runtime of DLC nodes for a quota, which can be used only when CategoryName is set to QuotaMaximumDuration</li>
     * <li>predefinedTags: preset labels for the workspace, which must be added to created resources
     * This parameter is required. If you do not specify this parameter, the API returns error code 100100001 (system error).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>tempStoragePath</p>
     */
    @NameInMap("ConfigKey")
    public String configKey;

    /**
     * <p>The value of the configuration item.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://***</p>
     */
    @NameInMap("Verbose")
    public String verbose;

    public static GetConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        GetConfigRequest self = new GetConfigRequest();
        return TeaModel.build(map, self);
    }

    public GetConfigRequest setCategoryName(String categoryName) {
        this.categoryName = categoryName;
        return this;
    }
    public String getCategoryName() {
        return this.categoryName;
    }

    public GetConfigRequest setConfigKey(String configKey) {
        this.configKey = configKey;
        return this;
    }
    public String getConfigKey() {
        return this.configKey;
    }

    public GetConfigRequest setVerbose(String verbose) {
        this.verbose = verbose;
        return this;
    }
    public String getVerbose() {
        return this.verbose;
    }

}
