// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class AddInstanceRequest extends TeaModel {
    /**
     * <p>The name of the cross-database query datalink.</p>
     * <blockquote>
     * <ul>
     * <li>This parameter is required if UseDsql is set to 1.</li>
     * <li>The DBLink name can contain only lowercase letters and underscores (_).</li>
     * <li>The DBLink name must be globally unique within the tenant.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>dblink_test</p>
     */
    @NameInMap("DataLinkName")
    public String dataLinkName;

    /**
     * <p>The database password.</p>
     * 
     * <strong>example:</strong>
     * <p>test***</p>
     */
    @NameInMap("DatabasePassword")
    public String databasePassword;

    /**
     * <p>The database account.</p>
     * 
     * <strong>example:</strong>
     * <p>testsdb</p>
     */
    @NameInMap("DatabaseUser")
    public String databaseUser;

    /**
     * <p>The user ID of the DBA for the instance. You can call the <a href="https://help.aliyun.com/document_detail/141938.html">ListUsers</a> or <a href="https://help.aliyun.com/document_detail/141567.html">GetInstance</a> operation to obtain this value.</p>
     * 
     * <strong>example:</strong>
     * <p>27****</p>
     */
    @NameInMap("DbaId")
    public Long dbaId;

    /**
     * <p>Specifies whether DMS structure change is prioritized. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Do not use.</li>
     * <li><strong>1</strong>: Native Online DDL takes priority.</li>
     * <li><strong>2</strong>: DMS lock-free structure change takes priority.</li>
     * </ul>
     * <blockquote>
     * <p>Supported database types: ApsaraDB RDS for MySQL, PolarDB for MySQL, MyBase for MySQL, and other MySQL sources.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("DdlOnline")
    public Integer ddlOnline;

    /**
     * <p>The instance ID. For example, if your instance is a Database Gateway instance, enter the gateway ID.</p>
     * <blockquote>
     * <p>This parameter is required if InstanceSource is set to ECS_OWN or GATEWAY.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>i-2zei9gs1t7h8l7ac****</p>
     */
    @NameInMap("EcsInstanceId")
    public String ecsInstanceId;

    /**
     * <p>The region in which the instance resides.</p>
     * <blockquote>
     * <p>This parameter is required if InstanceSource is set to RDS, ECS_OWN, GATEWAY, or VPC_IDC.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("EcsRegion")
    public String ecsRegion;

    /**
     * <p>Specifies whether to enable the security collaboration feature for the instance. Valid values:</p>
     * <ul>
     * <li>Y: Enable.</li>
     * <li>N: Do not enable.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Y</p>
     */
    @NameInMap("EnableSellCommon")
    public String enableSellCommon;

    /**
     * <p>Specifies whether to enable the sensitive data protection feature for the instance. Valid values:</p>
     * <ul>
     * <li>Y: Enable.</li>
     * <li>N: Do not enable.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Y</p>
     */
    @NameInMap("EnableSellSitd")
    public String enableSellSitd;

    /**
     * <p>Specifies whether to enable the stable change feature for the instance. Valid values:</p>
     * <ul>
     * <li>Y: Enable.</li>
     * <li>N: Do not enable.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>N</p>
     */
    @NameInMap("EnableSellStable")
    public String enableSellStable;

    /**
     * <p>Specifies whether to enable security hosting for the instance. Valid values:</p>
     * <ul>
     * <li>Y: Enable security hosting mode.</li>
     * <li>N: Do not enable security hosting mode.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Y</p>
     */
    @NameInMap("EnableSellTrust")
    public String enableSellTrust;

    /**
     * <p>The environment type. Valid values:</p>
     * <ul>
     * <li><strong>product</strong>: production environment.</li>
     * <li><strong>dev</strong>: development environment.</li>
     * <li><strong>pre</strong>: pre-release environment.</li>
     * <li><strong>test</strong>: test environment.</li>
     * <li><strong>sit</strong>: SIT environment.</li>
     * <li><strong>uat</strong>: UAT environment.</li>
     * <li><strong>pet</strong>: stress testing environment.</li>
     * <li><strong>stag</strong>: STAG environment.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>product</p>
     */
    @NameInMap("EnvType")
    public String envType;

    /**
     * <p>The export timeout period. Unit: seconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>86400</p>
     */
    @NameInMap("ExportTimeout")
    public Integer exportTimeout;

    /**
     * <p>The database connection address.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-bp1g3tf90******.sqlserver.rds.aliyuncs.com</p>
     */
    @NameInMap("Host")
    public String host;

    /**
     * <p>The alias of the instance, which helps you quickly identify the instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Test instance.</p>
     */
    @NameInMap("InstanceAlias")
    public String instanceAlias;

    /**
     * <p>The source of the instance. Valid values:</p>
     * <ul>
     * <li><strong>PUBLIC_OWN</strong>: a self-managed instance connected over the Internet.</li>
     * <li><strong>RDS</strong>: an ApsaraDB RDS instance.</li>
     * <li><strong>ECS_OWN</strong>: a self-managed instance on an ECS instance.</li>
     * <li><strong>VPC_IDC</strong>: a self-managed instance in a VPC-connected IDC.</li>
     * <li><strong>GATEWAY</strong>: a Database Gateway instance.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>RDS</p>
     */
    @NameInMap("InstanceSource")
    public String instanceSource;

    /**
     * <p>The database type. For valid values, see <a href="https://help.aliyun.com/document_detail/198106.html">DbType parameter description</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>MySQL</p>
     */
    @NameInMap("InstanceType")
    public String instanceType;

    /**
     * <ul>
     * <li>0: username and password logon.</li>
     * <li>1: password-only (Redis).</li>
     * <li>2: password-free logon (Redis).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("LoginType")
    public Integer loginType;

    /**
     * <p>The network type. Valid values:</p>
     * <ul>
     * <li><strong>CLASSIC</strong>: classic network.</li>
     * <li><strong>VPC</strong>: VPC network.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>VPC</p>
     */
    @NameInMap("NetworkType")
    public String networkType;

    /**
     * <p>The database connection port.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>3306</p>
     */
    @NameInMap("Port")
    public Integer port;

    /**
     * <p>The query timeout period. Unit: seconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7200</p>
     */
    @NameInMap("QueryTimeout")
    public Integer queryTimeout;

    /**
     * <p>The ARN of the authorized role in the target account, used for cross-tenant registration.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::1760865*********:role/dms-role-arn</p>
     */
    @NameInMap("RoleArn")
    public String roleArn;

    /**
     * <p>If you want to enable the security collaboration feature, you must specify the security rule set (GroupName) for the instance. You can call the <a href="https://help.aliyun.com/document_detail/465940.html">ListStandardGroups</a> or <a href="https://help.aliyun.com/document_detail/465826.html">GetInstance</a> operation to obtain this value.</p>
     * 
     * <strong>example:</strong>
     * <p>Finance-Production.</p>
     */
    @NameInMap("SafeRule")
    public String safeRule;

    /**
     * <p>The SID of the instance.</p>
     * <blockquote>
     * <p>This parameter is required if InstanceType is set to ORACLE.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>testSid</p>
     */
    @NameInMap("Sid")
    public String sid;

    /**
     * <p>Specifies whether to skip the connectivity test for the instance. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Skip.</li>
     * <li><strong>false</strong>: Do not skip.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("SkipTest")
    public Boolean skipTest;

    /**
     * <p>The ID of the data classification template. You can call the <a href="https://help.aliyun.com/document_detail/465947.html">ListClassificationTemplates</a> operation to obtain this value.</p>
     * 
     * <strong>example:</strong>
     * <p>31***</p>
     */
    @NameInMap("TemplateId")
    public Long templateId;

    /**
     * <p>The categorization templatetype. You can call the <a href="https://help.aliyun.com/document_detail/465947.html">ListClassificationTemplates</a> operation to obtain this value.</p>
     * 
     * <strong>example:</strong>
     * <p>INNER</p>
     */
    @NameInMap("TemplateType")
    public String templateType;

    /**
     * <p>The tenant ID.</p>
     * <blockquote>
     * <p>You can find the tenant ID by hovering over the profile icon in the upper-right corner of the DMS console.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>23****</p>
     */
    @NameInMap("Tid")
    public Long tid;

    /**
     * <p>Specifies whether to enable cross-instance query. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Disable.</li>
     * <li><strong>1</strong>: Enable.</li>
     * </ul>
     * <blockquote>
     * <p>Supported database types: MySQL, SQL Server, PostgreSQL, PolarDB for PostgreSQL (Oracle-Compatible), and Redis.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("UseDsql")
    public Integer useDsql;

    /**
     * <p>Specifies whether to enable SSL connection. After SSL is enabled, DMS connects to the database over SSL. The database must have SSL enabled before you use this parameter. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Default value (DMS and the database service automatically negotiate whether to enable SSL). The system automatically identifies whether the target database has SSL enabled. If SSL is enabled, DMS connects to the database over SSL. Otherwise, DMS connects through a regular method.</li>
     * <li><strong>1</strong>: Enable SSL connection. If the database does not have SSL enabled, this parameter does not take effect.</li>
     * <li><strong>-1</strong>: Disable SSL connection.</li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>This configuration item is available only when the database type is MySQL or Redis.</li>
     * <li>SSL (Secure Sockets Layer) encrypts network Connections at the transport layer, improving the security and integrity of communication data, but increases network connection response time.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("UseSsl")
    public Integer useSsl;

    /**
     * <p>The instance ID of the VPC.</p>
     * <blockquote>
     * <p>This parameter is required if InstanceSource is set to VPC_IDC.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>vpc-2zef4o1hu7ljd****</p>
     */
    @NameInMap("VpcId")
    public String vpcId;

    public static AddInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        AddInstanceRequest self = new AddInstanceRequest();
        return TeaModel.build(map, self);
    }

    public AddInstanceRequest setDataLinkName(String dataLinkName) {
        this.dataLinkName = dataLinkName;
        return this;
    }
    public String getDataLinkName() {
        return this.dataLinkName;
    }

    public AddInstanceRequest setDatabasePassword(String databasePassword) {
        this.databasePassword = databasePassword;
        return this;
    }
    public String getDatabasePassword() {
        return this.databasePassword;
    }

    public AddInstanceRequest setDatabaseUser(String databaseUser) {
        this.databaseUser = databaseUser;
        return this;
    }
    public String getDatabaseUser() {
        return this.databaseUser;
    }

    public AddInstanceRequest setDbaId(Long dbaId) {
        this.dbaId = dbaId;
        return this;
    }
    public Long getDbaId() {
        return this.dbaId;
    }

    public AddInstanceRequest setDdlOnline(Integer ddlOnline) {
        this.ddlOnline = ddlOnline;
        return this;
    }
    public Integer getDdlOnline() {
        return this.ddlOnline;
    }

    public AddInstanceRequest setEcsInstanceId(String ecsInstanceId) {
        this.ecsInstanceId = ecsInstanceId;
        return this;
    }
    public String getEcsInstanceId() {
        return this.ecsInstanceId;
    }

    public AddInstanceRequest setEcsRegion(String ecsRegion) {
        this.ecsRegion = ecsRegion;
        return this;
    }
    public String getEcsRegion() {
        return this.ecsRegion;
    }

    public AddInstanceRequest setEnableSellCommon(String enableSellCommon) {
        this.enableSellCommon = enableSellCommon;
        return this;
    }
    public String getEnableSellCommon() {
        return this.enableSellCommon;
    }

    public AddInstanceRequest setEnableSellSitd(String enableSellSitd) {
        this.enableSellSitd = enableSellSitd;
        return this;
    }
    public String getEnableSellSitd() {
        return this.enableSellSitd;
    }

    public AddInstanceRequest setEnableSellStable(String enableSellStable) {
        this.enableSellStable = enableSellStable;
        return this;
    }
    public String getEnableSellStable() {
        return this.enableSellStable;
    }

    public AddInstanceRequest setEnableSellTrust(String enableSellTrust) {
        this.enableSellTrust = enableSellTrust;
        return this;
    }
    public String getEnableSellTrust() {
        return this.enableSellTrust;
    }

    public AddInstanceRequest setEnvType(String envType) {
        this.envType = envType;
        return this;
    }
    public String getEnvType() {
        return this.envType;
    }

    public AddInstanceRequest setExportTimeout(Integer exportTimeout) {
        this.exportTimeout = exportTimeout;
        return this;
    }
    public Integer getExportTimeout() {
        return this.exportTimeout;
    }

    public AddInstanceRequest setHost(String host) {
        this.host = host;
        return this;
    }
    public String getHost() {
        return this.host;
    }

    public AddInstanceRequest setInstanceAlias(String instanceAlias) {
        this.instanceAlias = instanceAlias;
        return this;
    }
    public String getInstanceAlias() {
        return this.instanceAlias;
    }

    public AddInstanceRequest setInstanceSource(String instanceSource) {
        this.instanceSource = instanceSource;
        return this;
    }
    public String getInstanceSource() {
        return this.instanceSource;
    }

    public AddInstanceRequest setInstanceType(String instanceType) {
        this.instanceType = instanceType;
        return this;
    }
    public String getInstanceType() {
        return this.instanceType;
    }

    public AddInstanceRequest setLoginType(Integer loginType) {
        this.loginType = loginType;
        return this;
    }
    public Integer getLoginType() {
        return this.loginType;
    }

    public AddInstanceRequest setNetworkType(String networkType) {
        this.networkType = networkType;
        return this;
    }
    public String getNetworkType() {
        return this.networkType;
    }

    public AddInstanceRequest setPort(Integer port) {
        this.port = port;
        return this;
    }
    public Integer getPort() {
        return this.port;
    }

    public AddInstanceRequest setQueryTimeout(Integer queryTimeout) {
        this.queryTimeout = queryTimeout;
        return this;
    }
    public Integer getQueryTimeout() {
        return this.queryTimeout;
    }

    public AddInstanceRequest setRoleArn(String roleArn) {
        this.roleArn = roleArn;
        return this;
    }
    public String getRoleArn() {
        return this.roleArn;
    }

    public AddInstanceRequest setSafeRule(String safeRule) {
        this.safeRule = safeRule;
        return this;
    }
    public String getSafeRule() {
        return this.safeRule;
    }

    public AddInstanceRequest setSid(String sid) {
        this.sid = sid;
        return this;
    }
    public String getSid() {
        return this.sid;
    }

    public AddInstanceRequest setSkipTest(Boolean skipTest) {
        this.skipTest = skipTest;
        return this;
    }
    public Boolean getSkipTest() {
        return this.skipTest;
    }

    public AddInstanceRequest setTemplateId(Long templateId) {
        this.templateId = templateId;
        return this;
    }
    public Long getTemplateId() {
        return this.templateId;
    }

    public AddInstanceRequest setTemplateType(String templateType) {
        this.templateType = templateType;
        return this;
    }
    public String getTemplateType() {
        return this.templateType;
    }

    public AddInstanceRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

    public AddInstanceRequest setUseDsql(Integer useDsql) {
        this.useDsql = useDsql;
        return this;
    }
    public Integer getUseDsql() {
        return this.useDsql;
    }

    public AddInstanceRequest setUseSsl(Integer useSsl) {
        this.useSsl = useSsl;
        return this;
    }
    public Integer getUseSsl() {
        return this.useSsl;
    }

    public AddInstanceRequest setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

}
