// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class CreateApsDatasoureShrinkRequest extends TeaModel {
    /**
     * <p>The cluster ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>amv-xxxxx</p>
     */
    @NameInMap("DBClusterId")
    public String DBClusterId;

    /**
     * <p>The Databricks data source information.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;WorkspaceURL&quot;:&quot;<a href="https://workspace.example.com%22%7D">https://workspace.example.com&quot;}</a></p>
     */
    @NameInMap("DatabricksInfo")
    public String databricksInfoShrink;

    /**
     * <p>The data source description.</p>
     * 
     * <strong>example:</strong>
     * <p>description</p>
     */
    @NameInMap("DatasourceDescription")
    public String datasourceDescription;

    /**
     * <p>The data source name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>sls-******</p>
     */
    @NameInMap("DatasourceName")
    public String datasourceName;

    /**
     * <p>The data source type.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>KAFKA</p>
     */
    @NameInMap("DatasourceType")
    public String datasourceType;

    /**
     * <p>The Hive data source information.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Vswitch&quot;:&quot;vsw-bp1*<strong><strong>k&quot;,&quot;SecurityGroup&quot;:&quot;sg-uf</strong></strong>***h&quot;}</p>
     */
    @NameInMap("HiveInfo")
    public String hiveInfoShrink;

    /**
     * <p>The Kafka information.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;KafkaClusterId&quot;:&quot;alikafka_pre-cn-aaa1a1aaa111&quot;,&quot;KafkaTopic&quot;:&quot;example-topic&quot;}</p>
     */
    @NameInMap("KafkaInfo")
    public String kafkaInfoShrink;

    /**
     * <p>The mode.</p>
     * 
     * <strong>example:</strong>
     * <p>ALI_CLOUD_INSTANCE</p>
     */
    @NameInMap("Mode")
    public String mode;

    /**
     * <p>The PolarDB for MySQL data source information.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;RegionId&quot;:&quot;cn-shanghai&quot;}</p>
     */
    @NameInMap("PolarDBMysqlInfo")
    public String polarDBMysqlInfoShrink;

    /**
     * <p><strong>[Deprecated]</strong> The PolarDB-X data source information. This parameter is not required.</p>
     */
    @NameInMap("PolarDBXInfo")
    public String polarDBXInfoShrink;

    /**
     * <p>The ApsaraDB RDS for MySQL data source information.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;RegionId&quot;:&quot;cn-shanghai&quot;}</p>
     */
    @NameInMap("RdsMysqlInfo")
    public String rdsMysqlInfoShrink;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The Simple Log Service (SLS) information.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Project&quot;:&quot;example-project&quot;,&quot;Store&quot;:&quot;example-logstore&quot;,&quot;Across&quot;:false}</p>
     */
    @NameInMap("SlsInfo")
    public String slsInfoShrink;

    public static CreateApsDatasoureShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateApsDatasoureShrinkRequest self = new CreateApsDatasoureShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateApsDatasoureShrinkRequest setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public CreateApsDatasoureShrinkRequest setDatabricksInfoShrink(String databricksInfoShrink) {
        this.databricksInfoShrink = databricksInfoShrink;
        return this;
    }
    public String getDatabricksInfoShrink() {
        return this.databricksInfoShrink;
    }

    public CreateApsDatasoureShrinkRequest setDatasourceDescription(String datasourceDescription) {
        this.datasourceDescription = datasourceDescription;
        return this;
    }
    public String getDatasourceDescription() {
        return this.datasourceDescription;
    }

    public CreateApsDatasoureShrinkRequest setDatasourceName(String datasourceName) {
        this.datasourceName = datasourceName;
        return this;
    }
    public String getDatasourceName() {
        return this.datasourceName;
    }

    public CreateApsDatasoureShrinkRequest setDatasourceType(String datasourceType) {
        this.datasourceType = datasourceType;
        return this;
    }
    public String getDatasourceType() {
        return this.datasourceType;
    }

    public CreateApsDatasoureShrinkRequest setHiveInfoShrink(String hiveInfoShrink) {
        this.hiveInfoShrink = hiveInfoShrink;
        return this;
    }
    public String getHiveInfoShrink() {
        return this.hiveInfoShrink;
    }

    public CreateApsDatasoureShrinkRequest setKafkaInfoShrink(String kafkaInfoShrink) {
        this.kafkaInfoShrink = kafkaInfoShrink;
        return this;
    }
    public String getKafkaInfoShrink() {
        return this.kafkaInfoShrink;
    }

    public CreateApsDatasoureShrinkRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }
    public String getMode() {
        return this.mode;
    }

    public CreateApsDatasoureShrinkRequest setPolarDBMysqlInfoShrink(String polarDBMysqlInfoShrink) {
        this.polarDBMysqlInfoShrink = polarDBMysqlInfoShrink;
        return this;
    }
    public String getPolarDBMysqlInfoShrink() {
        return this.polarDBMysqlInfoShrink;
    }

    public CreateApsDatasoureShrinkRequest setPolarDBXInfoShrink(String polarDBXInfoShrink) {
        this.polarDBXInfoShrink = polarDBXInfoShrink;
        return this;
    }
    public String getPolarDBXInfoShrink() {
        return this.polarDBXInfoShrink;
    }

    public CreateApsDatasoureShrinkRequest setRdsMysqlInfoShrink(String rdsMysqlInfoShrink) {
        this.rdsMysqlInfoShrink = rdsMysqlInfoShrink;
        return this;
    }
    public String getRdsMysqlInfoShrink() {
        return this.rdsMysqlInfoShrink;
    }

    public CreateApsDatasoureShrinkRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateApsDatasoureShrinkRequest setSlsInfoShrink(String slsInfoShrink) {
        this.slsInfoShrink = slsInfoShrink;
        return this;
    }
    public String getSlsInfoShrink() {
        return this.slsInfoShrink;
    }

}
