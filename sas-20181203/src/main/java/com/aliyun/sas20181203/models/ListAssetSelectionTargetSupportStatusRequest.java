// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListAssetSelectionTargetSupportStatusRequest extends TeaModel {
    /**
     * <p>The business type of asset selection. Valid values:</p>
     * <ul>
     * <li><strong>TEST</strong>: Testing.</li>
     * <li><strong>AGENTLESS_CYCLE_CONFIG</strong>: Agentless periodic scan configuration.</li>
     * <li><strong>VIRUS_SCAN_CYCLE_CONFIG</strong>: Periodic virus scan configuration.</li>
     * <li><strong>VIRUS_SCAN_CYCLE_SYSTEM_CONFIG</strong>: Periodic virus scan configuration for system paths.</li>
     * <li><strong>VIRUS_SCAN_CYCLE_CUSTOM_CONFIG</strong>: Periodic virus scan configuration for custom paths.</li>
     * <li><strong>VIRUS_SCAN_ONCE_TASK</strong>: One-time virus scan task.</li>
     * <li><strong>COMMON_GT_BASIC_ONCE_SELECTION</strong>: General paid asset selection.</li>
     * <li><strong>FILE_PROTECT_RULE_SWITCH_TYPE_[ID]</strong>: Core file monitoring.</li>
     * <li><strong>AGENTLESS_SCAN_CYCLE_CONFIG_INSTANCE</strong>: Agentless detection configuration.</li>
     * <li><strong>CSPM_CHECK_SCOPE_CONFIG</strong>: Cloud Security Posture Management (CSPM) check scope configuration.</li>
     * <li><strong>AGENTLESS_SCAN_ONCE_TASK_[ID]</strong>: One-time agentless detection task.</li>
     * <li><strong>UNKNOWN_THREAT_DETECT_CONFIG_[ID]</strong>: Unknown threat detection (EDR) configuration.
     * For values with [ID], append the specific configuration ID. Currently, support verification applies only to the UNKNOWN_THREAT_DETECT_CONFIG_ prefix. All other types are supported by default.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>VIRUS_SCAN_CYCLE_CONFIG</p>
     */
    @NameInMap("BusinessType")
    public String businessType;

    /**
     * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The list of assets to query. You can specify up to 100 assets. If this parameter is empty, an empty list is returned. The assets must belong to the current account.</p>
     */
    @NameInMap("TargetList")
    public java.util.List<String> targetList;

    public static ListAssetSelectionTargetSupportStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAssetSelectionTargetSupportStatusRequest self = new ListAssetSelectionTargetSupportStatusRequest();
        return TeaModel.build(map, self);
    }

    public ListAssetSelectionTargetSupportStatusRequest setBusinessType(String businessType) {
        this.businessType = businessType;
        return this;
    }
    public String getBusinessType() {
        return this.businessType;
    }

    public ListAssetSelectionTargetSupportStatusRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ListAssetSelectionTargetSupportStatusRequest setTargetList(java.util.List<String> targetList) {
        this.targetList = targetList;
        return this;
    }
    public java.util.List<String> getTargetList() {
        return this.targetList;
    }

}
