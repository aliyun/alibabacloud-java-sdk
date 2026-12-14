// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class ModifySQLCatalogProfileRequest extends TeaModel {
    /**
     * <p>The RDS instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-example</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>The profile version that was read, which is used for concurrent update checks.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ExpectedProfileVersion")
    public Long expectedProfileVersion;

    /**
     * <p>The manually confirmed or revised profile fields. Pass an empty object to clear the manual profile.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("ManualProfile")
    public java.util.Map<String, ?> manualProfile;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The tags of the template. A maximum of 20 tags are allowed. Pass an empty array to clear the tags.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;example&quot;]</p>
     */
    @NameInMap("Tags")
    public java.util.List<String> tags;

    /**
     * <p>The ID of the SQL template.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
     */
    @NameInMap("TemplateId")
    public String templateId;

    public static ModifySQLCatalogProfileRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifySQLCatalogProfileRequest self = new ModifySQLCatalogProfileRequest();
        return TeaModel.build(map, self);
    }

    public ModifySQLCatalogProfileRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public ModifySQLCatalogProfileRequest setExpectedProfileVersion(Long expectedProfileVersion) {
        this.expectedProfileVersion = expectedProfileVersion;
        return this;
    }
    public Long getExpectedProfileVersion() {
        return this.expectedProfileVersion;
    }

    public ModifySQLCatalogProfileRequest setManualProfile(java.util.Map<String, ?> manualProfile) {
        this.manualProfile = manualProfile;
        return this;
    }
    public java.util.Map<String, ?> getManualProfile() {
        return this.manualProfile;
    }

    public ModifySQLCatalogProfileRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ModifySQLCatalogProfileRequest setTags(java.util.List<String> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.List<String> getTags() {
        return this.tags;
    }

    public ModifySQLCatalogProfileRequest setTemplateId(String templateId) {
        this.templateId = templateId;
        return this;
    }
    public String getTemplateId() {
        return this.templateId;
    }

}
