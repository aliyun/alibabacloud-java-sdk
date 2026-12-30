// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class CreateApsDatasoureRequest extends TeaModel {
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
    public CreateApsDatasoureRequestDatabricksInfo databricksInfo;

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
    public CreateApsDatasoureRequestHiveInfo hiveInfo;

    /**
     * <p>The Kafka information.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;KafkaClusterId&quot;:&quot;alikafka_pre-cn-aaa1a1aaa111&quot;,&quot;KafkaTopic&quot;:&quot;example-topic&quot;}</p>
     */
    @NameInMap("KafkaInfo")
    public CreateApsDatasoureRequestKafkaInfo kafkaInfo;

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
    public CreateApsDatasoureRequestPolarDBMysqlInfo polarDBMysqlInfo;

    /**
     * <p><strong>[Deprecated]</strong> The PolarDB-X data source information. This parameter is not required.</p>
     */
    @NameInMap("PolarDBXInfo")
    public CreateApsDatasoureRequestPolarDBXInfo polarDBXInfo;

    /**
     * <p>The ApsaraDB RDS for MySQL data source information.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;RegionId&quot;:&quot;cn-shanghai&quot;}</p>
     */
    @NameInMap("RdsMysqlInfo")
    public CreateApsDatasoureRequestRdsMysqlInfo rdsMysqlInfo;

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
    public CreateApsDatasoureRequestSlsInfo slsInfo;

    public static CreateApsDatasoureRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateApsDatasoureRequest self = new CreateApsDatasoureRequest();
        return TeaModel.build(map, self);
    }

    public CreateApsDatasoureRequest setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public CreateApsDatasoureRequest setDatabricksInfo(CreateApsDatasoureRequestDatabricksInfo databricksInfo) {
        this.databricksInfo = databricksInfo;
        return this;
    }
    public CreateApsDatasoureRequestDatabricksInfo getDatabricksInfo() {
        return this.databricksInfo;
    }

    public CreateApsDatasoureRequest setDatasourceDescription(String datasourceDescription) {
        this.datasourceDescription = datasourceDescription;
        return this;
    }
    public String getDatasourceDescription() {
        return this.datasourceDescription;
    }

    public CreateApsDatasoureRequest setDatasourceName(String datasourceName) {
        this.datasourceName = datasourceName;
        return this;
    }
    public String getDatasourceName() {
        return this.datasourceName;
    }

    public CreateApsDatasoureRequest setDatasourceType(String datasourceType) {
        this.datasourceType = datasourceType;
        return this;
    }
    public String getDatasourceType() {
        return this.datasourceType;
    }

    public CreateApsDatasoureRequest setHiveInfo(CreateApsDatasoureRequestHiveInfo hiveInfo) {
        this.hiveInfo = hiveInfo;
        return this;
    }
    public CreateApsDatasoureRequestHiveInfo getHiveInfo() {
        return this.hiveInfo;
    }

    public CreateApsDatasoureRequest setKafkaInfo(CreateApsDatasoureRequestKafkaInfo kafkaInfo) {
        this.kafkaInfo = kafkaInfo;
        return this;
    }
    public CreateApsDatasoureRequestKafkaInfo getKafkaInfo() {
        return this.kafkaInfo;
    }

    public CreateApsDatasoureRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }
    public String getMode() {
        return this.mode;
    }

    public CreateApsDatasoureRequest setPolarDBMysqlInfo(CreateApsDatasoureRequestPolarDBMysqlInfo polarDBMysqlInfo) {
        this.polarDBMysqlInfo = polarDBMysqlInfo;
        return this;
    }
    public CreateApsDatasoureRequestPolarDBMysqlInfo getPolarDBMysqlInfo() {
        return this.polarDBMysqlInfo;
    }

    public CreateApsDatasoureRequest setPolarDBXInfo(CreateApsDatasoureRequestPolarDBXInfo polarDBXInfo) {
        this.polarDBXInfo = polarDBXInfo;
        return this;
    }
    public CreateApsDatasoureRequestPolarDBXInfo getPolarDBXInfo() {
        return this.polarDBXInfo;
    }

    public CreateApsDatasoureRequest setRdsMysqlInfo(CreateApsDatasoureRequestRdsMysqlInfo rdsMysqlInfo) {
        this.rdsMysqlInfo = rdsMysqlInfo;
        return this;
    }
    public CreateApsDatasoureRequestRdsMysqlInfo getRdsMysqlInfo() {
        return this.rdsMysqlInfo;
    }

    public CreateApsDatasoureRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateApsDatasoureRequest setSlsInfo(CreateApsDatasoureRequestSlsInfo slsInfo) {
        this.slsInfo = slsInfo;
        return this;
    }
    public CreateApsDatasoureRequestSlsInfo getSlsInfo() {
        return this.slsInfo;
    }

    public static class CreateApsDatasoureRequestDatabricksInfo extends TeaModel {
        /**
         * <p>The access token.</p>
         * 
         * <strong>example:</strong>
         * <p>example****token</p>
         */
        @NameInMap("AccessToken")
        public String accessToken;

        /**
         * <p>The workspace URL.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://workspace.example.com">https://workspace.example.com</a></p>
         */
        @NameInMap("WorkspaceURL")
        public String workspaceURL;

        public static CreateApsDatasoureRequestDatabricksInfo build(java.util.Map<String, ?> map) throws Exception {
            CreateApsDatasoureRequestDatabricksInfo self = new CreateApsDatasoureRequestDatabricksInfo();
            return TeaModel.build(map, self);
        }

        public CreateApsDatasoureRequestDatabricksInfo setAccessToken(String accessToken) {
            this.accessToken = accessToken;
            return this;
        }
        public String getAccessToken() {
            return this.accessToken;
        }

        public CreateApsDatasoureRequestDatabricksInfo setWorkspaceURL(String workspaceURL) {
            this.workspaceURL = workspaceURL;
            return this;
        }
        public String getWorkspaceURL() {
            return this.workspaceURL;
        }

    }

    public static class CreateApsDatasoureRequestHiveInfo extends TeaModel {
        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>c-1234567890abcdef</p>
         */
        @NameInMap("ClusterId")
        public String clusterId;

        /**
         * <p>The IP address and hostname mapping for the Hive data source. Separate the IP address and hostname in each pair with a space, and separate multiple pairs with commas. Replace the IP address and hostname in the example with actual values.</p>
         * 
         * <strong>example:</strong>
         * <p>192.0.2.10 hive-master.example.com,192.0.2.11 hive-worker.example.com</p>
         */
        @NameInMap("HostConfig")
        public String hostConfig;

        /**
         * <p>The metastore endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>thrift://metastore.example.com:9083</p>
         */
        @NameInMap("MetaStoreUri")
        public String metaStoreUri;

        /**
         * <p>The security group.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-uf*******h</p>
         */
        @NameInMap("SecurityGroup")
        public String securityGroup;

        /**
         * <p>The vSwitch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1*****k</p>
         */
        @NameInMap("Vswitch")
        public String vswitch;

        public static CreateApsDatasoureRequestHiveInfo build(java.util.Map<String, ?> map) throws Exception {
            CreateApsDatasoureRequestHiveInfo self = new CreateApsDatasoureRequestHiveInfo();
            return TeaModel.build(map, self);
        }

        public CreateApsDatasoureRequestHiveInfo setClusterId(String clusterId) {
            this.clusterId = clusterId;
            return this;
        }
        public String getClusterId() {
            return this.clusterId;
        }

        public CreateApsDatasoureRequestHiveInfo setHostConfig(String hostConfig) {
            this.hostConfig = hostConfig;
            return this;
        }
        public String getHostConfig() {
            return this.hostConfig;
        }

        public CreateApsDatasoureRequestHiveInfo setMetaStoreUri(String metaStoreUri) {
            this.metaStoreUri = metaStoreUri;
            return this;
        }
        public String getMetaStoreUri() {
            return this.metaStoreUri;
        }

        public CreateApsDatasoureRequestHiveInfo setSecurityGroup(String securityGroup) {
            this.securityGroup = securityGroup;
            return this;
        }
        public String getSecurityGroup() {
            return this.securityGroup;
        }

        public CreateApsDatasoureRequestHiveInfo setVswitch(String vswitch) {
            this.vswitch = vswitch;
            return this;
        }
        public String getVswitch() {
            return this.vswitch;
        }

    }

    public static class CreateApsDatasoureRequestKafkaInfo extends TeaModel {
        /**
         * <p>The Kafka instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>alikafka_pre-cn-aaa1a1aaa111</p>
         */
        @NameInMap("KafkaClusterId")
        public String kafkaClusterId;

        /**
         * <p>The assigned Kafka topic name.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("KafkaTopic")
        public String kafkaTopic;

        public static CreateApsDatasoureRequestKafkaInfo build(java.util.Map<String, ?> map) throws Exception {
            CreateApsDatasoureRequestKafkaInfo self = new CreateApsDatasoureRequestKafkaInfo();
            return TeaModel.build(map, self);
        }

        public CreateApsDatasoureRequestKafkaInfo setKafkaClusterId(String kafkaClusterId) {
            this.kafkaClusterId = kafkaClusterId;
            return this;
        }
        public String getKafkaClusterId() {
            return this.kafkaClusterId;
        }

        public CreateApsDatasoureRequestKafkaInfo setKafkaTopic(String kafkaTopic) {
            this.kafkaTopic = kafkaTopic;
            return this;
        }
        public String getKafkaTopic() {
            return this.kafkaTopic;
        }

    }

    public static class CreateApsDatasoureRequestPolarDBMysqlInfo extends TeaModel {
        /**
         * <p>Specifies whether cross-account access is used. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The current network instance is a cross-account resource.</li>
         * <li><strong>false</strong>: The current network instance is a resource within the current account.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Across")
        public Boolean across;

        /**
         * <p>The cross-account role.</p>
         * 
         * <strong>example:</strong>
         * <p>test-role</p>
         */
        @NameInMap("AcrossRole")
        public String acrossRole;

        /**
         * <p>The cross-account UID.</p>
         * 
         * <strong>example:</strong>
         * <p>123456789*</p>
         */
        @NameInMap("AcrossUid")
        public String acrossUid;

        /**
         * <p>The connection endpoint of the PolarDB for MySQL data source, in the format of jdbc:polar://<hostname>:<port>. Replace the hostname and port in the example with actual values.</p>
         * 
         * <strong>example:</strong>
         * <p>jdbc:polar://polardb-mysql.example.com:3306</p>
         */
        @NameInMap("ConnectUrl")
        public String connectUrl;

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>pc-bp*********</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The password.</p>
         * 
         * <strong>example:</strong>
         * <p>Example****123!</p>
         */
        @NameInMap("Password")
        public String password;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The security group.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-******</p>
         */
        @NameInMap("SecurityGroup")
        public String securityGroup;

        /**
         * <p>The username.</p>
         * 
         * <strong>example:</strong>
         * <p>test-user-name</p>
         */
        @NameInMap("UserName")
        public String userName;

        public static CreateApsDatasoureRequestPolarDBMysqlInfo build(java.util.Map<String, ?> map) throws Exception {
            CreateApsDatasoureRequestPolarDBMysqlInfo self = new CreateApsDatasoureRequestPolarDBMysqlInfo();
            return TeaModel.build(map, self);
        }

        public CreateApsDatasoureRequestPolarDBMysqlInfo setAcross(Boolean across) {
            this.across = across;
            return this;
        }
        public Boolean getAcross() {
            return this.across;
        }

        public CreateApsDatasoureRequestPolarDBMysqlInfo setAcrossRole(String acrossRole) {
            this.acrossRole = acrossRole;
            return this;
        }
        public String getAcrossRole() {
            return this.acrossRole;
        }

        public CreateApsDatasoureRequestPolarDBMysqlInfo setAcrossUid(String acrossUid) {
            this.acrossUid = acrossUid;
            return this;
        }
        public String getAcrossUid() {
            return this.acrossUid;
        }

        public CreateApsDatasoureRequestPolarDBMysqlInfo setConnectUrl(String connectUrl) {
            this.connectUrl = connectUrl;
            return this;
        }
        public String getConnectUrl() {
            return this.connectUrl;
        }

        public CreateApsDatasoureRequestPolarDBMysqlInfo setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public CreateApsDatasoureRequestPolarDBMysqlInfo setPassword(String password) {
            this.password = password;
            return this;
        }
        public String getPassword() {
            return this.password;
        }

        public CreateApsDatasoureRequestPolarDBMysqlInfo setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public CreateApsDatasoureRequestPolarDBMysqlInfo setSecurityGroup(String securityGroup) {
            this.securityGroup = securityGroup;
            return this;
        }
        public String getSecurityGroup() {
            return this.securityGroup;
        }

        public CreateApsDatasoureRequestPolarDBMysqlInfo setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

    public static class CreateApsDatasoureRequestPolarDBXInfo extends TeaModel {
        /**
         * <p><strong>[Deprecated]</strong> The PolarDB-X instance ID. This parameter is not required.</p>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li></li>
         * </ul>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        public static CreateApsDatasoureRequestPolarDBXInfo build(java.util.Map<String, ?> map) throws Exception {
            CreateApsDatasoureRequestPolarDBXInfo self = new CreateApsDatasoureRequestPolarDBXInfo();
            return TeaModel.build(map, self);
        }

        public CreateApsDatasoureRequestPolarDBXInfo setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

    }

    public static class CreateApsDatasoureRequestRdsMysqlInfo extends TeaModel {
        /**
         * <p>The connection endpoint of the ApsaraDB RDS for MySQL read-only instance, in the format of jdbc:mysql://<hostname>:<port>. Replace the hostname and port in the example with actual values.</p>
         * 
         * <strong>example:</strong>
         * <p>jdbc:mysql://rds-mysql.example.com:3306</p>
         */
        @NameInMap("ConnectUrl")
        public String connectUrl;

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-xxxxxxx</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The password.</p>
         * 
         * <strong>example:</strong>
         * <p>Example****123!</p>
         */
        @NameInMap("Password")
        public String password;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The security group.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-******</p>
         */
        @NameInMap("SecurityGroup")
        public String securityGroup;

        /**
         * <p>The username.</p>
         * 
         * <strong>example:</strong>
         * <p>username</p>
         */
        @NameInMap("UserName")
        public String userName;

        public static CreateApsDatasoureRequestRdsMysqlInfo build(java.util.Map<String, ?> map) throws Exception {
            CreateApsDatasoureRequestRdsMysqlInfo self = new CreateApsDatasoureRequestRdsMysqlInfo();
            return TeaModel.build(map, self);
        }

        public CreateApsDatasoureRequestRdsMysqlInfo setConnectUrl(String connectUrl) {
            this.connectUrl = connectUrl;
            return this;
        }
        public String getConnectUrl() {
            return this.connectUrl;
        }

        public CreateApsDatasoureRequestRdsMysqlInfo setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public CreateApsDatasoureRequestRdsMysqlInfo setPassword(String password) {
            this.password = password;
            return this;
        }
        public String getPassword() {
            return this.password;
        }

        public CreateApsDatasoureRequestRdsMysqlInfo setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public CreateApsDatasoureRequestRdsMysqlInfo setSecurityGroup(String securityGroup) {
            this.securityGroup = securityGroup;
            return this;
        }
        public String getSecurityGroup() {
            return this.securityGroup;
        }

        public CreateApsDatasoureRequestRdsMysqlInfo setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

    public static class CreateApsDatasoureRequestSlsInfo extends TeaModel {
        /**
         * <p>Specifies whether cross-account access is used.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Across")
        public Boolean across;

        /**
         * <p>The cross-account role name.</p>
         * 
         * <strong>example:</strong>
         * <p>yyy</p>
         */
        @NameInMap("AcrossRole")
        public String acrossRole;

        /**
         * <p>The cross-account UID.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("AcrossUid")
        public String acrossUid;

        /**
         * <p>The Simple Log Service (SLS) project.</p>
         * 
         * <strong>example:</strong>
         * <p>test-project</p>
         */
        @NameInMap("Project")
        public String project;

        /**
         * <p>The region ID of the source cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("SourceRegionId")
        public String sourceRegionId;

        /**
         * <p>The SLS Logstore name.</p>
         * 
         * <strong>example:</strong>
         * <p>test-store</p>
         */
        @NameInMap("Store")
        public String store;

        public static CreateApsDatasoureRequestSlsInfo build(java.util.Map<String, ?> map) throws Exception {
            CreateApsDatasoureRequestSlsInfo self = new CreateApsDatasoureRequestSlsInfo();
            return TeaModel.build(map, self);
        }

        public CreateApsDatasoureRequestSlsInfo setAcross(Boolean across) {
            this.across = across;
            return this;
        }
        public Boolean getAcross() {
            return this.across;
        }

        public CreateApsDatasoureRequestSlsInfo setAcrossRole(String acrossRole) {
            this.acrossRole = acrossRole;
            return this;
        }
        public String getAcrossRole() {
            return this.acrossRole;
        }

        public CreateApsDatasoureRequestSlsInfo setAcrossUid(String acrossUid) {
            this.acrossUid = acrossUid;
            return this;
        }
        public String getAcrossUid() {
            return this.acrossUid;
        }

        public CreateApsDatasoureRequestSlsInfo setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public CreateApsDatasoureRequestSlsInfo setSourceRegionId(String sourceRegionId) {
            this.sourceRegionId = sourceRegionId;
            return this;
        }
        public String getSourceRegionId() {
            return this.sourceRegionId;
        }

        public CreateApsDatasoureRequestSlsInfo setStore(String store) {
            this.store = store;
            return this;
        }
        public String getStore() {
            return this.store;
        }

    }

}
