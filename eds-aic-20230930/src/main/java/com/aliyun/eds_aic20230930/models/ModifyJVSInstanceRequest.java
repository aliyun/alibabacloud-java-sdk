// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_aic20230930.models;

import com.aliyun.tea.*;

public class ModifyJVSInstanceRequest extends TeaModel {
    /**
     * <p>The target version of AI Engine, such as 2607W1. You can also set this parameter to latest to automatically resolve to the latest available version.</p>
     * 
     * <strong>example:</strong>
     * <p>latest</p>
     */
    @NameInMap("AgentVersion")
    public String agentVersion;

    /**
     * <p>Specifies whether to apply the configuration to all instances.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ApplyToAll")
    public Boolean applyToAll;

    /**
     * <p>The Credit limit configuration. If you submit the configuration multiple times, the subsequent configurations overwrite the previous ones.</p>
     */
    @NameInMap("CreditConfig")
    public java.util.List<ModifyJVSInstanceRequestCreditConfig> creditConfig;

    /**
     * <p>The custom display configuration. This parameter is optional. If you do not specify this parameter, the display configuration remains unchanged. If you specify this parameter, it must contain at least one valid sub-field. Empty objects or null values are not accepted. Unspecified sub-fields retain their saved values for the node. ResolutionWidth and ResolutionHeight must be specified together. If you specify only one of them, the InvalidDisplayConfig error is returned. Valid values for Dpi range from 120 to 600. Dpi is supported only by matrix (CPS) nodes. If the target node contains an instance group (VM), specifying Dpi returns the InvalidDpi error for the entire batch. The effective time varies by node type. Modifications to an instance group (VM) take effect immediately. Modifications to a matrix (CPS) take effect after the next container creation, such as a restart or reset. This operation does not automatically restart the node.</p>
     */
    @NameInMap("DisplayConfig")
    public ModifyJVSInstanceRequestDisplayConfig displayConfig;

    /**
     * <p>The image ID.</p>
     * 
     * <strong>example:</strong>
     * <p>imgc-075cllfeuazh0****</p>
     */
    @NameInMap("ImageId")
    public String imageId;

    /**
     * <p>The list of instance IDs.</p>
     */
    @NameInMap("InstanceIds")
    public java.util.List<String> instanceIds;

    /**
     * <p>The instance name.</p>
     * 
     * <strong>example:</strong>
     * <p>defaultInstanceName</p>
     */
    @NameInMap("InstanceName")
    public String instanceName;

