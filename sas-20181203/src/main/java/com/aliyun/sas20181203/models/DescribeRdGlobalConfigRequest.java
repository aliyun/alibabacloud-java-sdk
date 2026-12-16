// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeRdGlobalConfigRequest extends TeaModel {
    /**
     * <p>The code of the global configuration item. Valid values:</p>
     * <ul>
     * <li><strong>PropertyScheduleConfig</strong>: the scheduled collection configuration for Asset Fingerprints.</li>
     * <li><strong>AssetRefreshConfig</strong>: the custom cycle configuration for asset refresh.</li>
     * <li><strong>SuspiciousOverallConfig</strong>: the proactive defense switch configuration.</li>
     * <li><strong>CommonOverallConfig</strong>: the general global switch configuration.</li>
     * <li><strong>ClientConfSetup</strong>: the client resource configuration.</li>
     * <li><strong>ServiceTrailStatus</strong>: the ActionTrail data delivery (service trail) switch.</li>
     * <li><strong>PostPaidAutoBindConfig</strong>: the automatic edition binding configuration for pay-as-you-go servers.
     * This parameter is required. If this parameter is left empty, an invalid parameter error is returned.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>CommonOverallConfig</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The source IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>39.161.XX.XX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    /**
     * <p>The code of the child configuration item. This parameter is optional and is used together with Code to locate a global configuration record. The valid values are determined by the convention when you invoke the API.</p>
     * 
     * <strong>example:</strong>
     * <p>sub-config-demo</p>
     */
    @NameInMap("SubCode")
    public String subCode;

    public static DescribeRdGlobalConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeRdGlobalConfigRequest self = new DescribeRdGlobalConfigRequest();
        return TeaModel.build(map, self);
    }

    public DescribeRdGlobalConfigRequest setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeRdGlobalConfigRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

    public DescribeRdGlobalConfigRequest setSubCode(String subCode) {
        this.subCode = subCode;
        return this;
    }
    public String getSubCode() {
        return this.subCode;
    }

}
