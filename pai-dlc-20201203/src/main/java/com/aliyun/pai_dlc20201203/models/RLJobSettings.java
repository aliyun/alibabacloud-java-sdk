// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class RLJobSettings extends TeaModel {
    /**
     * <p>The key-value conventions for advanced settings inherited from DLC. Runtime values must be strings and keys cannot be empty. Whether specific options take effect depends on the support of the runtime environment.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;EnableDinD&quot;:&quot;true&quot;}</p>
     */
    @NameInMap("AdvancedSettings")
    public java.util.Map<String, ?> advancedSettings;

    /**
     * <p>The ID of the user associated with the job, which follows the trusted caller rules of DLC.</p>
     * 
     * <strong>example:</strong>
     * <p>166924</p>
     */
    @NameInMap("BusinessUserId")
    public String businessUserId;

    /**
     * <p>The caller identifier, which is consistent with DLC Settings.Caller.</p>
     * 
     * <strong>example:</strong>
     * <p>pai-cli</p>
     */
    @NameInMap("Caller")
    public String caller;

    /**
     * <p>The RDMA configuration inherited from DLC, where its effectiveness depends on the quota and runtime environment.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("EnableRDMA")
    public Boolean enableRDMA;

    /**
     * <p>The workflow ID, which is consistent with DLC Settings.PipelineId.</p>
     * 
     * <strong>example:</strong>
     * <p>pid-123456</p>
     */
    @NameInMap("PipelineId")
    public String pipelineId;

    /**
     * <p>The DLC job tags, where the scenario uses rls.scene.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;rls.scene&quot;:&quot;code-rl&quot;}</p>
     */
    @NameInMap("Tags")
    public java.util.Map<String, String> tags;

    public static RLJobSettings build(java.util.Map<String, ?> map) throws Exception {
        RLJobSettings self = new RLJobSettings();
        return TeaModel.build(map, self);
    }

    public RLJobSettings setAdvancedSettings(java.util.Map<String, ?> advancedSettings) {
        this.advancedSettings = advancedSettings;
        return this;
    }
    public java.util.Map<String, ?> getAdvancedSettings() {
        return this.advancedSettings;
    }

    public RLJobSettings setBusinessUserId(String businessUserId) {
        this.businessUserId = businessUserId;
        return this;
    }
    public String getBusinessUserId() {
        return this.businessUserId;
    }

    public RLJobSettings setCaller(String caller) {
        this.caller = caller;
        return this;
    }
    public String getCaller() {
        return this.caller;
    }

    public RLJobSettings setEnableRDMA(Boolean enableRDMA) {
        this.enableRDMA = enableRDMA;
        return this;
    }
    public Boolean getEnableRDMA() {
        return this.enableRDMA;
    }

    public RLJobSettings setPipelineId(String pipelineId) {
        this.pipelineId = pipelineId;
        return this;
    }
    public String getPipelineId() {
        return this.pipelineId;
    }

    public RLJobSettings setTags(java.util.Map<String, String> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.Map<String, String> getTags() {
        return this.tags;
    }

}