    public static ModifyJVSInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyJVSInstanceRequest self = new ModifyJVSInstanceRequest();
        return TeaModel.build(map, self);
    }

    public ModifyJVSInstanceRequest setAgentVersion(String agentVersion) {
        this.agentVersion = agentVersion;
        return this;
    }
    public String getAgentVersion() {
        return this.agentVersion;
    }

    public ModifyJVSInstanceRequest setApplyToAll(Boolean applyToAll) {
        this.applyToAll = applyToAll;
        return this;
    }
    public Boolean getApplyToAll() {
        return this.applyToAll;
    }

    public ModifyJVSInstanceRequest setCreditConfig(java.util.List<ModifyJVSInstanceRequestCreditConfig> creditConfig) {
        this.creditConfig = creditConfig;
        return this;
    }
    public java.util.List<ModifyJVSInstanceRequestCreditConfig> getCreditConfig() {
        return this.creditConfig;
    }

    public ModifyJVSInstanceRequest setDisplayConfig(ModifyJVSInstanceRequestDisplayConfig displayConfig) {
        this.displayConfig = displayConfig;
        return this;
    }
    public ModifyJVSInstanceRequestDisplayConfig getDisplayConfig() {
        return this.displayConfig;
    }

    public ModifyJVSInstanceRequest setImageId(String imageId) {
        this.imageId = imageId;
        return this;
    }
    public String getImageId() {
        return this.imageId;
    }

    public ModifyJVSInstanceRequest setInstanceIds(java.util.List<String> instanceIds) {
        this.instanceIds = instanceIds;
        return this;
    }
    public java.util.List<String> getInstanceIds() {
        return this.instanceIds;
    }

    public ModifyJVSInstanceRequest setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }
    public String getInstanceName() {
        return this.instanceName;
    }

    public static class ModifyJVSInstanceRequestCreditConfig extends TeaModel {
        /**
         * <p>The credit limit.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("CreditLimit")
        public Long creditLimit;

        /**
         * <p>The dimension of the current credit.</p>
         * 
         * <strong>example:</strong>
         * <p>day</p>
         */
        @NameInMap("LimitPeriod")
        public String limitPeriod;

        public static ModifyJVSInstanceRequestCreditConfig build(java.util.Map<String, ?> map) throws Exception {
            ModifyJVSInstanceRequestCreditConfig self = new ModifyJVSInstanceRequestCreditConfig();
            return TeaModel.build(map, self);
        }

        public ModifyJVSInstanceRequestCreditConfig setCreditLimit(Long creditLimit) {
            this.creditLimit = creditLimit;
            return this;
        }
        public Long getCreditLimit() {
            return this.creditLimit;
        }

        public ModifyJVSInstanceRequestCreditConfig setLimitPeriod(String limitPeriod) {
            this.limitPeriod = limitPeriod;
            return this;
        }
        public String getLimitPeriod() {
            return this.limitPeriod;
        }

    }

    public static class ModifyJVSInstanceRequestDisplayConfig extends TeaModel {
        /**
         * <p>The display density in DPI. Valid values: 120 to 600. The value must be an integer. This parameter is supported only by the matrix (CPS) form. The instance group (VM) form does not support display density. If you specify this parameter for an instance group, InvalidDpi is returned for the entire batch. The display density for the instance group form is derived from the resolution. If you do not specify this parameter, the saved value of the node is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>480</p>
         */
        @NameInMap("Dpi")
        public Integer dpi;

        /**
         * <p>The resolution height in pixels. The value must be an even number. The valid values vary by instance form: 300 to 3000 for an instance group (VM), and 480 to 2640 for a matrix (CPS). This parameter must be specified together with ResolutionWidth. If you do not specify this parameter, the saved height of the node is retained. The width and height are validated separately, and there are no restrictions on the aspect ratio or the size relationship between width and height.</p>
         * 
         * <strong>example:</strong>
         * <p>1920</p>
         */
        @NameInMap("ResolutionHeight")
        public Integer resolutionHeight;

        /**
         * <p>The resolution width in pixels. The value must be an even number. The valid values vary by instance form: 300 to 3000 for an instance group (VM), and 480 to 2640 for a matrix (CPS). This parameter must be specified together with ResolutionHeight. If you do not specify this parameter, the saved width of the node is retained. If the value exceeds the valid range for the corresponding form, InvalidResolution is returned. The valid range for the matrix form is determined by the server configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>1080</p>
         */
        @NameInMap("ResolutionWidth")
        public Integer resolutionWidth;

        public static ModifyJVSInstanceRequestDisplayConfig build(java.util.Map<String, ?> map) throws Exception {
            ModifyJVSInstanceRequestDisplayConfig self = new ModifyJVSInstanceRequestDisplayConfig();
            return TeaModel.build(map, self);
        }

        public ModifyJVSInstanceRequestDisplayConfig setDpi(Integer dpi) {
            this.dpi = dpi;
            return this;
        }
        public Integer getDpi() {
            return this.dpi;
        }

        public ModifyJVSInstanceRequestDisplayConfig setResolutionHeight(Integer resolutionHeight) {
            this.resolutionHeight = resolutionHeight;
            return this;
        }
        public Integer getResolutionHeight() {
            return this.resolutionHeight;
        }

        public ModifyJVSInstanceRequestDisplayConfig setResolutionWidth(Integer resolutionWidth) {
            this.resolutionWidth = resolutionWidth;
            return this;
        }
        public Integer getResolutionWidth() {
            return this.resolutionWidth;
        }

    }

}
