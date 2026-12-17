// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyRdGlobalConfigRequest extends TeaModel {
    /**
     * <p>The code of the global configuration item. Valid values:</p>
     * <ul>
     * <li><strong>PropertyScheduleConfig</strong>: the scheduled collection configuration for Asset Fingerprints.</li>
     * <li><strong>AssetRefreshConfig</strong>: the custom refresh cycle configuration for assets.</li>
     * <li><strong>SuspiciousOverallConfig</strong>: the proactive defense switch configuration.</li>
     * <li><strong>CommonOverallConfig</strong>: the general global switch configuration.</li>
     * <li><strong>ClientConfSetup</strong>: the client resource configuration.</li>
     * <li><strong>ServiceTrailStatus</strong>: the switch for ActionTrail data delivery (service trail).</li>
     * <li><strong>PostPaidAutoBindConfig</strong>: the automatic version binding for pay-as-you-go servers.
     * This parameter is required. If you leave this parameter empty, an invalid parameter error is returned.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ServiceTrailStatus</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The value of the configuration item. The format varies based on the Code parameter. Valid values:</p>
     * <ul>
     * <li><strong>PropertyScheduleConfig</strong> and <strong>AssetRefreshConfig</strong>: a JSON array string.</li>
     * <li><strong>SuspiciousOverallConfig</strong> and <strong>CommonOverallConfig</strong>: a JSON object string that contains Type, Config, and NoTargetAsOn.</li>
     * <li><strong>ClientConfSetup</strong>: a JSON object string that contains StrategyTag, StrategyConfig, and StrategyTagValue.</li>
     * <li><strong>ServiceTrailStatus</strong>: a JSON object string that contains Config. Valid values for Config: on and off.</li>
     * <li><strong>PostPaidAutoBindConfig</strong>: an integer string.
     * This parameter is required. If you leave this parameter empty, an invalid parameter error is returned.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Config&quot;:&quot;on&quot;}</p>
     */
    @NameInMap("Config")
    public String config;

    /**
     * <p>The source IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>39.161.XX.XX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    /**
     * <p>The code of the child configuration item. This parameter is optional and is used together with the Code parameter to locate a global configuration record. The valid values are determined by the invoke convention.</p>
     * 
     * <strong>example:</strong>
     * <p>sub-config-demo</p>
     */
    @NameInMap("SubCode")
    public String subCode;

    public static ModifyRdGlobalConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyRdGlobalConfigRequest self = new ModifyRdGlobalConfigRequest();
        return TeaModel.build(map, self);
    }

    public ModifyRdGlobalConfigRequest setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ModifyRdGlobalConfigRequest setConfig(String config) {
        this.config = config;
        return this;
    }
    public String getConfig() {
        return this.config;
    }

    public ModifyRdGlobalConfigRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

    public ModifyRdGlobalConfigRequest setSubCode(String subCode) {
        this.subCode = subCode;
        return this;
    }
    public String getSubCode() {
        return this.subCode;
    }

}
