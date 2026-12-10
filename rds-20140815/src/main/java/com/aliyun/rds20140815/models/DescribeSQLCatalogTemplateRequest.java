// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeSQLCatalogTemplateRequest extends TeaModel {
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
     * <p>Specifies whether to return anomaly evidence. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IncludeAnomalyEvidence")
    public Boolean includeAnomalyEvidence;

    /**
     * <p>Specifies whether to return the template body. Default value: false. Enable this parameter only when necessary.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IncludeSQL")
    public Boolean includeSQL;

    /**
     * <p>The ID of the region where the instance resides. The request uses the ApsaraDB RDS endpoint of this region.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the SQL template.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
     */
    @NameInMap("TemplateId")
    public String templateId;

    public static DescribeSQLCatalogTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSQLCatalogTemplateRequest self = new DescribeSQLCatalogTemplateRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSQLCatalogTemplateRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public DescribeSQLCatalogTemplateRequest setIncludeAnomalyEvidence(Boolean includeAnomalyEvidence) {
        this.includeAnomalyEvidence = includeAnomalyEvidence;
        return this;
    }
    public Boolean getIncludeAnomalyEvidence() {
        return this.includeAnomalyEvidence;
    }

    public DescribeSQLCatalogTemplateRequest setIncludeSQL(Boolean includeSQL) {
        this.includeSQL = includeSQL;
        return this;
    }
    public Boolean getIncludeSQL() {
        return this.includeSQL;
    }

    public DescribeSQLCatalogTemplateRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeSQLCatalogTemplateRequest setTemplateId(String templateId) {
        this.templateId = templateId;
        return this;
    }
    public String getTemplateId() {
        return this.templateId;
    }

}
