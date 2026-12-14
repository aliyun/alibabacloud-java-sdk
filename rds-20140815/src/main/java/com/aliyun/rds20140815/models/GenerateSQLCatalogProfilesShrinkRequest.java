// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class GenerateSQLCatalogProfilesShrinkRequest extends TeaModel {
    /**
     * <p>The ID of the ApsaraDB RDS instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-example</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>Specifies whether to forcibly regenerate existing profiles. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Force")
    public Boolean force;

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
     * <p>The IDs of the templates for which you want to generate profiles. You can specify 1 to 100 template IDs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa&quot;]</p>
     */
    @NameInMap("TemplateIds")
    public String templateIdsShrink;

    public static GenerateSQLCatalogProfilesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        GenerateSQLCatalogProfilesShrinkRequest self = new GenerateSQLCatalogProfilesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public GenerateSQLCatalogProfilesShrinkRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public GenerateSQLCatalogProfilesShrinkRequest setForce(Boolean force) {
        this.force = force;
        return this;
    }
    public Boolean getForce() {
        return this.force;
    }

    public GenerateSQLCatalogProfilesShrinkRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public GenerateSQLCatalogProfilesShrinkRequest setTemplateIdsShrink(String templateIdsShrink) {
        this.templateIdsShrink = templateIdsShrink;
        return this;
    }
    public String getTemplateIdsShrink() {
        return this.templateIdsShrink;
    }

}
