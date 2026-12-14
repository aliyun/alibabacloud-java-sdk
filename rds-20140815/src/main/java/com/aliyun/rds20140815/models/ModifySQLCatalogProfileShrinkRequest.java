// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class ModifySQLCatalogProfileShrinkRequest extends TeaModel {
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
    public String manualProfileShrink;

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
    public String tagsShrink;

    /**
     * <p>The ID of the SQL template.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
     */
    @NameInMap("TemplateId")
    public String templateId;

    public static ModifySQLCatalogProfileShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifySQLCatalogProfileShrinkRequest self = new ModifySQLCatalogProfileShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ModifySQLCatalogProfileShrinkRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public ModifySQLCatalogProfileShrinkRequest setExpectedProfileVersion(Long expectedProfileVersion) {
        this.expectedProfileVersion = expectedProfileVersion;
        return this;
    }
    public Long getExpectedProfileVersion() {
        return this.expectedProfileVersion;
    }

    public ModifySQLCatalogProfileShrinkRequest setManualProfileShrink(String manualProfileShrink) {
        this.manualProfileShrink = manualProfileShrink;
        return this;
    }
    public String getManualProfileShrink() {
        return this.manualProfileShrink;
    }

    public ModifySQLCatalogProfileShrinkRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ModifySQLCatalogProfileShrinkRequest setTagsShrink(String tagsShrink) {
        this.tagsShrink = tagsShrink;
        return this;
    }
    public String getTagsShrink() {
        return this.tagsShrink;
    }

    public ModifySQLCatalogProfileShrinkRequest setTemplateId(String templateId) {
        this.templateId = templateId;
        return this;
    }
    public String getTemplateId() {
        return this.templateId;
    }

}
