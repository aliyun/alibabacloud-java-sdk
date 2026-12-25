// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class CreateForecastAgentRequest extends TeaModel {
    /**
     * <p>The region where the data lake resides.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("DataRegion")
    public String dataRegion;

    /**
     * <p>Specifies whether to enable the DryRun mode. Valid values:</p>
     * <ul>
     * <li>true: enables the DryRun mode.</li>
     * <li>false (default): disables the DryRun mode.</li>
     * </ul>
     * <p>The DryRun mode is used to test API calls and verify whether you have the required permissions on the corresponding resources and whether the request parameters are correctly configured. When the DryRun mode is enabled, KMS always returns a failure and the failure reason. The failure reasons include the following:</p>
     * <ul>
     * <li>DryRunOperationError: The request would succeed if the DryRun parameter is not specified.</li>
     * <li>ValidationError: The parameters specified in the request are invalid.</li>
     * <li>AccessDeniedError: You are not authorized to perform this operation on the KMS resource.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    public static CreateForecastAgentRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateForecastAgentRequest self = new CreateForecastAgentRequest();
        return TeaModel.build(map, self);
    }

    public CreateForecastAgentRequest setDataRegion(String dataRegion) {
        this.dataRegion = dataRegion;
        return this;
    }
    public String getDataRegion() {
        return this.dataRegion;
    }

    public CreateForecastAgentRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

}
