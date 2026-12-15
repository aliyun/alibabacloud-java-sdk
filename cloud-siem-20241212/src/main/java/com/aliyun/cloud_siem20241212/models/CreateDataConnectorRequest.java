// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class CreateDataConnectorRequest extends TeaModel {
    /**
     * <p>The ID of the configuration item for the Kafka or S3 instance connected to the data connector in the multi-cloud configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>kafkaconsumer-ap-guangzhou.cls.tencentyun.com:9095_xxxxx</p>
     */
    @NameInMap("AuthConfigId")
    public String authConfigId;

    /**
     * <p>The cloud service to which the authentication configuration belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>salesForceRestAPI</p>
     */
    @NameInMap("AuthConfigProduct")
    public String authConfigProduct;

    /**
     * <p>The name of the authentication vendor.</p>
     * 
     * <strong>example:</strong>
     * <p>SALESFORCE</p>
     */
    @NameInMap("AuthConfigVendor")
    public String authConfigVendor;

    /**
     * <p>The configuration information of the data connector.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;{&quot;endpoint&quot;:&quot;kafkaconsumer-ap-guangzhou.cls.tencentyun.com:9095&quot;,&quot;topics&quot;:&quot;topic1&quot;,&quot;valueType&quot;:&quot;json&quot;}&quot;</p>
     */
    @NameInMap("DataConnectorConfig")
    public String dataConnectorConfig;

    /**
     * <p>The enabling status. Valid values:</p>
     * <ul>
     * <li>&quot;enabled&quot;</li>
     * <li>&quot;disabled&quot;</li>
     * </ul>
     * <p>Default value: &quot;enabled&quot;.</p>
     * 
     * <strong>example:</strong>
     * <p>enabled</p>
     */
    @NameInMap("DataConnectorStatus")
    public String dataConnectorStatus;

    /**
     * <p>The type of the data connector. Valid values:
     * ● &quot;oss&quot;
     * ● &quot;s3&quot;
     * ● &quot;kafka&quot;</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>kafka</p>
     */
    @NameInMap("DataConnectorType")
    public String dataConnectorType;

    /**
     * <p>The ID of the destination data source.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ds-0007ct2j06dmp3e87y2p</p>
     */
    @NameInMap("DestDataSourceId")
    public String destDataSourceId;

    /**
     * <p>The language of the response message. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong> (default): Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The project of the destination data source.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>aliyun-cloudsiem-data-173326*******-cn-hangzhou</p>
     */
    @NameInMap("LogProjectName")
    public String logProjectName;

    /**
     * <p>The region of the destination data source.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("LogRegionId")
    public String logRegionId;

    /**
     * <p>The Logstore of the destination data source.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-rds-sqlaudit</p>
     */
    @NameInMap("LogStoreName")
    public String logStoreName;

    /**
     * <p>The region where the data management center of Threat Analysis is located. You must select the region of the management center based on the region where your assets are located. Valid values:</p>
     * <ul>
     * <li>cn-hangzhou: The assets are located in the Chinese mainland.</li>
     * <li>ap-southeast-1: The assets are located outside the Chinese mainland.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the user whose perspective the administrator switches to.</p>
     * 
     * <strong>example:</strong>
     * <p>113091674488****</p>
     */
    @NameInMap("RoleFor")
    public Long roleFor;

    /**
     * <p>The type of the source data source. Examples:</p>
     * <ul>
     * <li>&quot;oss&quot;</li>
     * <li>&quot;kafka&quot;</li>
     * <li>&quot;s3&quot;</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>oss</p>
     */
    @NameInMap("SrcDataType")
    public String srcDataType;

    public static CreateDataConnectorRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDataConnectorRequest self = new CreateDataConnectorRequest();
        return TeaModel.build(map, self);
    }

    public CreateDataConnectorRequest setAuthConfigId(String authConfigId) {
        this.authConfigId = authConfigId;
        return this;
    }
    public String getAuthConfigId() {
        return this.authConfigId;
    }

    public CreateDataConnectorRequest setAuthConfigProduct(String authConfigProduct) {
        this.authConfigProduct = authConfigProduct;
        return this;
    }
    public String getAuthConfigProduct() {
        return this.authConfigProduct;
    }

    public CreateDataConnectorRequest setAuthConfigVendor(String authConfigVendor) {
        this.authConfigVendor = authConfigVendor;
        return this;
    }
    public String getAuthConfigVendor() {
        return this.authConfigVendor;
    }

    public CreateDataConnectorRequest setDataConnectorConfig(String dataConnectorConfig) {
        this.dataConnectorConfig = dataConnectorConfig;
        return this;
    }
    public String getDataConnectorConfig() {
        return this.dataConnectorConfig;
    }

    public CreateDataConnectorRequest setDataConnectorStatus(String dataConnectorStatus) {
        this.dataConnectorStatus = dataConnectorStatus;
        return this;
    }
    public String getDataConnectorStatus() {
        return this.dataConnectorStatus;
    }

    public CreateDataConnectorRequest setDataConnectorType(String dataConnectorType) {
        this.dataConnectorType = dataConnectorType;
        return this;
    }
    public String getDataConnectorType() {
        return this.dataConnectorType;
    }

    public CreateDataConnectorRequest setDestDataSourceId(String destDataSourceId) {
        this.destDataSourceId = destDataSourceId;
        return this;
    }
    public String getDestDataSourceId() {
        return this.destDataSourceId;
    }

    public CreateDataConnectorRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public CreateDataConnectorRequest setLogProjectName(String logProjectName) {
        this.logProjectName = logProjectName;
        return this;
    }
    public String getLogProjectName() {
        return this.logProjectName;
    }

    public CreateDataConnectorRequest setLogRegionId(String logRegionId) {
        this.logRegionId = logRegionId;
        return this;
    }
    public String getLogRegionId() {
        return this.logRegionId;
    }

    public CreateDataConnectorRequest setLogStoreName(String logStoreName) {
        this.logStoreName = logStoreName;
        return this;
    }
    public String getLogStoreName() {
        return this.logStoreName;
    }

    public CreateDataConnectorRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateDataConnectorRequest setRoleFor(Long roleFor) {
        this.roleFor = roleFor;
        return this;
    }
    public Long getRoleFor() {
        return this.roleFor;
    }

    public CreateDataConnectorRequest setSrcDataType(String srcDataType) {
        this.srcDataType = srcDataType;
        return this;
    }
    public String getSrcDataType() {
        return this.srcDataType;
    }

}
