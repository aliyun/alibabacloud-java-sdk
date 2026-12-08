// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class ModifySupabaseAutoScalePolicyRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable <strong>automatic start and stop</strong>. Valid values:</p>
     * <ul>
     * <li>true: Enabled. After this feature is enabled, Supabase automatically pauses and resumes based on traffic.</li>
     * <li>false: Disabled. After this feature is disabled, the automatic start and stop feature for Supabase is turned off.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AutoScale")
    public Boolean autoScale;

    /**
     * <p>The idle time for automatic start and stop, in hours.</p>
     * 
     * <strong>example:</strong>
     * <p>0.5</p>
     */
    @NameInMap("IdleTimeHours")
    public String idleTimeHours;

    /**
     * <p>The ID of the Supabase project. You can log on to the Supabase page in the console to obtain the workspace ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>sbp-tyarplz****</p>
     */
    @NameInMap("ProjectId")
    public String projectId;

    /**
     * <p>The region ID of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static ModifySupabaseAutoScalePolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifySupabaseAutoScalePolicyRequest self = new ModifySupabaseAutoScalePolicyRequest();
        return TeaModel.build(map, self);
    }

    public ModifySupabaseAutoScalePolicyRequest setAutoScale(Boolean autoScale) {
        this.autoScale = autoScale;
        return this;
    }
    public Boolean getAutoScale() {
        return this.autoScale;
    }

    public ModifySupabaseAutoScalePolicyRequest setIdleTimeHours(String idleTimeHours) {
        this.idleTimeHours = idleTimeHours;
        return this;
    }
    public String getIdleTimeHours() {
        return this.idleTimeHours;
    }

    public ModifySupabaseAutoScalePolicyRequest setProjectId(String projectId) {
        this.projectId = projectId;
        return this;
    }
    public String getProjectId() {
        return this.projectId;
    }

    public ModifySupabaseAutoScalePolicyRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
