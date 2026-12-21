// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sddp20260120.models;

import com.aliyun.tea.*;

public class CreateDataAssetRequest extends TeaModel {
    /**
     * <p>The list of data assets to be authorized. The list must contain at least one item. Each item must provide <code>InstanceId</code> and specify the asset type by using <code>ProductCode</code> or <code>ProductId</code>.</p>
     */
    @NameInMap("DataAssetList")
    public java.util.List<CreateDataAssetRequestDataAssetList> dataAssetList;

    /**
     * <p>The language code used in the request. Example for Simplified Chinese: <code>zh_cn</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>zh_cn</p>
     */
    @NameInMap("Lang")
    public String lang;

    public static CreateDataAssetRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDataAssetRequest self = new CreateDataAssetRequest();
        return TeaModel.build(map, self);
    }

    public CreateDataAssetRequest setDataAssetList(java.util.List<CreateDataAssetRequestDataAssetList> dataAssetList) {
        this.dataAssetList = dataAssetList;
        return this;
    }
    public java.util.List<CreateDataAssetRequestDataAssetList> getDataAssetList() {
        return this.dataAssetList;
    }

    public CreateDataAssetRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public static class CreateDataAssetRequestDataAssetList extends TeaModel {
        /**
         * <p>Specifies whether to enable data auditing. This parameter applies only to assets that support data auditing. Valid values:</p>
         * <ul>
         * <li><code>Enable</code>: enables data auditing.</li>
         * <li><code>Disable</code>: disables data auditing.</li>
         * </ul>
         * <p>Omit this field if you do not need to configure this feature.</p>
         * 
         * <strong>example:</strong>
         * <p>Enable</p>
         */
        @NameInMap("AuditStatus")
        public String auditStatus;

        /**
         * <p>Specifies whether to enable configuration risk detection. This parameter applies only to assets that support configuration risk detection. Valid values:</p>
         * <ul>
         * <li><code>Enable</code>: enables configuration risk detection.</li>
         * <li><code>Disable</code>: disables configuration risk detection.</li>
         * </ul>
         * <p>Omit this field if you do not need to configure this feature.</p>
         * 
         * <strong>example:</strong>
         * <p>Enable</p>
         */
        @NameInMap("ConfigRiskStatus")
        public String configRiskStatus;

        /**
         * <p>The names of the databases involved in this authorization. Separate multiple names with commas (,). This parameter is required when you enable sensitive data detection for assets that require manual database specification.</p>
         * 
         * <strong>example:</strong>
         * <p>sales,inventory</p>
         */
        @NameInMap("DbNames")
        public String dbNames;

        /**
         * <p>Specifies whether to enable data detection and response (DDR). This parameter applies only to assets that support DDR. Valid values:</p>
         * <ul>
         * <li><code>Enable</code>: enables data detection and response.</li>
         * <li><code>Disable</code>: disables data detection and response.</li>
         * </ul>
         * <p>Omit this field if you do not need to configure this feature.</p>
         * 
         * <strong>example:</strong>
         * <p>Enable</p>
         */
        @NameInMap("DdrStatus")
        public String ddrStatus;

        /**
         * <p>The engine type of the destination database.</p>
         * <ul>
         * <li>For a self-managed database on ECS (<code>ProductCode=SelfDB</code> or <code>ProductId=6</code>), specify both <code>EngineType</code> and <code>Port</code> when you grant authorization for the database. For self-managed database detection, you can specify <code>MySQL</code>, <code>SQLServer</code>, <code>PostgreSQL</code>, or <code>Oracle</code> based on the actual engine.</li>
         * <li>For an ApsaraDB instance, this parameter can be omitted if the engine type is included in the synchronized instance metadata. If you manually enable sensitive data detection and the engine type cannot be obtained from the asset metadata, specify the actual engine, such as <code>MongoDB</code>.</li>
         * <li>For assets such as OSS that do not require database connections, this parameter is not required.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>MySQL</p>
         */
        @NameInMap("EngineType")
        public String engineType;

        /**
         * <p>Specifies whether to enable sensitive data detection. Valid values:</p>
         * <ul>
         * <li><code>Enable</code>: enables sensitive data detection.</li>
         * <li><code>Disable</code>: disables sensitive data detection.</li>
         * </ul>
         * <p>Omit this field if you do not need to configure this feature.</p>
         * 
         * <strong>example:</strong>
         * <p>Enable</p>
         */
        @NameInMap("IdentifyStatus")
        public String identifyStatus;

        /**
         * <p>Specifies whether to automatically enable sensitive data detection for databases that are subsequently added to the instance. This parameter applies only to database instances that support automatic authorization. Valid values:</p>
         * <ul>
         * <li><code>true</code>: automatically authorizes newly added databases.</li>
         * <li><code>false</code>: disables automatic authorization for newly added databases.</li>
         * </ul>
         */
        @NameInMap("IncrementDbAutoAuth")
        public Boolean incrementDbAutoAuth;

        /**
         * <p>The identifier of the asset in the source product. This parameter is required. For example, specify the bucket name for OSS, the project name for MaxCompute, and the instance ID for RDS.</p>
         * 
         * <strong>example:</strong>
         * <p>example-dsc-bucket</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>Specifies whether to initiate a scan immediately after sensitive data detection is enabled. Valid values:</p>
         * <ul>
         * <li><code>true</code>: initiates a scan immediately.</li>
         * <li><code>false</code>: does not initiate an immediate scan for this authorization.</li>
         * </ul>
         */
        @NameInMap("InstantlyScan")
        public Boolean instantlyScan;

        /**
         * <p>The password of the database account used when you manually authorize sensitive data detection. This parameter is usually specified together with <code>UserName</code>. This parameter can be omitted if existing authorization credentials meet the reuse conditions. The example value is fictitious.</p>
         * 
         * <strong>example:</strong>
         * <p>Example-DbPassword-2026!</p>
         */
        @NameInMap("Password")
        public String password;

        /**
         * <p>The actual listening port of the destination database.</p>
         * <ul>
         * <li>For a self-managed database on ECS (<code>ProductCode=SelfDB</code> or <code>ProductId=6</code>), specify both <code>Port</code> and <code>EngineType</code> to locate the destination database under the instance when you grant authorization for the database. For example, if MySQL listens on port <code>3306</code>, specify <code>3306</code>.</li>
         * <li>For an ApsaraDB instance, this parameter can be omitted if the port is included in the synchronized instance metadata. If you manually enable sensitive data detection and synchronization has not been performed for the specified database or the service cannot obtain the port, you must specify the actual port. For OceanBase, the connection port is obtained by tenant and can be omitted.</li>
         * <li>For assets such as OSS that do not require database connections, this parameter is not required.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>3306</p>
         */
        @NameInMap("Port")
        public Integer port;

        /**
         * <p>The code of the product to which the data asset belongs. This parameter is required if <code>ProductId</code> is not specified. Common valid values include <code>ODPS</code> (MaxCompute), <code>OSS</code>, <code>ADS</code> (AnalyticDB for MySQL), <code>OTS</code> (Tablestore), <code>RDS</code>, <code>SelfDB</code> (self-managed database on ECS), <code>DRDS</code> (PolarDB-X), <code>POLARDB</code>, <code>GPDB</code> (AnalyticDB for PostgreSQL), <code>OB</code> (OceanBase), <code>MongoDB</code>, <code>Redis</code>, <code>PolarDBX2</code> (PolarDB-X 2.0), <code>SLS</code>, <code>CPFS</code>, <code>Lindorm</code>, and <code>NAS</code>. The features that can be enabled depend on the asset type.</p>
         * 
         * <strong>example:</strong>
         * <p>OSS</p>
         */
        @NameInMap("ProductCode")
        public String productCode;

        /**
         * <p>The numeric ID of the product to which the data asset belongs. If both <code>ProductCode</code> and <code>ProductId</code> are specified, <code>ProductId</code> takes precedence. Common valid values and their mappings are as follows:</p>
         * <ul>
         * <li><code>1</code> (<code>ODPS</code>), <code>2</code> (<code>OSS</code>), <code>3</code> (<code>ADS</code>), <code>4</code> (<code>OTS</code>), <code>5</code> (<code>RDS</code>), and <code>6</code> (<code>SelfDB</code>).</li>
         * <li><code>7</code> (<code>DRDS</code>), <code>8</code> (<code>POLARDB</code>), <code>9</code> (<code>GPDB</code>), <code>10</code> (<code>OB</code>), and <code>11</code> (<code>MongoDB</code>).</li>
         * <li><code>25</code> (<code>Redis</code>), <code>27</code> (<code>PolarDBX2</code>), <code>28</code> (<code>SLS</code>), <code>29</code> (<code>CPFS</code>), <code>30</code> (<code>Lindorm</code>), and <code>32</code> (<code>NAS</code>).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("ProductId")
        public Long productId;

        /**
         * <p>The database account used when you manually authorize sensitive data detection. This parameter is usually specified together with <code>Password</code>. This parameter can be omitted for assets that support one-click authorization and use automatic connections.</p>
         * 
         * <strong>example:</strong>
         * <p>dsc_reader</p>
         */
        @NameInMap("UserName")
        public String userName;

        public static CreateDataAssetRequestDataAssetList build(java.util.Map<String, ?> map) throws Exception {
            CreateDataAssetRequestDataAssetList self = new CreateDataAssetRequestDataAssetList();
            return TeaModel.build(map, self);
        }

        public CreateDataAssetRequestDataAssetList setAuditStatus(String auditStatus) {
            this.auditStatus = auditStatus;
            return this;
        }
        public String getAuditStatus() {
            return this.auditStatus;
        }

        public CreateDataAssetRequestDataAssetList setConfigRiskStatus(String configRiskStatus) {
            this.configRiskStatus = configRiskStatus;
            return this;
        }
        public String getConfigRiskStatus() {
            return this.configRiskStatus;
        }

        public CreateDataAssetRequestDataAssetList setDbNames(String dbNames) {
            this.dbNames = dbNames;
            return this;
        }
        public String getDbNames() {
            return this.dbNames;
        }

        public CreateDataAssetRequestDataAssetList setDdrStatus(String ddrStatus) {
            this.ddrStatus = ddrStatus;
            return this;
        }
        public String getDdrStatus() {
            return this.ddrStatus;
        }

        public CreateDataAssetRequestDataAssetList setEngineType(String engineType) {
            this.engineType = engineType;
            return this;
        }
        public String getEngineType() {
            return this.engineType;
        }

        public CreateDataAssetRequestDataAssetList setIdentifyStatus(String identifyStatus) {
            this.identifyStatus = identifyStatus;
            return this;
        }
        public String getIdentifyStatus() {
            return this.identifyStatus;
        }

        public CreateDataAssetRequestDataAssetList setIncrementDbAutoAuth(Boolean incrementDbAutoAuth) {
            this.incrementDbAutoAuth = incrementDbAutoAuth;
            return this;
        }
        public Boolean getIncrementDbAutoAuth() {
            return this.incrementDbAutoAuth;
        }

        public CreateDataAssetRequestDataAssetList setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public CreateDataAssetRequestDataAssetList setInstantlyScan(Boolean instantlyScan) {
            this.instantlyScan = instantlyScan;
            return this;
        }
        public Boolean getInstantlyScan() {
            return this.instantlyScan;
        }

        public CreateDataAssetRequestDataAssetList setPassword(String password) {
            this.password = password;
            return this;
        }
        public String getPassword() {
            return this.password;
        }

        public CreateDataAssetRequestDataAssetList setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

        public CreateDataAssetRequestDataAssetList setProductCode(String productCode) {
            this.productCode = productCode;
            return this;
        }
        public String getProductCode() {
            return this.productCode;
        }

        public CreateDataAssetRequestDataAssetList setProductId(Long productId) {
            this.productId = productId;
            return this;
        }
        public Long getProductId() {
            return this.productId;
        }

        public CreateDataAssetRequestDataAssetList setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

}
