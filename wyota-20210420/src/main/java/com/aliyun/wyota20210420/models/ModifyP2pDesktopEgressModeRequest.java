// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class ModifyP2pDesktopEgressModeRequest extends TeaModel {
    /**
     * <p>The instance ID of the cloud desktop.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ecd-7gghnwdsgst8ysg1m</p>
     */
    @NameInMap("DesktopId")
    public String desktopId;

    /**
     * <p>The egress mode for a single P2P desktop. Valid values: DIRECT (direct cloud egress) and BACKFLOW (user backflow).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>DIRECT</p>
     */
    @NameInMap("EgressMode")
    public String egressMode;

    /**
     * <p>The region ID of the cloud desktop, such as cn-hangzhou.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static ModifyP2pDesktopEgressModeRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyP2pDesktopEgressModeRequest self = new ModifyP2pDesktopEgressModeRequest();
        return TeaModel.build(map, self);
    }

    public ModifyP2pDesktopEgressModeRequest setDesktopId(String desktopId) {
        this.desktopId = desktopId;
        return this;
    }
    public String getDesktopId() {
        return this.desktopId;
    }

    public ModifyP2pDesktopEgressModeRequest setEgressMode(String egressMode) {
        this.egressMode = egressMode;
        return this;
    }
    public String getEgressMode() {
        return this.egressMode;
    }

    public ModifyP2pDesktopEgressModeRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
