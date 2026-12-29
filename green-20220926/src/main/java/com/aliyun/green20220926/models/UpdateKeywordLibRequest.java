// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.green20220926.models;

import com.aliyun.tea.*;

public class UpdateKeywordLibRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable the distance limit for combined words. If this parameter is not specified, the configuration is not modified.</p>
     */
    @NameInMap("DistanceEnabled")
    public Boolean distanceEnabled;

    /**
     * <p>The distance between combined words, which is the maximum number of characters allowed between keywords in a combined word (&amp;). Valid values: 1 to 20000. This parameter takes effect only when DistanceEnabled is set to true. If this parameter is not specified, the configuration is not modified.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("DistanceValue")
    public Integer distanceValue;

    /**
     * <p>The ID of the keyword library.</p>
     * 
     * <strong>example:</strong>
     * <p>custom_6.2193748597</p>
     */
    @NameInMap("LibId")
    public String libId;

    /**
     * <p>The name of the keyword library.</p>
     * 
     * <strong>example:</strong>
     * <p>Test library</p>
     */
    @NameInMap("LibName")
    public String libName;

    /**
     * <p>The matching mode of the keyword library. A value of sentence indicates exact match, where a hit occurs only when the text is exactly the same as the keyword. A value of contain indicates inclusion match, where a hit occurs when the text contains the keyword. If this parameter is not specified, the configuration is not modified. The default value is contain.</p>
     * 
     * <strong>example:</strong>
     * <p>contain</p>
     */
    @NameInMap("MatchMode")
    public String matchMode;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The tenant code.</p>
     * <ul>
     * <li>desensitize: desensitization library.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>desensitize</p>
     */
    @NameInMap("TenantCode")
    public String tenantCode;

    public static UpdateKeywordLibRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateKeywordLibRequest self = new UpdateKeywordLibRequest();
        return TeaModel.build(map, self);
    }

    public UpdateKeywordLibRequest setDistanceEnabled(Boolean distanceEnabled) {
        this.distanceEnabled = distanceEnabled;
        return this;
    }
    public Boolean getDistanceEnabled() {
        return this.distanceEnabled;
    }

    public UpdateKeywordLibRequest setDistanceValue(Integer distanceValue) {
        this.distanceValue = distanceValue;
        return this;
    }
    public Integer getDistanceValue() {
        return this.distanceValue;
    }

    public UpdateKeywordLibRequest setLibId(String libId) {
        this.libId = libId;
        return this;
    }
    public String getLibId() {
        return this.libId;
    }

    public UpdateKeywordLibRequest setLibName(String libName) {
        this.libName = libName;
        return this;
    }
    public String getLibName() {
        return this.libName;
    }

    public UpdateKeywordLibRequest setMatchMode(String matchMode) {
        this.matchMode = matchMode;
        return this;
    }
    public String getMatchMode() {
        return this.matchMode;
    }

    public UpdateKeywordLibRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public UpdateKeywordLibRequest setTenantCode(String tenantCode) {
        this.tenantCode = tenantCode;
        return this;
    }
    public String getTenantCode() {
        return this.tenantCode;
    }

}
