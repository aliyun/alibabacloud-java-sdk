// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class ModifyCloudDriveServiceRequest extends TeaModel {
    /**
     * <p>Specifies whether to allow users to log on to the cloud disk by using a software client.</p>
     * 
     * <strong>example:</strong>
     * <p>ON</p>
     */
    @NameInMap("AllowClientDisplay")
    public String allowClientDisplay;

    /**
     * <p>Specifies whether to automatically create a personal space for a cloud disk user after the user is successfully added in user management.</p>
     * 
     * <strong>example:</strong>
     * <p>ON</p>
     */
    @NameInMap("AutoCreateUserEnable")
    public String autoCreateUserEnable;

    /**
     * <p>The maximum personal space capacity for a user during the automatic creation of a cloud disk user, in bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>536870912</p>
     */
    @NameInMap("AutoCreateUserMaxSize")
    public Long autoCreateUserMaxSize;

    /**
     * <p>The ID of the Wuying cloud disk.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou+cds-346063****</p>
     */
    @NameInMap("CdsId")
    public String cdsId;

    /**
     * <p>The name of the Wuying cloud disk.</p>
     * 
     * <strong>example:</strong>
     * <p>Wuying cloud disk</p>
     */
    @NameInMap("CdsName")
    public String cdsName;

    /**
     * <p>The maximum storage capacity of the cloud disk, in bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>536870912000</p>
     */
    @NameInMap("MaxSize")
    public Long maxSize;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static ModifyCloudDriveServiceRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyCloudDriveServiceRequest self = new ModifyCloudDriveServiceRequest();
        return TeaModel.build(map, self);
    }

    public ModifyCloudDriveServiceRequest setAllowClientDisplay(String allowClientDisplay) {
        this.allowClientDisplay = allowClientDisplay;
        return this;
    }
    public String getAllowClientDisplay() {
        return this.allowClientDisplay;
    }

    public ModifyCloudDriveServiceRequest setAutoCreateUserEnable(String autoCreateUserEnable) {
        this.autoCreateUserEnable = autoCreateUserEnable;
        return this;
    }
    public String getAutoCreateUserEnable() {
        return this.autoCreateUserEnable;
    }

    public ModifyCloudDriveServiceRequest setAutoCreateUserMaxSize(Long autoCreateUserMaxSize) {
        this.autoCreateUserMaxSize = autoCreateUserMaxSize;
        return this;
    }
    public Long getAutoCreateUserMaxSize() {
        return this.autoCreateUserMaxSize;
    }

    public ModifyCloudDriveServiceRequest setCdsId(String cdsId) {
        this.cdsId = cdsId;
        return this;
    }
    public String getCdsId() {
        return this.cdsId;
    }

    public ModifyCloudDriveServiceRequest setCdsName(String cdsName) {
        this.cdsName = cdsName;
        return this;
    }
    public String getCdsName() {
        return this.cdsName;
    }

    public ModifyCloudDriveServiceRequest setMaxSize(Long maxSize) {
        this.maxSize = maxSize;
        return this;
    }
    public Long getMaxSize() {
        return this.maxSize;
    }

    public ModifyCloudDriveServiceRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
